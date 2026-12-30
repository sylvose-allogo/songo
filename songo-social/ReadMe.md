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
- TikTok : mini jeu natif (Cocos Creator), voir [Mini jeu TikTok](#mini-jeu-tiktok)
- Absents : musique, publicité sur la version web, ordinateur glouton, choix du joueur qui commence

## Organisation

| Fichier | Rôle |
|---|---|
| `src/moteur.js` | Règles et ordinateur, **copie en JavaScript** du moteur Java : toute règle modifiée dans `songo-jeu` doit être reportée ici |
| `src/jeu.js` | Affichage, commandes, liaison avec les plateformes |
| `tests/moteurTest.js` | Conservation des graines sur 2000 parties aléatoires |
| `tests/genererParties.js`, `tests/Parite.java` | Comparaison avec les règles Java sur 8000 parties |
| `src/SongoJeu.ts`, `src/Plateforme.ts`, `src/moteur.d.ts` | Mini jeu TikTok : affichage, sauvegarde et publicité, types du moteur |
| `src/preparer.js` | Assemble le projet Cocos dans `dist/cocos/` |
| `tests/tiktokTest.mjs`, `tests/cc-simule.mjs`, `tests/crochets.mjs` | Essais TikTok avec Cocos et SDK simulés |
| `construire.sh` | Produit les quatre paquets dans `dist/` et assemble le projet Cocos dans `dist/cocos` |

## Construction, essai et tests

`mvn install` (depuis la racine) lance `sh construire.sh`, et le build échoue si l'une des quatre distributions n'est pas créée. Il faut `sh`, `zip` ou `7z` (Git Bash ne fournit pas `zip`), et Node (à défaut, celui que Maven installe dans `songo-angular/node`).

Le projet Cocos est dans `dist/cocos` : la construction et `mvn clean` le conservent.

```
sh construire.sh
node tests/moteurTest.js
mkdir -p /tmp/parite
javac -d /tmp/parite ../songo-jeu/src/main/java/com/songo/ga/modele/*.java ../songo-jeu/src/main/java/com/songo/ga/regles/*.java tests/Parite.java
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
| TikTok Mini Games | `dist/songo-tiktok.zip` (projet Cocos, à construire avec Cocos Creator ; pas téléversable tel quel) | Les jeux HTML ne sont plus acceptés ; voir [Mini jeu TikTok](#mini-jeu-tiktok) |

Aucun paquet n'a encore été essayé sur une plateforme, ni les sons ni les publicités n'y sont vérifiés. La version web a été essayée dans Chromium (7e case stricte, partie, reprise).

## Mini jeu TikTok

- Portrait, tactile ; contre l'ordinateur (profondeur 2, 4, 6) ou à deux
- Règle stricte de la 7e case toujours active
- Sons avec coupure, sauvegarde automatique et « Reprendre la partie »
- Publicité récompensée (bouton « Conseil ») et interstitielle (une par minute au plus)
- Absents : connexion TikTok, achats, partage, raccourci d'accueil

Préparation et essais (Node 22.18 ou plus) :

```
node src/preparer.js
node tests/tiktokTest.mjs
```

Le dossier `dist/cocos/` est assemblé depuis `src/` : modifier les sources dans `src/`, jamais les copies, puis relancer `preparer.js`. La scène, les fichiers `.meta` et les réglages créés par Cocos sont conservés ; les garder dans le dépôt.

### Dans Cocos Creator 3.8

1. Lancer `node src/preparer.js`, puis ajouter `songo-social/dist/cocos` dans Cocos Dashboard.
2. Créer une scène 2D, l'enregistrer sous `assets/principale.scene`, la définir comme scène de démarrage, en portrait 720 × 1280. `SongoJeu` s'ajoute seul au `Canvas`.
3. Vérifier dans la console que les scripts compilent sans erreur, en particulier l'import de `moteur.js`.
4. Dans l'aperçu, vérifier le menu et le plateau, les touches, les trois sons, la règle stricte de la 7e case et la reprise après rechargement.
5. Construire une sortie de type mini jeu, puis l'adapter à TikTok (point d'entrée, ressources, configuration) selon le [guide Cocos de TikTok](https://developers.tiktok.com/docs/en/build-mini-games-with-cocos). **Point le plus incertain : cette adaptation n'est pas écrite.**

### Portail TikTok (developers.tiktok.com)

1. Créer le compte développeur et l'organisation, puis faire vérifier l'entreprise.
2. Créer l'application « Mini Game » (nom, catégorie, régions, langues) et ajouter un compte de test.
3. Activer la publicité, créer les emplacements récompensé (obligatoire) et interstitiel, puis copier leurs identifiants dans `Publicites` (`src/Plateforme.ts`) et relancer `preparer.js`.
4. Rédiger et fournir les conditions d'utilisation et la politique de confidentialité.

### Essai et publication

1. Dans le dossier construit, installer `@ttmg/cli`, puis lancer `ttmg login` et `ttmg dev`.
2. Sur un téléphone, vérifier le son, la sauvegarde, les publicités (vues en entier, interrompues, indisponibles), la mise en arrière-plan et la disposition, surtout près du bouton de menu TikTok en haut à droite.
3. Respecter la taille du paquet : 30 Mo au total, dont 4 Mo pour le paquet principal.
4. Comparer le jeu aux [critères d'acceptation de TikTok](https://developers.tiktok.com/docs/en/acceptance-testing-guidlines). Non consultés : ils pourraient exiger des fonctions absentes (connexion, raccourci d'accueil).
5. Lancer `ttmg upload`, téléverser le même paquet sur le portail, essayer l'aperçu, puis soumettre à la revue.

### État

Non fait : ouverture dans Cocos Creator, construction et adaptation du paquet, essai dans TikTok, publicités réelles.

## Fonctionnalités détaillées par programme

### moteur.js

Moteur JavaScript, porté du moteur Java. Source : `src/moteur.js`

- Position initiale, coups légaux, semis, captures et fin de partie
- Variante initiation et 7e case stricte
- Scores finaux et vainqueur
- Ordinateur negamax avec élagage alpha-bêta

### jeu.js

Jeu sur canvas (web, Facebook, YouTube). Source : `src/jeu.js`

- Menu : facile, moyen, difficile ou à deux ; choix des règles et du son
- Plateau adapté au portrait et au paysage
- Sons, sauvegarde et reprise de la partie
- Publicité interstitielle selon la plateforme, au plus une par minute
- Pause et reprise selon la plateforme

### preparer.js

Assemblage du projet Cocos Creator. Source : `src/preparer.js`

- Copie les scripts, génère moteur.js et les sons
- Crée la configuration absente sans écraser celle de Cocos
- Options --sortie=DOSSIER et --aide

### Plateforme.ts

Accès à TikTok. Source : `src/Plateforme.ts`

- Lit et écrit la sauvegarde
- Publicité récompensée et interstitielle (au plus une par minute)
- Fonctionne hors TikTok avec sys.localStorage, sans publicité

### SongoJeu.ts

Composant Cocos du mini jeu TikTok. Source : `src/SongoJeu.ts`

- Menu : facile, moyen, difficile ou à deux
- Règle stricte de la 7e case toujours active
- Son, sauvegarde automatique et reprise
- Conseil contre une publicité récompensée ; publicité interstitielle
- Pause en arrière-plan

### moteur.d.ts

Types du moteur partagé. Source : `src/moteur.d.ts`

- Déclare Position, Choix_Regles et les fonctions de moteur.js

### moteurTest.js

Essai du moteur. Source : `tests/moteurTest.js`

- Joue 2000 parties et contrôle la conservation des 70 graines

### genererParties.js

Génération de parties. Source : `tests/genererParties.js`

- Produit 8000 parties avec leurs coups légaux pour la comparaison avec Java

### Parite.java

Parité Java et JavaScript. Source : `tests/Parite.java`

- Rejoue les parties et compare coups légaux, cases et scores

### tiktokTest.mjs

Essais du jeu TikTok simulé. Source : `tests/tiktokTest.mjs`

- Assemblage, publicités, son, sauvegarde, pause, reprise et parties complètes

### cc-simule.mjs

Simulation du module Cocos « cc ». Source : `tests/cc-simule.mjs`

- Nœuds, composants, sons, évènements et stockage simulés

### crochets.mjs

Résolution des modules pour les essais. Source : `tests/crochets.mjs`

- Redirige « cc » vers la simulation et résout les imports sans extension

### construire.sh

Construction des distributions. Source : `construire.sh`

- Vérifie les sources et les outils
- Construit web, Facebook, YouTube et TikTok
- Vérifie l'intégrité et le contenu de chaque archive
- Journalise et poursuit après l'échec d'une cible ; option -h, --aide
