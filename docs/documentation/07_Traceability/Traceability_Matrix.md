---
title: "Matrice de traçabilité"
subtitle: "Songo — SONGO-DOC-TRC-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TRC-0001 |
| Catégorie | TRC |
| Version du document | 1.0.0 |
| Version du projet | 1.0.0 |
| Sources | Code source du projet Songo |
| Date de génération | 2026-12-29 |
| Auteur | Sylvose Allogo (rédaction assistée par IA, à réviser) |
| Statut | DRAFT |
| Révision source | UNKNOWN |
| Confidentialité | INTERNAL (proposée) |


**Historique des versions**

| Version | Date | Description |
|------------|------------|-------------------|
| 1.0.0 | 2026-12-29 | Première génération |


**Approbations**

| Rôle | Nom | Date |
|------------|------------|------------|
| Réviseur | À désigner | — |
| Approbateur | À désigner | — |


**Abréviations**

| Terme | Sens |
|------------|--------------------------|
| API | Interface de programmation |
| ADR | Décision d’architecture |
| JDK | Java Development Kit |
| REQ | Exigence |
| UC | Cas d’utilisation |
| DES | Élément de conception |


**Liste des figures**

Aucun.

**Liste des tableaux**

- Tableau TAB-0019 : Matrice principale
- Tableau TAB-0020 : Matrice inverse

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TRC.

# 2. Objectifs


Relier exigences, conception, code, tests et documents.

# 3. Périmètre


Toutes les exigences.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Exigences vers tests


**Tableau TAB-0019 : Matrice principale**

| Exigence | Conception | Implémentation | Tests | Document | Statut |
|-------------|------------|---------------------|---------------------------------------------|------------------|------------|
| REQ-FUNC-001 | DES-001 | Position | TEST-UNIT-001 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-002 | DES-002 | ReglesSongo | TEST-UNIT-017 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-003 | DES-002 | ReglesSongo | TEST-UNIT-018 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-004 | DES-003 | RegleCapture | TEST-UNIT-003, TEST-UNIT-004, TEST-UNIT-005, TEST-UNIT-006, TEST-UNIT-007, TEST-UNIT-008, TEST-UNIT-009 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-005 | DES-003 | RegleCapture | TEST-UNIT-010, TEST-UNIT-011 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-006 | DES-004 | FiltreSeptiemeCase | TEST-UNIT-012 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-007 | DES-004 | FiltreSolidarite | TEST-UNIT-013, TEST-UNIT-014, TEST-UNIT-015, TEST-UNIT-016 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-008 | DES-005 | ReglesAbstraites | TEST-UNIT-021, TEST-UNIT-022, TEST-UNIT-023, TEST-UNIT-020, TEST-UNIT-019 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-009 | DES-005 | ReglesAbstraites | TEST-UNIT-024, TEST-UNIT-025, TEST-INTEG-001, TEST-INTEG-002 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-010 | DES-006 | JoueurHumain | TEST-SYST-008, TEST-SYST-009, TEST-SYST-010, TEST-INTEG-006, TEST-INTEG-005 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-011 | DES-007 | JoueurOrdinateur | TEST-INTEG-003, TEST-INTEG-004, TEST-REGR-002 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-012 | DES-007 | JoueurGlouton | TEST-UNIT-034 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-013 | DES-008 | ReglesSimplifiees | TEST-UNIT-031, TEST-UNIT-032 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-014 | DES-008 | FiltreSeptiemeStricte | TEST-UNIT-033 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-015 | DES-009 | Options | TEST-UNIT-026, TEST-UNIT-027, TEST-UNIT-028, TEST-SYST-005, TEST-SYST-007 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-016 | DES-009 | SongoRunner | TEST-SYST-006, TEST-INTEG-007 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-017 | DES-010 | Tests | TEST-SYST-003 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-018 | DES-011 | PanneauSongo | TEST-UNIT-035, TEST-UNIT-036 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-019 | DES-012 | ServiceParties | TEST-INTEG-008, TEST-INTEG-009 | SONGO-DOC-REQ-0001 | Testé |
| REQ-FUNC-020 | DES-013 | main.ts / main.jsx | NOT_VERIFIED (aucun test automatisé) | SONGO-DOC-REQ-0001 | Non testé |
| REQ-FUNC-021 | DES-006 | Partie | TEST-INTEG-006, TEST-UNIT-036 | SONGO-DOC-REQ-0001 | Testé |
| REQ-NFUNC-001 | Architecture | — | Journal songo-parent : BUILD SUCCESS | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-002 | Architecture | — | Contrôle statique à la génération | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-003 | Architecture | — | TEST-UNIT-002 | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-004 | Architecture | — | TEST-UNIT-029, TEST-UNIT-030 | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-005 | Architecture | — | Inspection de application.properties | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-006 | Architecture | — | NOT_VERIFIED (aucun test automatisé) | SONGO-DOC-REQ-0002 | Non testé |
| REQ-NFUNC-007 | Architecture | — | TEST-REGR-001, TEST-REGR-002 | SONGO-DOC-REQ-0002 | Vérifié |
| REQ-NFUNC-008 | DES-012 | ServiceParties | TEST-INTEG-008 | SONGO-DOC-REQ-0002 | À valider |
| REQ-NFUNC-009 | DES-013 | main.ts / main.jsx | TEST-MAN-001 | SONGO-DOC-REQ-0002 | Non testé |


# 7. Code vers exigences


**Tableau TAB-0020 : Matrice inverse**

| Composant | Exigences |
|---------------------|--------------------------|
| Position | REQ-FUNC-001 |
| ReglesSongo | REQ-FUNC-002, REQ-FUNC-003 |
| RegleCapture | REQ-FUNC-004, REQ-FUNC-005 |
| FiltreSeptiemeCase | REQ-FUNC-006 |
| FiltreSolidarite | REQ-FUNC-007 |
| ReglesAbstraites | REQ-FUNC-008, REQ-FUNC-009 |
| JoueurHumain | REQ-FUNC-010 |
| JoueurOrdinateur | REQ-FUNC-011 |
| JoueurGlouton | REQ-FUNC-012 |
| ReglesSimplifiees | REQ-FUNC-013 |
| FiltreSeptiemeStricte | REQ-FUNC-014 |
| Options | REQ-FUNC-015 |
| SongoRunner | REQ-FUNC-016 |
| Tests | REQ-FUNC-017 |
| PanneauSongo | REQ-FUNC-018 |
| ServiceParties | REQ-FUNC-019 |
| main.ts / main.jsx | REQ-FUNC-020 |
| Partie | REQ-FUNC-021 |
| SongoJeu / Plateforme | REQ-FUNC-024 |
| tiktokTest.mjs (TEST-TIKTOK-001) | REQ-FUNC-024 |


# 8. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 9. Conclusions


Exigences sans test automatisé : REQ-FUNC-020, REQ-NFUNC-006 et REQ-NFUNC-010.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
