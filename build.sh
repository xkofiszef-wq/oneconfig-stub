#!/usr/bin/env bash
# Builds oneconfig-stub.jar (no Gradle: the classes do not depend on Minecraft). Usage: bash build.sh
set -e
cd "$(dirname "$0")"
JDK="${JAVA_HOME:-/usr/lib/jvm/default}/bin"
mkdir -p build/classes
"$JDK/javac" --release 21 -d build/classes $(find src -name '*.java')
cp res/fabric.mod.json build/classes/
"$JDK/jar" --create --file build/oneconfig-stub.jar -C build/classes .
echo "build/oneconfig-stub.jar"
