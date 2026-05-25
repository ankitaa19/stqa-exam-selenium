#!/usr/bin/env bash
# run-tests-loop.sh — run `mvn clean test` continuously until interrupted
# Usage: ./run-tests-loop.sh [delay_seconds]

DELAY=${1:-2}

cd "$(dirname "$0")" || exit 1

echo "Starting continuous test loop in $(pwd). Press Ctrl+C to stop. Delay=${DELAY}s"

cleanup() {
  echo "\nStopping test loop." 
  exit 0
}

trap cleanup INT TERM

while true; do
  echo "\n=== Starting Maven test run: $(date) ==="
  mvn clean test || echo "Maven run failed (exit $?). Continuing loop..."
  echo "=== Completed run: $(date). Sleeping ${DELAY}s ==="
  sleep "$DELAY"
done
