#!/bin/sh

# ============================================================
# Projet : Songo
# Module : songo-social
# Script : construire.sh
#
# Fonctions :
#   1. Positionnement dans le répertoire du projet
#   2. Vérification des sources
#   3. Vérification des dépendances
#   4. Détection de l'outil de compression
#   5. Nettoyage automatique
#   6. Vérification et comparaison ZIP
#   7. Préparation du répertoire de distribution
#   8. Construction des distributions
#   9. Assemblage et compression du projet TikTok (dist/cocos/)
#  10. Résultat final
#
# Usage : sh construire.sh [-h|--aide]
#   -h, --aide   affiche l'aide
# ============================================================
#
# Construction des distributions.
# Fonctionnalités détaillées :
# - Vérifie les sources et les outils
# - Construit web, Facebook, YouTube et TikTok
# - Vérifie l'intégrité et le contenu de chaque archive
# - Journalise et poursuit après l'échec d'une cible ; option -h, --aide

set -eu

case "${1:-}" in
    "") ;;
    -h|--aide)
        echo "Usage : sh construire.sh [-h|--aide]"
        echo "Construit les distributions web, Facebook, YouTube et TikTok (Node requis pour TikTok)."
        exit 0
        ;;
    *)
        echo "ERREUR : option inconnue : $1" >&2
        exit 1
        ;;
esac

# ------------------------------------------------------------
# 1. Positionnement dans le répertoire du projet
# ------------------------------------------------------------
cd "$(dirname "$0")" || exit 1

# ------------------------------------------------------------
# Journal : toute la sortie va aussi dans ../logs/songo-social_DATE.log
# ------------------------------------------------------------
if [ -z "${SONGO_JOURNAL_ACTIF:-}" ]; then
    Log_Dir="${SONGO_JOURNAUX:-../logs}"
    mkdir -p "$Log_Dir"
    if [ -n "${SONGO_HORODATAGE:-}" ]; then
        Log_File="$Log_Dir/songo-social_${SONGO_HORODATAGE}.log"
    else
        # Lancement manuel : reprend le journal existant du module.
        Log_File=""
        for Ancien in "$Log_Dir"/songo-social_*.log; do
            if [ -f "$Ancien" ]; then Log_File="$Ancien"; fi
        done
        [ -n "$Log_File" ] || Log_File="$Log_Dir/songo-social_$(date +%Y-%m-%d_%H-%M-%S).log"
    fi
    Code_File="$Log_File.code"
    {
        Code=0
        SONGO_JOURNAL_ACTIF=1 sh construire.sh "$@" 2>&1 || Code=$?
        echo "$Code" > "$Code_File"
    } | while IFS= read -r Ligne || [ -n "$Ligne" ]; do
        Ligne=$(printf '%s' "$Ligne" | tr -d '\r')
        [ -n "$Ligne" ] || continue
        printf '%s   %s\n' "$(date +%Y-%m-%d_%H-%M-%S)" "$Ligne"
    done | tee -a "$Log_File"
    Code=$(cat "$Code_File")
    rm -f "$Code_File"
    exit "$Code"
fi

# ------------------------------------------------------------
# 2. Verification des sources
# ------------------------------------------------------------
for Source_File in src/moteur.js src/jeu.js
do
    if [ ! -f "$Source_File" ]; then
        echo "ERREUR : source absente : $Source_File" >&2
        exit 1
    fi
done

# ------------------------------------------------------------
# 3. Verification des dependances
# ------------------------------------------------------------
for Tool in cp mkdir rm mktemp diff
do
    if ! command -v "$Tool" >/dev/null 2>&1; then
        echo "ERREUR : commande absente : $Tool" >&2
        exit 1
    fi
done

# ------------------------------------------------------------
# 4. Détection de l'outil de compression
# ------------------------------------------------------------
Zip_Tool=""
Extract_Tool=""

for Tool in zip 7z 7zz 7za
do
    if command -v "$Tool" >/dev/null 2>&1; then
        Zip_Tool="$Tool"
        break
    fi
done

for Tool in unzip 7z 7zz 7za
do
    if command -v "$Tool" >/dev/null 2>&1; then
        Extract_Tool="$Tool"
        break
    fi
done

if [ -z "$Zip_Tool" ]; then
    echo "ERREUR : aucun compresseur ZIP disponible." >&2
    exit 1
fi

if [ -z "$Extract_Tool" ]; then
    echo "ERREUR : aucun extracteur ZIP disponible." >&2
    exit 1
fi

echo "Compression : $Zip_Tool"
echo "Extraction  : $Extract_Tool"

# ------------------------------------------------------------
# 5. Nettoyage automatique
# ------------------------------------------------------------
Temp_Dir=""

Cleanup()
{
    if [ -n "$Temp_Dir" ] && [ -d "$Temp_Dir" ]; then
        rm -rf "$Temp_Dir"
    fi

    Temp_Dir=""
}

trap 'Cleanup' 0
trap 'exit 130' 2
trap 'exit 143' 15

# ------------------------------------------------------------
# 6. Verification et comparaison ZIP
# ------------------------------------------------------------
Verify_Zip()
{
    Archive_File="$1"
    Source_Dir="$2"
    echo "Verification : $Archive_File"

    # Verification de l'existence et de la taille
    if [ ! -s "$Archive_File" ]; then
        echo "ERREUR : archive absente ou vide." >&2
        return 1
    fi

    # Verification de l'integrite
    case "$Extract_Tool" in

        unzip)
            if ! unzip -tq "$Archive_File"; then
                echo "ERREUR : integrite ZIP invalide." >&2
                return 1
            fi
            ;;
        *)
            if ! "$Extract_Tool" t "$Archive_File"; then
                echo "ERREUR : integrite ZIP invalide." >&2
                return 1
            fi
            ;;
    esac
    echo "OK : integrite ZIP"

    # Creation du repertoire temporaire
    Temp_Dir=$(mktemp -d "dist/.verify.XXXXXXXX") || {
        echo "ERREUR : creation du repertoire temporaire." >&2
        return 1
    }

    # Extraction
    case "$Extract_Tool" in
        unzip)
            if ! unzip -q "$Archive_File" -d "$Temp_Dir"; then
                echo "ERREUR : extraction impossible." >&2
                return 1
            fi
            ;;
        *)
            if ! "$Extract_Tool" x \
                "$Archive_File" \
                "-o$Temp_Dir" \
                -y; then

                echo "ERREUR : extraction impossible." >&2
                return 1
            fi
            ;;
    esac
    echo "OK : extraction ZIP"

    # --------------------------------------------------------
    # Comparaison recursive des fichiers
    # --------------------------------------------------------
    echo "Comparaison avec : $Source_Dir"
    if ! diff -r "$Source_Dir" "$Temp_Dir"; then
        echo "ERREUR : differences detectees." >&2
        return 1
    fi
    echo "OK : contenu identique aux sources"

    # Nettoyage
    Cleanup
    return 0
}

# ------------------------------------------------------------
# 7. Préparation du répertoire de distribution
# ------------------------------------------------------------
# dist/cocos est conservé : il contient la scène et les réglages créés par Cocos.
echo "Préparation du répertoire dist/"
mkdir -p dist
for Item in dist/* dist/.[!.]*
do
    [ "$Item" = "dist/cocos" ] || rm -rf "$Item"
done

# Reprise d'un ancien projet Cocos (songo-social/cocos).
if [ -d cocos ] && [ ! -d dist/cocos ]; then
    mv cocos dist/cocos
fi

# ------------------------------------------------------------
# 8. Construction des distributions
# ------------------------------------------------------------
Compress_Dir()
{
    Target="$1"
    echo "Compression : dist/songo-$1.zip"
    (
        cd "dist/$Target" || exit 1
        case "$Zip_Tool" in
            zip)
                zip -qr "../songo-$Target.zip" .
                ;;
            *)
                "$Zip_Tool" a -tzip \
                    "../songo-$Target.zip" \
                    ./*
                ;;
        esac
    )
}

Build_Web()
{
    Target_Dir="dist/$Target"
    echo "Copie et page HTML : $Target"
    Archive_File="dist/songo-$Target.zip"

    mkdir -p "$Target_Dir"
    cp src/moteur.js src/jeu.js "$Target_Dir/"

    case "$Target" in
        facebook)
            Sdk='<script src="https://connect.facebook.net/en_US/fbinstant.8.0.js"></script>'
            printf '%s\n' \
                '{"instant_games":{"platform_version":"RICH_GAMEPLAY"}}' \
                > "$Target_Dir/fbapp-config.json"
            ;;
        youtube)
            Sdk='<script src="https://www.youtube.com/game_api/v1"></script>'
            ;;
        *)
            Sdk=''
            ;;
    esac

    # --------------------------------------------------------
    # Generation HTML
    # --------------------------------------------------------
    cat > "$Target_Dir/index.html" <<HTML
<!doctype html>
<html lang="fr">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1,user-scalable=no">
<title>Songo</title>
$Sdk
<style>
html,body{margin:0;height:100%;overflow:hidden}
canvas{width:100%;height:100%;touch-action:none}
</style>
</head>
<body>
<canvas id="toile"></canvas>
<script src="moteur.js"></script>
<script src="jeu.js"></script>
</body>
</html>
HTML

    Compress_Dir "$Target"
    Verify_Zip "$Archive_File" "$Target_Dir"
}

# ------------------------------------------------------------
# 9. Assemblage et compression du projet TikTok
# ------------------------------------------------------------
# dist/songo-tiktok.zip contient le projet Cocos Creator (sans ses caches) :
# le mini jeu lui-même se construit ensuite dans Cocos Creator.
Build_TikTok()
{
    # Node du système, sinon celui installé par Maven pour songo-angular.
    Node_Tool=""
    for Tool in node ../songo-angular/node/node ../songo-angular/node/node.exe
    do
        if command -v "$Tool" >/dev/null 2>&1; then
            Node_Tool="$Tool"
            break
        fi
    done
    if [ -z "$Node_Tool" ]; then
        echo "ERREUR : Node absent." >&2
        return 1
    fi
    "$Node_Tool" src/preparer.js

    mkdir -p dist/tiktok
    for Item in dist/cocos/*
    do
        case "${Item##*/}" in
            library|temp|local|build|profiles) ;;
            *) cp -R "$Item" dist/tiktok/ ;;
        esac
    done
    Compress_Dir tiktok
    Verify_Zip "dist/songo-tiktok.zip" dist/tiktok
}

# Chaque distribution est construite même si une autre échoue.
Echecs=""
Bilan=""
for Target in web facebook youtube tiktok
do
    echo ""
    echo "============================================"
    echo " Construction : $Target"
    echo "============================================"

    # Sous-shell hors d'un « if » : « set -e » y reste actif.
    set +e
    (
        set -e
        trap 'Cleanup' 0
        if [ "$Target" = "tiktok" ]; then
            Build_TikTok
        else
            Build_Web
        fi
    )
    Code=$?
    set -e

    if [ "$Code" -eq 0 ]; then
        echo "SUCCES : $Target"
        Bilan="$Bilan OK    : dist/songo-$Target.zip
"
    else
        echo "ECHEC : distribution $Target" >&2
        rm -f "dist/songo-$Target.zip"
        Echecs="$Echecs $Target"
        Bilan="$Bilan ECHEC : dist/songo-$Target.zip
"
    fi
done

# ------------------------------------------------------------
# 10. Resultat final
# ------------------------------------------------------------
echo ""
echo "============================================"
if [ -z "$Echecs" ]; then
    echo " CONSTRUCTION TERMINEE AVEC SUCCES"
else
    echo " CONSTRUCTION EN ECHEC :$Echecs"
fi
echo "============================================"
printf '%s' "$Bilan"
echo "============================================"

[ -z "$Echecs" ] || exit 1
exit 0
