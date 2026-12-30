---
title: "Dépendances"
subtitle: "Songo — SONGO-DOC-TEC-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TEC-0002 |
| Catégorie | TEC |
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

- Figure FIG-0002 : Diagramme de composants (modules Maven)

**Liste des tableaux**

- Tableau TAB-0014 : Dépendances

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TEC.

# 2. Objectifs


Lister les outils et bibliothèques.

# 3. Périmètre


Versions déclarées dans les pom.xml et package.json.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Outils et bibliothèques


**Tableau TAB-0014 : Dépendances**

| Composant | Version | Usage |
|---------------------|-----------------|-------------------------------------|
| JDK | 25 ou plus | Compilation |
| Maven | 3.9 (build 3.9.9) | Construction |
| Spring Boot | 4.2.1 | starter, starter-webmvc, starter-test |
| PIT / greffon JUnit 5 | 1.25.6 / 1.2.3 | Mutation (profil mutation) |
| frontend-maven-plugin | 1.15.1 | Construction web |
| exec-maven-plugin | 3.6.1 | Lancement de construire.sh |
| sh, zip ou 7z | non fixée | Distributions de songo-social |
| Node | 22.24.0 | Construction web |
| Cocos Creator | 3.8 | Mini jeu TikTok |
| @ttmg/cli | non fixée | Essai et envoi TikTok |
| @angular/* | 22.3.x | Interface Angular |
| TypeScript | ~6.0.0 | Angular |
| react, react-dom | 19.3.1 | Interface React |
| vite / plugin-react | 8.4.6 / 6.4.0 | Construction React |


# 7. Dépendances internes


La figure FIG-0002 illustre ce point.

![songo-web dépend de songo-jeu, songo-angular et songo-react.](../09_Diagrams/FIG-0002_composants.png)

*Figure FIG-0002 : Diagramme de composants (modules Maven). Source : FIG-0002_composants.dot, établie d’après le code 1.0.0.*

# 8. Précisions de configuration

Le parent Maven songo-parent est en version 1.0.0. Angular est déclaré en 22.3.4 pour ses bibliothèques principales, avec CLI et build 22.3.2. Les fichiers package-lock.json précisent les versions résolues. Pour développer les interfaces seules, le ReadMe.md indique Node 22.22.3 ou plus.

L’adresse et le port du serveur sont définis dans songo-web/src/main/resources/application.properties ; les options du jeu local sont lues par Options. Lors d’une mise à jour, vérifier ensemble les POM, les manifestes npm et les fichiers de verrouillage.


# 9. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 10. Conclusions


Les versions transitives sont gérées par Spring Boot et les fichiers package-lock.json.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
