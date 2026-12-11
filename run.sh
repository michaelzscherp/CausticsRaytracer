#!/bin/sh
# Build and run the ray tracer (Java 8+).
# Renders an animation of 120 frames (1000x1000) as output/image000.jpg ... image238.jpg.
# Dependency: jcodec 0.2.3 (BSD-2-Clause), downloaded once from Maven Central into lib/.
set -e
cd "$(dirname "$0")"

fetch() { # artifact sha1
    jar="lib/$1-0.2.3.jar"
    if [ ! -f "$jar" ]; then
        mkdir -p lib
        curl -sSfL -o "$jar" "https://repo1.maven.org/maven2/org/jcodec/$1/0.2.3/$1-0.2.3.jar"
    fi
    echo "$2  $jar" | sha1sum -c --quiet
}
fetch jcodec        0a410f43868bc75d0881dabaccbf716704ed694d
fetch jcodec-javase 4b7a4a4a34bd9e409306ebf7db28fea2f71696e8

rm -rf build
mkdir -p build output
javac -d build -cp 'lib/*' $(find src -name '*.java')
cd output
exec java -cp '../build:../lib/*' main.Main "$@"
