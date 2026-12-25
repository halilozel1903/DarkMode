#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
tap "Light"
shot light "Now: Light"
tap "Dark"
shot dark "Now: Dark"

# The choice is still there after a restart.
adb shell am force-stop "$PKG"
launch
ui | grep -qF "Now: Dark"
