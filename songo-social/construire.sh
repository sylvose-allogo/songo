#!/bin/sh
# Produit dist/songo-web.zip, songo-facebook.zip et songo-youtube.zip
set -e
cd "$(dirname "$0")"; rm -rf dist; mkdir -p dist
for cible in web facebook youtube; do
  d=dist/$cible; mkdir $d; cp src/moteur.js src/jeu.js $d/
  case $cible in
    facebook) sdk='<script src="https://connect.facebook.net/en_US/fbinstant.8.0.js"></script>'
      echo '{"instant_games":{"platform_version":"RICH_GAMEPLAY"}}' > $d/fbapp-config.json ;;
    youtube) sdk='<script src="https://www.youtube.com/game_api/v1"></script>' ;;
    *) sdk='' ;;
  esac
  cat > $d/index.html <<HTML
<!doctype html><html lang="fr"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1,user-scalable=no">
<title>Songo</title>$sdk
<style>html,body{margin:0;height:100%;overflow:hidden}canvas{width:100%;height:100%;touch-action:none}</style>
</head><body><canvas id="toile"></canvas><script src="moteur.js"></script><script src="jeu.js"></script></body></html>
HTML
  (cd $d && zip -qr ../songo-$cible.zip .)
done
