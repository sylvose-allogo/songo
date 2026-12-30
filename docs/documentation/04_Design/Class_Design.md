---
title: "Conception des classes"
subtitle: "Songo — SONGO-DOC-DES-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-DES-0002 |
| Catégorie | DES |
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

- Figure FIG-0004 : Diagramme de classes : moteur de règles
- Figure FIG-0005 : Diagramme de classes : partie, joueurs et vues

**Liste des tableaux**

- Tableau TAB-0012 : Patrons

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie DES.

# 2. Objectifs


Présenter les classes et leurs relations.

# 3. Périmètre


songo-jeu.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Moteur de règles


La figure FIG-0004 illustre ce point.

![ReglesAbstraites implémente Regles et applique des FiltreCoups.](../09_Diagrams/FIG-0004_classes_regles.png)

*Figure FIG-0004 : Diagramme de classes : moteur de règles. Source : FIG-0004_classes_regles.dot, établie d’après le code 1.0.0.*

# 7. Partie, joueurs et vues


La figure FIG-0005 illustre ce point.

![Partie utilise Regles, Joueur et Vue.](../09_Diagrams/FIG-0005_classes_joueurs.png)

*Figure FIG-0005 : Diagramme de classes : partie, joueurs et vues. Source : FIG-0005_classes_joueurs.dot, établie d’après le code 1.0.0.*

# 8. Principes et patrons


**Tableau TAB-0012 : Patrons**

| Patron | Application |
|------------------------|---------------------------------|
| Stratégie | Joueur, Vue |
| Patron de méthode | ReglesAbstraites |
| Chaîne de filtres | FiltreCoups |
| Objet valeur immuable | Position |
| Fabrique | FabriqueRegles |
| Injection de dépendances | SongoConfiguration, constructeurs |


## Modules du mini jeu TikTok

SongoJeu (composant Cocos) gère les écrans, les commandes, les tours et le son. Plateforme (fonctions) lit et écrit la sauvegarde et affiche les publicités. moteur.js fournit les règles ; moteur.d.ts en décrit les types.


# 9. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 10. Conclusions


Les dépendances vont vers les contrats Regles, Joueur et Vue.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
