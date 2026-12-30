---
title: "Historique des modifications"
subtitle: "Songo — SONGO-DOC-PRJ-0003"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-PRJ-0003 |
| Catégorie | PRJ |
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

Aucun.

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie PRJ.

# 2. Objectifs


Tracer les évolutions.

# 3. Périmètre


Version logicielle et documentation.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Version 1.0.0


**Logiciel** : moteur Songo (variantes songo et simple), console, Swing, serveur REST, interfaces Angular et React, journaux Maven et d’exécution.

**Réseaux sociaux** : jeu JavaScript (songo-social) avec son, sauvegarde, publicité et 7e case stricte ; paquets web, Facebook, YouTube et TikTok (projet Cocos).

**TikTok** : projet Cocos Creator natif (son, sauvegarde, publicité, 7e case stricte), non encore construit ni essayé sur TikTok.

**Construction** : `songo-social` est un module Maven ; `mvn install` lance `sh construire.sh` et le build échoue si l’une des quatre distributions n’est pas créée. `mvn clean` supprime aussi `.angular`, `node`, `node_modules` et `dist`, sauf `songo-social/dist/cocos`.

**Paquets Java** : `com.songo.ga` et `com.songo.ga.web`, conformes au `groupId` Maven.

**Documentation** : première génération (statut DRAFT).

# 7. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 8. Conclusions


Aucune version antérieure n’est documentée.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
