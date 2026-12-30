# Stratégie de tests

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/TEST_PLAN.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

## Objectifs et portée

Vérifier les règles, les joueurs, la ligne de commande, le jar exécutable et le service web. Outils : JUnit (Surefire, Failsafe), PIT.

## Niveaux et commandes (depuis la racine)

| Commande | Contenu |
|---|---|
| `mvn test` | Unitaire, extensions, intégration, régression, service web |
| `mvn verify` | Idem, puis système et usabilité sur `songo-exec.jar` |
| `mvn -Pmutation test -pl songo-jeu` | Mutation PIT, seuil 80 % |
| `java -jar songo-jeu/target/songo-exec.jar --test` | Autotest des règles (TEST-AUTO-01) |

## Inventaire et derniers résultats

Source : journaux `logs/*-2026-12-29-07-33-02.log` du projet (`BUILD SUCCESS`, aucun échec ni test ignoré).

| ID | Suite | Niveau | Cas réussis |
|---|---|---|---|
| TEST-UNIT-01 | `ModeleTests` | Unitaire | 2 |
| TEST-UNIT-02 | `ReglesTests : captures` | Unitaire | 16 |
| TEST-UNIT-03 | `ReglesTests : filtres` | Unitaire | 5 |
| TEST-UNIT-04 | `ReglesTests : moteur` | Unitaire | 8 |
| TEST-UNIT-05 | `OptionsTests` | Unitaire | 13 |
| TEST-UNIT-06 | `JournalTests` | Unitaire | 2 |
| TEST-EXT-01 | `ExtensionsTests` | Extensions | 6 |
| TEST-INT-01 | `IntegrationTests` | Intégration | 6 |
| TEST-INT-02 | `ApplicationTests` | Intégration Spring | 1 |
| TEST-REG-01 | `RegressionTests` | Régression | 2 |
| TEST-SYS-01 | `SystemeIT : système` | Système | 5 |
| TEST-USAB-01 | `SystemeIT : usabilité` | Usabilité automatisée | 5 |
| TEST-WEB-01 | `ServicePartiesTests` | Service web | 2 |
| **Total** | | | **73** |

TEST-AUTO-01 : les 13 contrôles ont réussi lors de la rédaction, sur les sources compilées avec un JDK 21 (hors Maven et Spring). La suite Maven n'a pas été relancée.

## Critères

- **Entrée** : JDK 25 final, Maven 3.9, dépôt complet.
- **Sortie** : aucun échec ; empreintes de régression inchangées, sauf changement de règle voulu ; anomalies bloquantes corrigées.

## Lacunes et tests à ajouter

| Priorité | Test proposé | Exigences |
|---|---|---|
| Haute | Contrôleur REST avec MockMvc (200, 400, 404, 409, 415, champ booléen absent) | REQ-FUNC-0021 à 0024 |
| Haute | Cas ANO-01 (7e case et solidarité) | REQ-FUNC-0006, 0007 |
| Moyenne | Éviction à la 501e partie, coups concurrents | REQ-FUNC-0025, REQ-NFUNC-0006 |
| Moyenne | Parcours navigateur Angular et React | REQ-FUNC-0026, REQ-NFUNC-0008 |
| Basse | Fenêtre Swing complète, journaux des tests, mesure de mutation | REQ-FUNC-0015, 0028, REQ-NFUNC-0007 |

Usabilité avec des joueurs (3 à 5 personnes) : non réalisée.

## Anomalies relevées

| ID | Constat | Preuve | Gravité proposée |
|---|---|---|---|
| ANO-01 | Camp adverse vide, cases 6 et 7 à 2 graines : seule la 7e case est permise, mais ses graines vont au score adverse ; l'adversaire ne reçoit rien sur le plateau, alors que la case 6 lui donnerait 1 graine. `FiltreSolidarite` compte des graines qui ne sont pas semées. | Reproduit (songo) : index 5 = 2, index 6 = 2 ; coups permis [6] ; scores [0, 2] | Moyenne, interprétation de la règle à confirmer |
| ANO-02 | Corrigée : l'aide citait `target/songo.jar`, bibliothèque non exécutable ; le jar à lancer est `songo-exec.jar`. | `SongoRunner`, `songo-jeu/pom.xml` | Faible |
| ANO-03 | `--aide`, `--test` et `--septieme-stricte` acceptent une valeur ignorée (`--test=abc`). | `Options.lire` | Faible |
| ANO-04 | Corrigée : `ReadMe.md` annonçait 45 tests unitaires et 72 au total au lieu de 46 et 73. | Journaux de 07:33, recompte du 2026-12-30 | Faible |
| ANO-05 | Corrigée : les ReadMe des modules pointaient vers `../readMe.md` au lieu de `ReadMe.md`. | ReadMe des modules | Faible |

## Jeu pour les réseaux sociaux

`node songo-social/tests/tiktokTest.mjs` : publicités, sauvegarde, pause et 200 parties strictes avec Cocos et SDK simulés.

`node songo-social/tests/moteurTest.js` : conservation des 70 graines. Parité avec Java (`Parite.java`) : 8000 parties, aucun écart. Essai Chromium : 7e case stricte et reprise réussies. Non testés : sons, publicités, plateformes.
