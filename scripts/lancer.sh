#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
exec java --module-path "lib/javafx-base.jar:lib/javafx-graphics.jar:lib/javafx-controls.jar" \
    --add-modules javafx.controls -cp 'polyborrow-login.jar:lib/*' polyborrow.ui.LoginFrame
