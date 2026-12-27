#!/usr/bin/env bash
# Checks the tools Kural needs and creates the .env file. It installs nothing.
set -euo pipefail
cd "$(dirname "$0")/.."

can_dev=no
can_docker=no

echo "Checking tools"
if command -v java >/dev/null; then
  # "21.0.1" gives 21, and the old style "1.8.0" gives 8
  version=$(java -version 2>&1 | sed -nE 's/.*version "(1\.)?([0-9]+).*/\2/p' | head -n 1)
  if [ "${version:-0}" -ge 17 ]; then
    echo "  OK       Java $version"
    can_dev=yes
  else
    echo "  TOO OLD  Java ${version:-unknown}. Version 17 or newer is needed"
  fi
else
  echo "  MISSING  Java 17 or newer"
fi

if ! command -v docker >/dev/null; then
  echo "  MISSING  Docker"
elif ! docker compose version >/dev/null 2>&1; then
  echo "  MISSING  Docker Compose version 2 or newer"
elif ! docker info >/dev/null 2>&1; then
  echo "  STOPPED  Docker is installed, but it is not running or you have no permission to use it"
else
  echo "  OK       Docker and Docker Compose"
  can_docker=yes
fi

random_password() {
  od -An -N16 -tx1 /dev/urandom | tr -d ' \n'
}

echo
if [ -e .env ]; then
  echo ".env already exists, so it was not changed"
else
  (
    umask 077 # only you can read the file
    sed -e "s/^KURAL_STAFF_PASSWORD=$/KURAL_STAFF_PASSWORD=$(random_password)/" \
        -e "s/^KURAL_DB_PASSWORD=$/KURAL_DB_PASSWORD=$(random_password)/" \
        .env.example > .env
  )
  echo "Created .env with random passwords"
fi

echo
if [ "$can_dev" = no ] && [ "$can_docker" = no ]; then
  echo "Install Java or Docker, then run this script again. See docs/SETUP.md"
  exit 1
fi
echo "Next step:"
if [ "$can_dev" = yes ]; then echo "  ./scripts/run.sh dev      one copy with the H2 database"; fi
if [ "$can_docker" = yes ]; then echo "  ./scripts/run.sh docker   production style, with PostgreSQL"; fi
