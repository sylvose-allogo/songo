#!/bin/sh
# Reconstruit .mvn/journal/songo-journal.jar (à lancer depuis la racine du projet).
# Usage : sh outils/journal-maven/construire.sh <dossier-lib-de-Maven>
set -e
classes=$(mktemp -d)
javac -encoding UTF-8 --release 17 -cp "$1/*" -d "$classes" outils/journal-maven/JournalMaven.java
mkdir -p "$classes/META-INF/sisu"
echo songo.outils.JournalMaven > "$classes/META-INF/sisu/javax.inject.Named"
jar --create --file .mvn/journal/songo-journal.jar -C "$classes" .
rm -rf "$classes"
