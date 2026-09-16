#!/bin/bash

set -e

if [ -f .env ]; then
  export $(grep -v '^#' .env | xargs)
else
  echo "[ERROR] File .env not found or not exist in root directory."
  exit 1
fi

DB_URL=${DB_URL:-"jdbc:postgresql://${POSTGRES_HOST}:${POSTGRES_PORT}/${POSTGRES_DB}"}
DB_USER=${DB_USERNAME:-${POSTGRES_USERNAME}}
DB_PASSWORD=${DB_PASSWORD:-${POSTGRES_PASSWORD}}

echo "Generating Liquibase diff using DB at: $DB_URL"

mvn compile liquibase:diff \
  -Dliquibase.url="$DB_URL" \
  -Dliquibase.username="$DB_USER" \
  -Dliquibase.password="$DB_PASSWORD"