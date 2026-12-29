# songo-web : serveur web et API REST

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Module | `songo-web` |
| Chemin | `D:\Data\workspace\Songo\songo-web` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |

## But

Rendre le Songo jouable dans un navigateur à partir d'un seul jar.

## Rôle dans le projet

Serveur Spring Boot qui réunit les autres modules : il applique les règles de `songo-jeu` et sert les interfaces de `songo-angular` et `songo-react`.

## Fonctionnalités

- Page d'accueil http://127.0.0.1:8080/ avec les liens vers `/angular/` et `/react/`
- Création de parties, coups humains et coups de l'ordinateur
- Contrôle des coups par le serveur
- 500 parties au plus en mémoire : au-delà, la moins récemment utilisée est retirée ; toutes sont perdues à l'arrêt

## API REST

| Requête | Effet |
|---|---|
| `POST /api/parties` | Nouvelle partie |
| `POST /api/parties/{id}/coups/{case}` | Coup humain, case 0 à 13 |
| `POST /api/parties/{id}/ordinateur` | Coup de l'ordinateur |

Corps de la création :

```json
{"contreOrdinateur": true, "simple": false, "glouton": false, "septiemeStricte": false}
```

Réponse (état de la partie) :

| Champ | Sens |
|---|---|
| `id` | Identifiant de la partie |
| `cases` | Graines des 14 cases |
| `scores` | Scores des deux joueurs (finaux si la partie est finie) |
| `joueur` | Joueur au trait : 0 ou 1 |
| `coupsPermis` | Cases jouables |
| `tourOrdinateur` | Vrai si l'ordinateur doit jouer |
| `finie` | Vrai si la partie est terminée |
| `vainqueur` | 0 ou 1 ; -1 si nulle ou non terminée |

Codes d'erreur : 409 pour un coup refusé, 404 pour une partie inconnue.

Réglages fixes : objectif 40 graines, limite 200 coups sans capture, profondeur 6. Le joueur 1 commence ; l'ordinateur est le joueur 2.

## Sécurité

Le serveur n'écoute que sur `127.0.0.1` et n'a pas d'authentification. Ne pas l'exposer sur un réseau sans en ajouter une.

## Organisation

| Fichier | Rôle |
|---|---|
| `SongoWeb.java` | Démarrage, redirections et contrôleur REST |
| `ServiceParties.java` | Parties en mémoire et enchaînement des coups |
| `application.properties` | Adresse et port (`127.0.0.1:8080`) |
| `static/index.html` | Page d'accueil |
| `ServicePartiesTests.java` | Alternance des joueurs et refus des coups invalides |

## Construction et lancement

Depuis la racine :

```
mvn clean install
java -jar songo-web/target/songo-web.jar
```

## Tests

`ServicePartiesTests` vérifie le service. Le contrôleur REST n'a pas de test automatisé.

## Journaux

Lors d'un build Maven lancé depuis la racine, la sortie de ce module (compilation, tests, jar) est écrite dans `../logs/songo-web-YYYY-MM-DD-HH-MI-SS.log`.

Chaque lancement du serveur crée aussi un journal `songo-web-…` : messages du serveur, parties créées, coups joués et refusés.

Documentation générale, règles du jeu et journaux : [readMe.md](../readMe.md).
