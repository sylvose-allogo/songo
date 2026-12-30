---
title: "Présentation générale"
subtitle: "Songo — SONGO-DOC-PRJ-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-PRJ-0001 |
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

- Figure FIG-0001 : Diagramme de contexte
- Figure FIG-0008 : Cas d’utilisation

**Liste des tableaux**

- Tableau TAB-0001 : Identification du projet
- Tableau TAB-0002 : Modules Maven

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie PRJ.

# 2. Objectifs


Présenter le projet Songo.

# 3. Périmètre


Les cinq modules Maven et la journalisation.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Présentation


Le Songo (Songo’o) est un jeu de semailles à deux joueurs pratiqué en Afrique centrale. Le projet le propose en console, en Swing et sur le web, contre un humain ou contre l’ordinateur.

La figure FIG-0001 illustre ce point.

![Les joueurs utilisent Songo en console, Swing ou navigateur.](../09_Diagrams/FIG-0001_contexte.png)

*Figure FIG-0001 : Diagramme de contexte. Source : FIG-0001_contexte.dot, établie d’après le code 1.0.0.*

# 7. Identification


**Tableau TAB-0001 : Identification du projet**

| Attribut | Valeur |
|------------|-----------------------------------------|
| Projet | Songo |
| Organisation | Servicegiciel Inc |
| Responsable | Sylvose Allogo (sylvose.allogo@yahoo.com) |
| Version | 1.0.0 |
| Langage | Java 25, TypeScript, JavaScript |
| Construction | Maven, Spring Boot 4.2.1 |


# 8. Modules


**Tableau TAB-0002 : Modules Maven**

| Module | Rôle |
|-------------|-------------------------------|
| songo-jeu | Moteur, console, Swing |
| songo-web | Serveur et API REST |
| songo-angular | Interface Angular 22.3 |
| songo-react | Interface React 19.3 (Vite 8.4) |
| songo-social | Jeu pour les réseaux sociaux |


`songo-social` fournit le jeu pour les réseaux sociaux (JavaScript) et le mini jeu TikTok (Cocos Creator), dont les sources sont dans `songo-social/src`.

# 9. Acteurs et cas d’utilisation


Acteur unique : le joueur (un ou deux).

La figure FIG-0008 illustre ce point.

![Le joueur configure, joue, abandonne, consulte l’aide et vérifie les règles.](../09_Diagrams/FIG-0008_cas_utilisation.png)

*Figure FIG-0008 : Cas d’utilisation. Source : FIG-0008_cas_utilisation.dot, établie d’après le code 1.0.0.*

# 10. Objectifs, destinataires et limites

Le moteur calcule les coups autorisés, les captures et la fin de partie. Les interfaces web utilisent le même moteur par l’intermédiaire du serveur. La persistance après arrêt et le jeu à distance entre comptes ne sont pas décrits comme des fonctions disponibles.

| Destinataire | Sections utiles |
|----------------------|--------------------------------------------|
| Développeurs | Architecture et conception |
| Validation | Exigences, tests et traçabilité |
| Joueurs | Guide d’installation et manuel utilisateur |

Les règles traditionnelles varient selon les communautés : cette documentation décrit les choix du programme et ne constitue pas une règle universelle.


# 11. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 12. Conclusions


Le moteur unique de songo-jeu garantit les mêmes règles sur toutes les interfaces.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
