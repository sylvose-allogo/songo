---
title: "Cas de tests"
subtitle: "Songo — SONGO-DOC-TST-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TST-0002 |
| Catégorie | TST |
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

- Tableau TAB-0016 : Cas de tests

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TST.

# 2. Objectifs


Inventorier les cas automatisés.

# 3. Périmètre


Cas lus dans les sources de test ; l’attendu est celui des assertions du code.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Cas


**Tableau TAB-0016 : Cas de tests**

| ID | Classe | Cas |
|--------------|-------------------|---------------------------------------------|
| TEST-UNIT-001 | ModeleTests | position initiale |
| TEST-UNIT-002 | ModeleTests | immuabilité |
| TEST-UNIT-003 | ReglesTests | prise avec |
| TEST-UNIT-004 | ReglesTests | chaîne jusqu'à la première case |
| TEST-UNIT-005 | ReglesTests | chaîne interrompue |
| TEST-UNIT-006 | ReglesTests | camp du joueur 1 adverse |
| TEST-UNIT-007 | ReglesTests | pas de prise chez soi |
| TEST-UNIT-008 | ReglesTests | première case seule |
| TEST-UNIT-009 | ReglesTests | fin de grand tour |
| TEST-UNIT-010 | ReglesTests | grand chelem |
| TEST-UNIT-011 | ReglesTests | la dernière case adverse évite le chelem |
| TEST-UNIT-012 | ReglesTests | 7e case faible |
| TEST-UNIT-013 | ReglesTests | solidarité inactive |
| TEST-UNIT-014 | ReglesTests | solidarité : 7 graines suffisent |
| TEST-UNIT-015 | ReglesTests | solidarité : maximum |
| TEST-UNIT-016 | ReglesTests | solidarité : grenier |
| TEST-UNIT-017 | ReglesTests | semis de 13 graines |
| TEST-UNIT-018 | ReglesTests | grenier de 16 graines |
| TEST-UNIT-019 | ReglesTests | compteur sans capture |
| TEST-UNIT-020 | ReglesTests | aucun coup sur case vide |
| TEST-UNIT-021 | ReglesTests | fin : objectif exact |
| TEST-UNIT-022 | ReglesTests | fin : 10 graines |
| TEST-UNIT-023 | ReglesTests | fin : limite et blocage |
| TEST-UNIT-024 | ReglesTests | scores finaux |
| TEST-UNIT-025 | ReglesTests | vainqueur |
| TEST-UNIT-026 | OptionsTests | valeurs par défaut |
| TEST-UNIT-027 | OptionsTests | toutes les options |
| TEST-UNIT-028 | OptionsTests | option refusée |
| TEST-INTEG-001 | IntegrationTests | victoire du joueur 1 |
| TEST-INTEG-002 | IntegrationTests | victoire du joueur 2 |
| TEST-INTEG-003 | IntegrationTests | l'ordinateur saisit la victoire |
| TEST-INTEG-004 | IntegrationTests | l'ordinateur évite une défaite immédiate |
| TEST-INTEG-005 | IntegrationTests | l'invite nomme le bon joueur |
| TEST-INTEG-006 | IntegrationTests | abandon et fin de saisie |
| TEST-REGR-001 | RegressionTests | 2000 parties de référence |
| TEST-REGR-002 | RegressionTests | choix de l'ordinateur |
| TEST-TIKTOK-001 | tiktokTest.mjs | assemblage, publicités, sauvegarde, pause, 200 parties strictes (simulés) |
| TEST-SYST-001 | SystemeIT | partie complète jusqu'au résultat |
| TEST-SYST-002 | SystemeIT | contre l'ordinateur |
| TEST-SYST-003 | SystemeIT | autotest |
| TEST-SYST-004 | SystemeIT | variante, ordinateur et restriction au choix |
| TEST-SYST-005 | SystemeIT | code d'erreur |
| TEST-SYST-006 | SystemeIT | l'aide cite toutes les options |
| TEST-SYST-007 | SystemeIT | erreur explicite suivie de l'aide |
| TEST-SYST-008 | SystemeIT | saisie invalide : message et nouvelle demande |
| TEST-SYST-009 | SystemeIT | invite : coups permis et sortie |
| TEST-SYST-010 | SystemeIT | saisie tolérante |
| TEST-UNIT-029 | JournalTests | racineDuProjet |
| TEST-UNIT-030 | JournalTests | nomDuFichier |
| TEST-UNIT-031 | ExtensionsTests | varianteSimpleSansInterditNiGrenier |
| TEST-UNIT-032 | ExtensionsTests | varianteSimpleConserveLesGraines |
| TEST-UNIT-033 | ExtensionsTests | septiemeStricte |
| TEST-UNIT-034 | ExtensionsTests | gloutonPrendLaCapture |
| TEST-UNIT-035 | ExtensionsTests | joueurGraphiqueAttendLeClic |
| TEST-UNIT-036 | ExtensionsTests | fermetureVautAbandon |
| TEST-INTEG-007 | ApplicationTests | contexteEtAide |
| TEST-INTEG-008 | ServicePartiesTests | humainPuisOrdinateur |
| TEST-INTEG-009 | ServicePartiesTests | refusDesCoupsInvalides |
| TEST-MAN-001 | Manuel (proposé) | un coup dans Angular et React, libellés et boutons vérifiés |


# 7. Scénarios de validation

| Scénario | Préparation et action | Résultat attendu | Cas détaillés |
|----------|----------------------------------|----------------------------------|----------------------------------|
| SCN-001 | Construire une position initiale | 14 cases de 5 graines, scores nuls | TEST-UNIT-001 |
| SCN-002 | Examiner une case vide | Aucun coup depuis cette case | TEST-UNIT-020 |
| SCN-003 | Finir un semis sur une case adverse de 2 à 4 graines | Prise, chaîne et grand chelem respectés | TEST-UNIT-003 à 011 |
| SCN-004 | Atteindre le seuil ou la limite | Fin détectée, scores calculés | TEST-UNIT-021 à 024 |
| SCN-005 | Faire jouer l’ordinateur | Choix légal | TEST-INTEG-003, 004, TEST-REGR-002 |
| SCN-006 | Créer une session web et jouer | État et tour cohérents | TEST-INTEG-008 |
| SCN-007 | Jouer un coup interdit | Refus | TEST-INTEG-009 |
| SCN-008 | Passer une option invalide | Message et code non nul | TEST-UNIT-028, TEST-SYST-005 |
| SCN-009 | Jouer un coup dans chaque interface web | Plateau et tour actualisés | TEST-MAN-001 |
| SCN-010 | Choisir variante et 7e case stricte | Règles appliquées | TEST-UNIT-031 à 033 |

Jeux de données : position initiale, chaînes de capture interrompues, 7e case faible, camp adverse vide. Consigner pour chaque échec l’identifiant, la version, les étapes, le résultat observé et la décision.


# 8. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 9. Conclusions


Un cas paramétré (préfixe de nom) produit plusieurs exécutions, d’où un nombre d’exécutions supérieur au nombre de lignes.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
