# AGENTS.md

Single-module Spring Boot 4.1.1 app (`com.kernotec.chatbootwp`): WhatsApp Cloud API webhook → RabbitMQ queue → Spring AI chat → replies via Meta Graph API, backed by PostgreSQL. README is a stub; this file is the real source of truth.

## Build & run

- Java 25 is required (`.mvnw`, `java.version=25`). The project pins `25.0.3-zulu` in `.sdkmanrc`; the system default is often Java 17, so run `sdk env` before Maven.
- Always use the wrapper: `./mvnw ...`
- Build/verify: `./mvnw clean verify` (`./mvnw test -P unit_test` for a quick, infra-free check).
- Tests are tagged via `@Tag`: `UnitTest extends` = mocks only, no Spring context; `IntegrationTest extends` = needs infra. `-P unit_test` / `-P integration_tests` map to surefire `<groups>`.
- `ChatbootwpApplicationTests` is deliberately disabled (`@SpringBootTest` commented out).

## Configuration

- Everything is env-driven via `${...}` placeholders in `src/main/resources/application.yaml`; no hardcoded secrets. Copy `.env.example` → `.env` (gitignored) and export it before running.
- `SPRING_PROFILES_ACTIVE=gemini,ollama,openai,dev` switches AI providers (one yml each). `PORT_APP=5678`.
- Schema is owned by Liquibase (`db/changelog/db.changelog-master.yaml`); JPA is `ddl-auto: validate`, so DB drift fails startup. Add schema changes as a new changelog changeset.
- Local infra: `compose/database/docker-compose.yml` and `compose/rabbitmq/docker-compose.yml`. Both attach to the **external** network `compose-net` (create it once: `docker network create compose-net`). Postgres compose reads its own `compose/database/.env` (`POSTGRESQL_IMAGE`, `POSTGRES_PASSWORD`).

## Frequent task: generate a Liquibase changelog diff

Used when entities change or when the DB/changelog are empty and the initial schema must be generated. With both empty, the diff equals the full schema, so write the changelog directly from the entities (do NOT hand-write it with guessed types; map each `@Column`).

1. **File layout**: `src/main/resources/db/changelog/YYYY/MM/DD-01-changelog.yaml` (increment `-01`, `-02`, … when several land the same day). One `changeSet` per logical change; `id` = `YYYYMMDD-NN-description`, `author` = git user (`maur025`).
2. **Entity → column mapping** (`BaseEntity`/`BaseAuditEntity` provide the shared columns):
   - `id`: `uuid` PK `NOT NULL`, `defaultValueComputed: uuid_generate_v4()`; `deleted`: `boolean NOT NULL DEFAULT false`; `version`: `bigint NOT NULL DEFAULT 0`.
   - `created_at` / `updated_at`: `timestamp(6) with time zone NOT NULL` (Hibernate maps `Instant` to this — plain `timestamp` fails `validate`); `created_by` / `updated_by`: `varchar(255)`.
   - Body columns from explicit `@Column` (`boolean` → `boolean` + `defaultValueBoolean: false`, `TEXT` → `text`, `Long` → `bigint`, otherwise `varchar(255)`).
   - `@Table(indexes=…)` and `unique=true` → `createIndex` / inline `uniqueConstraintName: <table>_<column>_key`.
3. **FKs**: separate `addForeignKeyConstraint` (`constraintName: fk_message_chat`, base/referenced table+columns). Do NOT use the broken inline column FK syntax.
4. Include `sql: CREATE EXTENSION IF NOT EXISTS "uuid-ossp"` first (required by `uuid_generate_v4()` default). It is idempotent ("already exists, skipping").
5. **Reference it** from `src/main/resources/db/changelog/db.changelog-master.xml` (empty file → create it):
   ```yaml
   databaseChangeLog:
     - include:
         file: db/changelog/YYYY/MM/DD-01-changelog.yaml
   ```
6. **Verify** by booting the app against the running DB (Liquibase applies the changeset, then Hibernate `ddl-auto: validate` must pass or startup fails):
   - `export JAVA_HOME=~/.sdkman/candidates/java/25.0.4-zulu; export PATH="$JAVA_HOME/bin:$PATH"` (system default is Java 17; prefer `sdk env`).
   - Source the root `.env`, then set dummy values for keys that are empty locally and would abort startup: `export META_APP_SECRET=dummy-secret GOOGLE_AI_API_KEY=dummy-key`. RabbitMQ down (connection refused) does NOT block startup.
   - Run `nohup ./mvnw -q spring-boot:run > /tmp/opencode/boot.log 2>&1 &`, poll for `Started ChatbootwpApplication` (validate passed) or `APPLICATION FAILED TO START`.
   - On failure, read the error: adjust column types / constraint names (including the Hibernate-generated FK name) to match, then re-run. Liquibase is idempotent, but drop the offending objects or reset the DB first if a partially-applied changeset blocks re-runs.
   - Kill the boot process by PID afterwards; avoid `pkill -f "spring-boot:run"` (it matches its own command line).

## Architecture (flows)

- Webhook flow: POST `/api/whatsapp-webhook` (Base path constants in `rest/ApiSpec.java`) → `MetaSignatureFilter` verifies `X-Hub-Signature-256` against `META_APP_SECRET` → `WhatsappWebhookServiceImpl` → `QueueTaskPublisher` → RabbitMQ (`task.process.queue` / DLQ) → `QueueTaskConsumer` → `ProcessQueueTaskService` → `ChatbotService.chat` → persist Chat/Message → `WhatsappClientService` sends the reply and typing indicators back to Meta.
- `ChatClientModelConfig` registers three `ChatClient` beans (`geminiClient`/`ollamaClient`/`openAiClient`), each wrapped in a `ClientUsageStrategy` (`ClientUsageGemini`/`ClientUsageOllama`/`ClientUsageOpenAi`) and resolved via `ClientUsageSelector` (`ClientUsageSelectorImpl`). `ChatbotServiceImpl` does not call a fixed client: `chat(query, fromIdentifier)` renders `prompts/instructions.st`, loads 24h chat history via `CustomChatMemory`, selects the client for `chatbot-client-config.main-ai-client` (env `MAIN_AI_CLIENT`, default `GEMINI`), and falls back to the other models when the primary one throws — a `RuntimeException` is raised only if all models fail. The OpenAI base URL defaults to a local OpenAI-compatible server (`http://localhost:20128/v1`, model `auto`), not the public API.
- `MetaSignatureFilter` only guards POST `/api/whatsapp-webhook`; without a matching secret the endpoint rejects with 400/401, so local webhook testing requires computing the signature or bypassing the filter.
- The webhook handler skips messages with no text (`message.text() == null`) to avoid NPEs.

## Conventions

- Chat prompt is `src/main/resources/prompts/instructions.st` (Spanish, `{query}` placeholder). Test expectations in `ChatbotServiceImplTests` depend on its rendering.
- MapStruct is wired with `-Amapstruct.defaultComponentModel=spring`; any new mapper should be an `@Mapper` interface (generated Spring bean), not a hand-written `@Component`.
- Web/REST DTOs use Java records (e.g. `WpMessageRequest`, `HandleIncomingWebhookRequest`) with Jakarta validation; entities/services use Lombok (`@Slf4j`, `@RequiredArgsConstructor`). Follow that split.