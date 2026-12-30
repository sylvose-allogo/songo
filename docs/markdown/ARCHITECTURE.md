# Architecture logicielle

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/ARCHITECTURE.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

## Vue d'ensemble

Un moteur Java autonome (`songo-jeu`), réutilisé par un serveur Spring Boot (`songo-web`) qui sert deux interfaces web. Les règles n'existent qu'à un endroit : le moteur. Exception : `songo-social` en contient une copie en JavaScript.

```mermaid
flowchart LR
    Console[Console] --> Jeu[songo-jeu]
    Swing[Fenêtre Swing] --> Jeu
    Angular[songo-angular] -->|HTTP JSON| Web[songo-web]
    React[songo-react] -->|HTTP JSON| Web
    Web --> Jeu

    TikTok[TikTok] --> Cocos["songo-social/dist/cocos (Cocos Creator, assemblé depuis src)"]
    Social[Facebook / YouTube] --> JS["songo-social (règles copiées en JavaScript)"]```

*FIG-0001 : contexte et conteneurs.*

## Modules Maven (parent `songo-parent`)

| Module | Rôle | Dépend de |
|---|---|---|
| `songo-jeu` | Règles, joueurs, partie, console, Swing | Spring Boot (périphérie seulement) |
| `songo-angular` | Interface Angular 22.3 | aucun module |
| `songo-react` | Interface React 19.3, Vite 8.4 | aucun module |
| `songo-web` | API REST, pages statiques | les trois autres |

## Paquets de `songo-jeu`

```mermaid
flowchart TD
    racine["songo (Spring, options)"] --> jeu
    racine --> joueur
    racine --> vue
    racine --> regles
    jeu --> joueur
    jeu --> regles
    jeu --> vue
    joueur --> regles
    joueur --> vue
    regles --> modele
    joueur --> modele
    vue --> modele
    jeu --> modele
```

*FIG-0002 : dépendances entre paquets.*

## Déploiement

| Livrable | Lancement |
|---|---|
| `songo-jeu/target/songo-exec.jar` | `java -jar songo-jeu/target/songo-exec.jar` |
| `songo-web/target/songo-web.jar` | `java -jar songo-web/target/songo-web.jar`, puis http://127.0.0.1:8080/ |

En développement, les serveurs Angular et Vite relaient `/api` vers `http://127.0.0.1:8080`.

## Décisions d'architecture

| ID | Décision | Conséquence |
|---|---|---|
| ADR-01 | Domaine sans Spring | Testable et réutilisable ; l'assemblage est dans `SongoRunner` et `ServiceParties` |
| ADR-02 | `Position` immuable | La recherche explore des coups sans altérer la partie |
| ADR-03 | Règles contrôlées côté serveur | Le client ne peut pas imposer un coup interdit |
| ADR-04 | État web en mémoire, LRU de 500 | Simple ; perdu à l'arrêt, une seule instance |
| ADR-05 | Écoute locale sans authentification | À sécuriser avant toute exposition réseau |
| ADR-06 | `songo-social` sans serveur, règles copiées en JavaScript | Règles à maintenir à deux endroits |
| ADR-07 | Mini jeu TikTok natif en Cocos Creator | Moteur généré depuis `songo-social/src`, construction propre à TikTok |

## Qualités et limites

- **Extensibilité** : nouveaux `Regles`, `Joueur`, `Vue` et `FiltreCoups`.
- **Sécurité** : ni authentification ni limitation de débit ; l'identifiant UUID est la seule référence à une partie.
- **Concurrence** : table des parties synchronisée et verrou par partie.
- **Journalisation** : `Journal` (exécution) et `pom.xml` (journaux des tests, nettoyage).

API : [swagger/openapi.yaml](../swagger/openapi.yaml). Détails : [DESIGN.md](DESIGN.md).
