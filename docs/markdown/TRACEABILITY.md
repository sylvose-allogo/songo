# Matrice de traçabilité

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/TRACEABILITY.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

Source des exigences : [REQUIREMENTS.md](REQUIREMENTS.md). Preuves : journaux du 2026-12-29 07:33. Aucune révision Git n'est fournie avec l'archive.

**Statuts** : Vérifié (test ou preuve réussie) ; Partiel (une partie seulement est testée, ou anomalie ouverte) ; Inspection (lecture du code) ; Non testé.

## Exigence vers conception, code et tests

| Exigence | Document | Implémentation | Tests | Statut |
|---|---|---|---|---|
| REQ-FUNC-0001 | DESIGN | `Position` | TEST-UNIT-01, TEST-UNIT-04, TEST-AUTO-01, TEST-EXT-01 | Vérifié |
| REQ-FUNC-0002 | DESIGN | `ReglesSongo.semer` | TEST-UNIT-04, TEST-REG-01 | Vérifié |
| REQ-FUNC-0003 | DESIGN | `RegleCapture` | TEST-UNIT-02, TEST-AUTO-01 | Vérifié |
| REQ-FUNC-0004 | DESIGN | `RegleCapture` | TEST-UNIT-02, TEST-AUTO-01 | Vérifié |
| REQ-FUNC-0005 | DESIGN | `RegleCapture` | TEST-UNIT-02, TEST-AUTO-01 | Vérifié |
| REQ-FUNC-0006 | DESIGN | `FiltreSeptiemeCase, ReglesSongo.cedeLesGraines` | TEST-UNIT-03, TEST-AUTO-01 | Partiel |
| REQ-FUNC-0007 | DESIGN | `FiltreSolidarite` | TEST-UNIT-03, TEST-AUTO-01 | Partiel |
| REQ-FUNC-0008 | DESIGN | `ReglesAbstraites.estFinie` | TEST-UNIT-04, TEST-AUTO-01 | Vérifié |
| REQ-FUNC-0009 | DESIGN | `ReglesAbstraites.scoresFinaux, vainqueur` | TEST-UNIT-04, TEST-INT-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0010 | DESIGN | `ReglesSimplifiees` | TEST-EXT-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0011 | DESIGN | `FiltreSeptiemeStricte` | TEST-EXT-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0012 | DESIGN | `JoueurOrdinateur` | TEST-INT-01, TEST-REG-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0013 | DESIGN | `JoueurGlouton` | TEST-EXT-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0014 | DESIGN | `JoueurHumain, VueConsole` | TEST-INT-01, TEST-USAB-01 | Vérifié |
| REQ-FUNC-0015 | DESIGN | `VueGraphique, PanneauSongo, JoueurGraphique` | TEST-EXT-01 | Partiel |
| REQ-FUNC-0016 | DESIGN | `Options` | TEST-UNIT-05 | Vérifié |
| REQ-FUNC-0017 | DESIGN | `SongoRunner` | TEST-SYS-01, TEST-USAB-01 | Vérifié |
| REQ-FUNC-0018 | DESIGN | `SongoRunner.TEXTE_AIDE` | TEST-INT-02, TEST-USAB-01 | Vérifié |
| REQ-FUNC-0019 | DESIGN | `Tests` | TEST-SYS-01, TEST-AUTO-01 | Vérifié |
| REQ-FUNC-0020 | DESIGN | `Partie` | TEST-INT-01, TEST-SYS-01 | Vérifié |
| REQ-FUNC-0021 | DESIGN | `SongoWeb.Controleur, ServiceParties.creer` | TEST-WEB-01 | Partiel |
| REQ-FUNC-0022 | DESIGN | `ServiceParties.jouer` | TEST-WEB-01 | Partiel |
| REQ-FUNC-0023 | DESIGN | `ServiceParties.jouerOrdinateur` | TEST-WEB-01 | Partiel |
| REQ-FUNC-0024 | DESIGN | `ServiceParties.session, Controleur` | TEST-WEB-01 | Partiel |
| REQ-FUNC-0025 | ARCHITECTURE | `ServiceParties.parties` | Aucun | Non testé |
| REQ-FUNC-0026 | ARCHITECTURE | `songo-angular, songo-react, SongoWeb.addViewControllers` | Aucun | Non testé |
| REQ-FUNC-0027 | ARCHITECTURE | `Journal` | TEST-UNIT-06 | Partiel |
| REQ-FUNC-0028 | ARCHITECTURE | `pom.xml` | Aucun | Non testé |
| REQ-NFUNC-0001 | ARCHITECTURE | `pom.xml` | Build (journaux) | Vérifié |
| REQ-NFUNC-0002 | ARCHITECTURE | `songo-jeu` | Inspection des imports, compilation sans Spring | Vérifié |
| REQ-NFUNC-0003 | ARCHITECTURE | `application.properties (songo-web)` | Aucun | Non testé |
| REQ-NFUNC-0004 | ARCHITECTURE | `ServiceParties` | Inspection | Inspection |
| REQ-NFUNC-0005 | ARCHITECTURE | `regles, joueur` | TEST-REG-01 | Vérifié |
| REQ-NFUNC-0006 | ARCHITECTURE | `ServiceParties (synchronized)` | Aucun | Non testé |
| REQ-NFUNC-0007 | ARCHITECTURE | `profil Maven mutation` | Non mesuré | Non testé |
| REQ-NFUNC-0008 | ARCHITECTURE | `main.ts, main.jsx` | Aucun | Non testé |

| REQ-FUNC-0029 | DESIGN | `songo-social/src` | `moteurTest.js` (graines seulement) | Partiel |
| REQ-FUNC-0035 | DESIGN | `songo-social/src` (`SongoJeu.ts`, `Plateforme.ts`) | `tiktokTest.mjs` (simulé) | Partiel |
| REQ-FUNC-0030 | DESIGN | `songo-social/construire.sh` | Aucun | Non testé |
| REQ-FUNC-0031 | DESIGN | `jeu.js : jouerSon` | Aucun | Non testé |
| REQ-FUNC-0032 | DESIGN | `jeu.js : charger, sauver` | Essai Chromium | Partiel |
| REQ-FUNC-0033 | DESIGN | `jeu.js : publicite` | Aucun | Non testé |
| REQ-FUNC-0034 | DESIGN | `moteur.js : coupsLegaux` | `Parite.java` | Vérifié |

## Test vers exigences

| Test | Exigences |
|---|---|
| TEST-UNIT-01 | REQ-FUNC-0001 |
| TEST-UNIT-02 | REQ-FUNC-0003, REQ-FUNC-0004, REQ-FUNC-0005 |
| TEST-UNIT-03 | REQ-FUNC-0006, REQ-FUNC-0007 |
| TEST-UNIT-04 | REQ-FUNC-0001, REQ-FUNC-0002, REQ-FUNC-0008, REQ-FUNC-0009 |
| TEST-UNIT-05 | REQ-FUNC-0016 |
| TEST-UNIT-06 | REQ-FUNC-0027 |
| TEST-EXT-01 | REQ-FUNC-0001, REQ-FUNC-0010, REQ-FUNC-0011, REQ-FUNC-0013, REQ-FUNC-0015 |
| TEST-INT-01 | REQ-FUNC-0009, REQ-FUNC-0012, REQ-FUNC-0014, REQ-FUNC-0020 |
| TEST-INT-02 | REQ-FUNC-0018 |
| TEST-REG-01 | REQ-FUNC-0002, REQ-FUNC-0012, REQ-NFUNC-0005 |
| TEST-SYS-01 | REQ-FUNC-0009, REQ-FUNC-0010, REQ-FUNC-0011, REQ-FUNC-0012, REQ-FUNC-0013, REQ-FUNC-0017, REQ-FUNC-0019, REQ-FUNC-0020 |
| TEST-USAB-01 | REQ-FUNC-0014, REQ-FUNC-0017, REQ-FUNC-0018 |
| TEST-WEB-01 | REQ-FUNC-0021, REQ-FUNC-0022, REQ-FUNC-0023, REQ-FUNC-0024 |
| TEST-AUTO-01 | REQ-FUNC-0001, REQ-FUNC-0003, REQ-FUNC-0004, REQ-FUNC-0005, REQ-FUNC-0006, REQ-FUNC-0007, REQ-FUNC-0008, REQ-FUNC-0019 |
