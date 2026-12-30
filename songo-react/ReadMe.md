# songo-react : interface web React

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Module | `songo-react` |
| Chemin | `D:\Data\workspace\Songo\songo-react` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |

## But

Permettre de jouer au Songo dans un navigateur, avec une interface écrite en React 19.3 (JavaScript, Vite 8.4).

## Rôle dans le projet

Module d'affichage seulement : il ne contient **aucune règle du jeu**. Il envoie les demandes à l'API de `songo-web`, qui applique les règles et renvoie l'état de la partie. `songo-angular` offre les mêmes fonctions avec une autre technologie. La construction produit des fichiers statiques, mis dans un jar que `songo-web` sert sous `/react/`.

## Fonctionnalités

- Plateau de 14 cases : joueur 2 en haut, joueur 1 en bas, avec les graines capturées
- Cases à cocher : contre l'ordinateur (cochée par défaut), variante simple, ordinateur glouton, 7e case stricte
- Bouton « Nouvelle partie » (les options s'appliquent à la partie suivante)
- Seules les cases permises sont cliquables ; l'ordinateur joue après une pause de 0,7 seconde
- Statut : tour en cours, victoire ou partie nulle, message si le serveur ne répond pas
- Libellé accessible sur chaque case (joueur, numéro, nombre de graines)

## Échanges avec le serveur

| Action | Requête |
|---|---|
| Nouvelle partie | `POST /api/parties` |
| Coup du joueur | `POST /api/parties/{id}/coups/{case}` (0 à 13) |
| Coup de l'ordinateur | `POST /api/parties/{id}/ordinateur` |

## Organisation

| Fichier | Rôle |
|---|---|
| `src/main.jsx` | Composant `App` : affichage et appels à l'API |
| `index.html`, `src/styles.css` | Page et style |
| `vite.config.js` | Construction vers `/react/` et relais de `/api` |
| `package.json`, `pom.xml` | Dépendances et intégration Maven |

## Construction

Depuis la racine : `mvn clean install` (ordre : `songo-jeu`, les deux interfaces, puis `songo-web`). Maven télécharge Node 22.24.0 dans le module, puis lance `npm install` et `npm run build`. Résultat : `target/classes/static/react/`. `mvn clean` supprime aussi `.angular`, `node`, `node_modules` et `dist`.

## Développement

1. Démarrer le serveur : `java -jar songo-web/target/songo-web.jar` (depuis la racine).
2. Dans `songo-react` : `npm install`, puis `npm run dev` (Node 22.22.3 ou plus). Le serveur de développement Vite démarre.
3. Ouvrir l'adresse affichée par Vite (port 5173 par défaut, chemin `/react/`) ; les appels `/api` sont relayés vers http://127.0.0.1:8080.

## Tests

Pas de test automatisé propre à ce module. La construction et le parcours d'un coup dans le navigateur (avec un serveur de test) sont notés dans le ReadMe général.

## Journaux

La construction de ce module n'écrit pas de fichier journal ; sa sortie s'affiche à la console.

`npm run build` ou `npm run dev` lancés seuls n'en écrivent pas non plus.

Documentation générale, règles du jeu et journaux : [ReadMe.md](../ReadMe.md).

## Fonctionnalités détaillées par programme

### main.jsx

Interface React. Source : `src/main.jsx`

- Plateau de 14 cases et scores
- Options : contre l'ordinateur, variante simple, glouton, 7e case stricte
- Nouvelle partie, coups du joueur et réponse différée de l'ordinateur
- Message si le serveur ne répond pas
- Envoie ses actions au journal songo-react

### styles.css

Styles de l'interface React. Source : `src/styles.css`

- Mise en page, plateau et cases

### vite.config.js

Configuration Vite. Source : `vite.config.js`

- Construit l'interface React sous /react/ et relaie l'API en développement
