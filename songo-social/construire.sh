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
#   9. Résultat final
# ============================================================

set -eu

# ------------------------------------------------------------
# 1. Positionnement dans le répertoire du projet
# ------------------------------------------------------------
cd "$(dirname "$0")" || exit 1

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
rm -rf dist
mkdir -p dist

# ------------------------------------------------------------
# 8. Construction des distributions
# ------------------------------------------------------------
for Target in web facebook youtube
do
    echo ""
    echo "============================================"
    echo " Construction : $Target"
    echo "============================================"

    Target_Dir="dist/$Target"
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

    # --------------------------------------------------------
    # Compression
    # --------------------------------------------------------
    (
        cd "$Target_Dir" || exit 1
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

    # --------------------------------------------------------
    # Verification et comparaison
    # --------------------------------------------------------
    if ! Verify_Zip "$Archive_File" "$Target_Dir"; then
        echo "ECHEC : distribution $Target" >&2
        exit 1
    fi
    echo "SUCCES : $Target"
done

# ------------------------------------------------------------
# 9. Resultat final
# ------------------------------------------------------------
echo ""
echo "============================================"
echo " CONSTRUCTION TERMINEE AVEC SUCCES"
echo "============================================"
echo "Archives creees et verifiees :"
echo " - dist/songo-web.zip"
echo " - dist/songo-facebook.zip"
echo " - dist/songo-youtube.zip"
echo ""
echo "Integrite ZIP       : OK"
echo "Extraction          : OK"
echo "Comparaison sources : OK"
echo "============================================"

exit 0