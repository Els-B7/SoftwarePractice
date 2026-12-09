#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

fetch() {
    local target=".deps/$1" coordinate="$2"
    if [[ ! -s "$target" ]]; then
        curl --fail --silent --show-error --location --retry 2 \
            "https://repo.maven.apache.org/maven2/$coordinate" -o "$target.tmp"
        mv "$target.tmp" "$target"
    fi
}

mkdir -p .deps build/classes build/test-classes
for module in base graphics controls; do
    fetch "javafx-$module.jar" "org/openjfx/javafx-$module/21.0.2/javafx-$module-21.0.2-linux.jar"
done
fx=".deps/javafx-base.jar:.deps/javafx-graphics.jar:.deps/javafx-controls.jar"
fetch sqlite-jdbc.jar org/xerial/sqlite-jdbc/3.46.1.0/sqlite-jdbc-3.46.1.0.jar
fetch slf4j-api.jar org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar
fetch slf4j-nop.jar org/slf4j/slf4j-nop/2.0.16/slf4j-nop-2.0.16.jar
jdbc=".deps/sqlite-jdbc.jar:.deps/slf4j-api.jar:.deps/slf4j-nop.jar"
find src/main/java -name '*.java' | sort > build/sources.txt
javac --release 21 -encoding UTF-8 --module-path "$fx" --add-modules javafx.controls \
    -d build/classes @build/sources.txt

case "${1:-run}" in
    run)
        java --module-path "$fx" --add-modules javafx.controls -cp "build/classes:$jdbc" polyborrow.ui.LoginFrame
        ;;
    test|smoke)
        fetch junit.jar org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar
        javac --release 21 -encoding UTF-8 -cp "build/classes:$fx:.deps/junit.jar" \
            -d build/test-classes src/test/java/polyborrow/*.java
        if [[ "$1" == test ]]; then
            java -jar .deps/junit.jar execute --disable-ansi-colors \
                --class-path "build/classes:build/test-classes:$jdbc" --scan-class-path --fail-if-no-tests
        else
            fetch monocle.jar org/testfx/openjfx-monocle/21.0.2/openjfx-monocle-21.0.2.jar
            java -Dglass.platform=Monocle -Dmonocle.platform=Headless -Dprism.order=sw \
                -cp "build/classes:build/test-classes:$fx:$jdbc:.deps/monocle.jar" polyborrow.LoginFrameSmoke
        fi
        ;;
    skeleton)
        python3 scripts/generer_squelette.py generated/java
        mkdir -p build/skeleton
        find generated/java -name '*.java' | sort > build/skeleton-sources.txt
        javac --release 21 --module-path "$fx" --add-modules javafx.controls \
            -d build/skeleton @build/skeleton-sources.txt
        ;;
    deploy)
        mkdir -p dist/lib dist/data
        jar --create --file dist/polyborrow-login.jar -C build/classes .
        cp .deps/javafx-*.jar .deps/sqlite-jdbc.jar .deps/slf4j-*.jar dist/lib/
        cp data/users.db dist/data/
        cp scripts/lancer.sh dist/lancer.sh
        ;;
    javadoc)
        rm -rf docs/javadoc
        javadoc -quiet -Xdoclint:all,-missing -encoding UTF-8 --module-path "$fx" \
            --add-modules javafx.controls -d docs/javadoc @build/sources.txt
        ;;
    *)
        printf '%s\n' 'Usage: ./prototype.sh [run|skeleton|test|smoke|deploy|javadoc]' >&2
        exit 2
        ;;
esac
