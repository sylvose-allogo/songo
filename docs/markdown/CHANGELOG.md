# Historique des modifications

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/CHANGELOG.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

Format inspiré de [Keep a Changelog](https://keepachangelog.com/fr/1.1.0/). L'archive ne contient pas d'historique Git : seule la version 1.0.0 est décrite.

## [Non publié] - 2026-12-30

### Modifié

- Paquets Java renommés selon le `groupId` : `com.songo.ga` et `com.songo.ga.web` (journaux Logback adaptés).
- Descriptions des POM, en-têtes de fonctionnalités et mise en forme du code.
- Corrigé : aide citant `target/songo.jar` au lieu de `songo-exec.jar`, nom du module `songo-social`, liens `../readMe.md`, doublon d'en-tête de `index.html`.
- Supprimé : méthodes inutilisées `Options.parDefaut()`, `avecOrdinateur()` et `estOrdinateur()` ; résultats des tests corrigés (73).
- Journaux nommés `<module>_YYYY-MM-DD_HH-MI-SS.log`, un seul fichier par module et par build, tests compris.
- `mvn clean` supprime les anciens `.log` avant la création des nouveaux.
- Chaque test exécuté, chaque coup joué en console et chaque fichier journal supprimé sont journalisés.

## [1.0.0] - 2026-12-29

### Ajouté

- Mini jeu TikTok natif (sources dans `songo-social/src`, Cocos Creator), non encore essayé sur TikTok.
- `mvn clean` supprime aussi `.angular`, `node`, `node_modules` et `dist`.
- Module `songo-social` : jeu JavaScript, paquets Facebook et YouTube.
- Swagger (OpenAPI 3.0.3) dans `docs/swagger/`.
- `REQUIREMENTS.md`, `ARCHITECTURE.md`, `DESIGN.md`, `TEST_PLAN.md`, `TRACEABILITY.md` et `CHANGELOG.md`.
- Jeu `songo-social` : son, sauvegarde, publicité, 7e case stricte.
- Moteur du Songo : semis, grenier, captures, grand chelem, 7e case, solidarité, fin de partie.
- Variantes `songo` et `simple`, restriction 7e case stricte.
- Ordinateurs alpha-bêta et glouton.
- Interfaces console, Swing, Angular et React ; API REST.
- Autotest `--test` et suites JUnit.
- Journaux d'exécution et extension de journal Maven (ajoutée après le build de 05:00 noté dans le ReadMe).
- Retrait de `.mvn/`, de `outils/` et de l'extension de journal ; la sortie de Maven n'est plus copiée dans `logs/`.

### Problèmes connus

- ANO-01 et ANO-03, voir [TEST_PLAN.md](TEST_PLAN.md).
