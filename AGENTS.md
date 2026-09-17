# Project Guidelines

## Liquibase migrations (manual)

The `liquibase-hibernate7` extension and the `liquibase-maven-plugin` (including the automatic `diff`) were removed because the model diff is broken and generates incorrect changesets. Do NOT re-add them or rely on anything that generates changelog files automatically until the extension has a functional release.

Changelogs are applied at runtime by the app itself (`spring-boot-starter-liquibase`, `spring.liquibase.change-log: classpath:/db/changelog/db.changelog-master.xml`), and `spring.jpa.hibernate.ddl-auto: validate` verifies the schema against the entities on every boot.

### Workflow

1. After changing any JPA entity, hand-write a new changelog file under `src/main/resources/db/changelog/<YYYY>/<MM>/<DD>-NN-changelog.xml` (incrementing `NN`): use `createTable`, `addColumn`, `modifyDataType`, `addDefaultValue`, `addUniqueConstraint`, `createIndex`, `addForeignKeyConstraint` and `dropNotNullConstraint` to reflect the real change. NOTE: `<alterColumn>` does NOT exist in the Liquibase 5 `dbchangelog-latest.xsd` (it fails XML parsing); use `modifyDataType` + `addDefaultValue` instead.
2. Register it in `src/main/resources/db/changelog/db.changelog-master.xml` with `<include file="<YYYY>/<MM>/<DD>-NN-changelog.xml" relativeToChangelogFile="true"/>`.
3. Verify by booting the app and reading the console result:
   ```
   set -a; source .env; set +a; timeout 150 mvn -q spring-boot:run
   ```
   Liquibase applies pending changesets; Hibernate's `validate` fails loudly (with the exact table/column and expected type) if the changelog does not match the entities. Fix the changelog and re-run until boot is clean.

### Conventions for changelog columns

- UUID PK: `uuid_generate_v4()` default (e.g. `<column defaultValueComputed="uuid_generate_v4()" name="id" type="UUID">`).
- `created_at`/`updated_at` (type `Instant` in `BaseAuditEntity`): `TIMESTAMP` (without time zone) default `now()`. Do NOT put a `columnDefinition` on these entity columns: Hibernate 7 `validate` compares the literal `columnDefinition` string against the DB type, so multi-part definitions like `timestamp default now()` always fail. Keep the `now()` default only in the changelog.
- Reserved words (`from`, `timestamp`, ...) are written plainly in `name`; Liquibase quotes them automatically. Do NOT use backticks (they become literal column names).
- Audit defaults: `deleted` boolean `false`, `version` bigint `0`.

## Environment

The app reads DB credentials from `.env` (not auto-loaded by `spring-boot:run`). Source it before running the app as shown above.