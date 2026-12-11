#!/usr/bin/env bash
# Compiles and runs the plain-java tests; needs only a JDK so it works without package-registry egress.
set -euo pipefail
cd "$(dirname "$0")"

if [ -z "${JAVA_HOME:-}" ] && [ -d /export/apps/jdk/JDK-25_0_3-msft ]; then
  export JAVA_HOME=/export/apps/jdk/JDK-25_0_3-msft
fi
if [ -n "${JAVA_HOME:-}" ]; then PATH="$JAVA_HOME/bin:$PATH"; fi

rm -rf build && mkdir -p build/classes
javac -d build/classes $(find src -name '*.java')
java -cp build/classes com.linkedin.openhouse.GreetingTest
