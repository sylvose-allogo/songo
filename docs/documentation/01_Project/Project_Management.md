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


Gouvernance documentaire, anomalies relevées et points ouverts du mini jeu TikTok.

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


Relevés pendant l’analyse et revérifiés le 2026-12-30 : quatre anomalies sont corrigées ; ANO-005 reste ouverte tant que le build Maven complet n’a pas été relancé.

**Tableau TAB-0004 : Registre des anomalies**

| ID | Constat | Correction proposée | État |
|---------|------------------------------------|---------------------|--------|
| ANO-001 | L’aide de SongoRunner indiquait « java -jar target/songo.jar », qui est la bibliothèque ; l’exécutable est songo-exec.jar. | Corriger TEXTE_AIDE. | Corrigée |
| ANO-002 | Options.parDefaut(), avecOrdinateur() et estOrdinateur() n’étaient appelées ni par le code ni par les tests. | Méthodes et Javadoc supprimées. | Corrigée |
| ANO-003 | Les ReadMe des modules songo-jeu, songo-angular, songo-react et songo-web liaient ../readMe.md alors que le fichier s’appelle ReadMe.md. | Corriger la casse du lien. | Corrigée |
| ANO-004 | Le ReadMe.md annonçait 72 tests ; il y en a 73 (46 unitaires au lieu de 45). | Tableau des résultats mis à jour. | Corrigée |
| ANO-005 | Build complet non relancé depuis le retrait de l’extension de journal et le renommage des paquets. | Lancer mvn clean install et conserver le journal. Compilation et 73 tests vérifiés sans Maven. | Ouverte |


# 9. Responsabilités proposées et cycle de vie

| Rôle | Responsabilité proposée |
|------------------------------|---------------------------------------------------|
| Développeur | Réviser les descriptions liées à ses modifications |
| Responsable fonctionnel | Valider les règles de jeu et les critères d’acceptation |
| Responsable des tests | Conserver les rapports d’exécution |
| Responsable de publication | Approuver la version documentaire |

Une modification commence en brouillon. Une revue vérifie les liens vers le code et les tests. L’approbation est enregistrée avec son auteur et sa date, et les versions approuvées sont conservées dans le dépôt de versions. Ces rôles restent à confirmer ; aucune approbation n’est enregistrée.


## Points ouverts du mini jeu TikTok et de la construction

- Créer la scène dans Cocos Creator et vérifier la compilation des scripts.
- Écrire l’adaptation du paquet Cocos à TikTok, puis construire le paquet.
- Faire vérifier l’entreprise sur le portail TikTok et créer les emplacements publicitaires (identifiants vides).
- Rédiger les conditions d’utilisation et la politique de confidentialité.
- Consulter les critères d’acceptation, essayer sur téléphone, puis soumettre à la revue.
- Exécuter « mvn clean install » (ANO-005, non vérifié).


# 10. Contraintes et hypothèses


Analyse du code source du projet Songo ; compilation et tests exécutés sans Maven, Spring étant remplacé par des substituts. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 11. Conclusions


ANO-005 est à clore avant l’approbation de la version 1.0.0.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
