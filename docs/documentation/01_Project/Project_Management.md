---
title: "Gestion du projet"
subtitle: "Songo — SONGO-DOC-PRJ-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-PRJ-0002 |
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

- Tableau TAB-0003 : Rôles documentaires
- Tableau TAB-0004 : Registre des anomalies

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie PRJ.

# 2. Objectifs


Décrire les rôles, les versions et les points ouverts.

# 3. Périmètre


Gouvernance documentaire et anomalies relevées.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Rôles


**Tableau TAB-0003 : Rôles documentaires**

| Rôle | Personne |
|---------------------|--------------|
| Propriétaire / auteur | Sylvose Allogo |
| Réviseur technique | À désigner |
| Approbateur | À désigner |


# 7. Versionnement


Version applicative 1.0.0 (pom.xml). Aucun dépôt Git n’est présent dans l’archive analysée : la révision source est UNKNOWN. États d’un document : DRAFT, IN_REVIEW, APPROVED, PUBLISHED.

# 8. Anomalies et points ouverts


Relevés pendant l’analyse ; le code n’a pas été modifié.

**Tableau TAB-0004 : Registre des anomalies**

| ID | Constat | Correction proposée |
|------------|---------------------------------------------|---------------------------------------|
| ANO-001 | L’aide de SongoRunner indique « java -jar target/songo.jar », qui est la bibliothèque ; l’exécutable est songo-exec.jar. | Corriger TEXTE_AIDE. |
| ANO-002 | Options.parDefaut(), avecOrdinateur() et estOrdinateur() ne sont appelées ni par le code ni par les tests. | Supprimer ces méthodes et leur Javadoc. |
| ANO-003 | Les ReadMe des modules lient ../readMe.md alors que le fichier s’appelle ReadMe.md (lien rompu sur un système sensible à la casse). | Corriger la casse du lien. |
| ANO-004 | Le ReadMe.md annonce 72 tests réussis ; les journaux du build de 07:33 en montrent 73. | Mettre à jour le tableau des résultats. |
| ANO-005 | Le ReadMe.md indique que le build complet avec l’extension de journal reste à faire ; les journaux du 2026-12-29 à 07:33 montrent un BUILD SUCCESS. | Actualiser la note. |


# 9. Responsabilités proposées et cycle de vie

| Rôle | Responsabilité proposée |
|------------------------------|---------------------------------------------------|
| Développeur | Réviser les descriptions liées à ses modifications |
| Responsable fonctionnel | Valider les règles de jeu et les critères d’acceptation |
| Responsable des tests | Conserver les rapports d’exécution |
| Responsable de publication | Approuver la version documentaire |

Une modification commence en brouillon. Une revue vérifie les liens vers le code et les tests. L’approbation est enregistrée avec son auteur et sa date, et les versions approuvées sont conservées dans le dépôt de versions. Ces rôles restent à confirmer ; aucune approbation n’est enregistrée.


# 10. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 11. Conclusions


Les anomalies sont à traiter avant l’approbation de la version 1.0.0.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
