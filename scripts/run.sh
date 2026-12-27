#!/usr/bin/env bash
# Runs Kural. Run ./scripts/setup.sh once before this.
set -euo pipefail
cd "$(dirname "$0")/.."

usage() {
  cat <<'TEXT'
Usage: ./scripts/run.sh <command>

  dev             Run one copy with the H2 database
  test            Run the tests
  docker [copies] Build and run with PostgreSQL and a load balancer (default: 2 copies)
  logs            Show the Docker logs
  stop            Stop Docker. The data is kept
TEXT
}

load_env() {
  if [ ! -f .env ]; then
    echo "There is no .env file. Run ./scripts/setup.sh first" >&2
    exit 1
  fi
  set -a
  # shellcheck disable=SC1091
  . ./.env
  set +a
}

case "${1:-}" in
  dev)
    load_env
    export SERVER_PORT="${KURAL_PORT:-8080}"
    exec ./mvnw spring-boot:run
    ;;
  test)
    exec ./mvnw test
    ;;
  docker)
    load_env
    copies="${2:-${KURAL_REPLICAS:-2}}"
    if ! [[ "$copies" =~ ^[1-9][0-9]*$ ]]; then
      echo "The number of copies must be 1 or more" >&2
      exit 1
    fi
    KURAL_REPLICAS="$copies" docker compose up --build --detach --wait
    echo "Kural is running with $copies copies: http://localhost:${KURAL_PORT:-8080}"
    ;;
  logs)
    load_env
    exec docker compose logs --follow
    ;;
  stop)
    load_env
    exec docker compose down
    ;;
  *)
    usage
    exit 1
    ;;
esac
