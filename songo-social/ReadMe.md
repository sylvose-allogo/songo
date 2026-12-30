# songo-social : jeu vidéo pour les réseaux sociaux

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Module | `songo-social` |
| Chemin | `D:\Data\workspace\Songo\songo-social` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |

## But

Jouer au Songo dans un navigateur (canvas, tactile ou souris), sans serveur. Documentation générale : [ReadMe.md](../ReadMe.md).

## Fonctionnalités

- À deux sur le même appareil, ou contre l'ordinateur : facile, moyen, difficile (profondeur 2, 4, 6)
- 7e case normale ou stricte, comme `--septieme-stricte`
- Sons brefs (semis, prise, fin), avec bouton de coupure et respect du réglage YouTube
- Sauvegarde automatique de la partie et des réglages : « Reprendre la partie »
- Publicité interstitielle au retour au menu après une partie terminée (une par minute au plus)
- Règles songo ou initiation ; objectif de 40 graines et limite de 200 coups, fixes
- Plateau vertical ou horizontal selon l'écran
- Absents : musique, publicité sur la version web, ordinateur glouton, choix du joueur qui commence

## Organisation

| Fichier | Rôle |
|---|---|
| `src/moteur.js` | Règles et ordinateur, **copie en JavaScript** du moteur Java : toute règle modifiée dans `songo-jeu` doit être reportée ici |
| `src/jeu.js` | Affichage, commandes, liaison avec les plateformes |
| `tests/moteurTest.js` | Conservation des graines sur 2000 parties aléatoires |
| `tests/genererParties.js`, `tests/Parite.java` | Comparaison avec les règles Java sur 8000 parties |
| `construire.sh` | Produit les paquets dans `dist/` |

## Construction, essai et tests

Ce module n'est pas un module Maven : `mvn clean install` ne le construit pas. Il faut `sh` et `zip` (sous Windows, par exemple WSL ; Git Bash ne fournit pas `zip`), et Node pour les tests.

```
sh construire.sh
node tests/moteurTest.js
mkdir -p /tmp/parite
javac -d /tmp/parite ../songo-jeu/src/main/java/songo/modele/*.java ../songo-jeu/src/main/java/songo/regles/*.java tests/Parite.java
(cd tests && node genererParties.js) | java -cp /tmp/parite Parite
```

Essayer : ouvrir `dist/songo-web/index.html`.

## Publicité

- Facebook : renseigner `PLACEMENT_FACEBOOK` dans `src/jeu.js` (vide : aucune publicité).
- YouTube : activer la monétisation dans le portail développeur.

## Publication

| Plateforme | Paquet | À faire |
|---|---|---|
| Facebook Instant Games | `dist/songo-facebook.zip` | Créer l'application « Zero Permissions », téléverser, tester, demander la revue |
| YouTube Playables | `dist/songo-youtube.zip` | Obtenir l'accès au portail développeur, passer la suite de tests et la certification |
| TikTok Mini Games | aucun | Les jeux HTML ne sont plus acceptés : version native à créer (Cocos, par exemple), compte d'entreprise vérifié |

Aucun paquet n'a encore été essayé sur une plateforme, ni les sons ni les publicités n'y sont vérifiés. La version web a été essayée dans Chromium (7e case stricte, partie, reprise).
