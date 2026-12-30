---
title: "Architecture logicielle"
subtitle: "Songo — SONGO-DOC-ARC-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-ARC-0001 |
| Catégorie | ARC |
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
- Figure FIG-0002 : Diagramme de composants (modules Maven)
- Figure FIG-0003 : Diagramme de paquets de songo-jeu
- Figure FIG-0006 : Déroulement d’un tour de jeu
- Figure FIG-0007 : Diagramme de déploiement

- Figure FIG-0009 : Séquence d’un coup web

**Liste des tableaux**

- Tableau TAB-0008 : Parties prenantes
- Tableau TAB-0009 : API REST

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie ARC.

# 2. Objectifs


Décrire l’organisation du système.

# 3. Périmètre


Vues contexte, composants, paquets, exécution et déploiement.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Parties prenantes et préoccupations


**Tableau TAB-0008 : Parties prenantes**

| Partie prenante | Préoccupation | Vue |
|----------------|-------------------------|-------------------|
| Joueur | Règles justes, simplicité | Contexte, exécution |
| Développeur | Extension et tests | Composants, paquets |
| Exploitant local | Lancement et journaux | Déploiement |


# 7. Vue de contexte


La figure FIG-0001 illustre ce point.

![Les joueurs utilisent Songo en console, Swing ou navigateur.](../09_Diagrams/FIG-0001_contexte.png)

*Figure FIG-0001 : Diagramme de contexte. Source : FIG-0001_contexte.dot, établie d’après le code 1.0.0.*

# 8. Vue des composants


La figure FIG-0002 illustre ce point.

![songo-web dépend de songo-jeu, songo-angular et songo-react.](../09_Diagrams/FIG-0002_composants.png)

*Figure FIG-0002 : Diagramme de composants (modules Maven). Source : FIG-0002_composants.dot, établie d’après le code 1.0.0.*

# 9. Vue des paquets


Spring reste en périphérie : modele, regles, joueur, jeu et vue n’importent aucune classe Spring (contrôlé à la génération).

La figure FIG-0003 illustre ce point.

![La racine assemble jeu, joueurs, règles, vues et modèle.](../09_Diagrams/FIG-0003_paquets.png)

*Figure FIG-0003 : Diagramme de paquets de songo-jeu. Source : FIG-0003_paquets.dot, établie d’après le code 1.0.0.*

# 10. Vue d’exécution


La figure FIG-0006 illustre ce point.

![Boucle : fin, affichage, choix, application du coup.](../09_Diagrams/FIG-0006_deroulement.png)

*Figure FIG-0006 : Déroulement d’un tour de jeu. Source : FIG-0006_deroulement.dot, établie d’après le code 1.0.0.*

# 11. Déploiement


La figure FIG-0007 illustre ce point.

![Poste local : JVM, navigateur sur 127.0.0.1:8080.](../09_Diagrams/FIG-0007_deploiement.png)

*Figure FIG-0007 : Diagramme de déploiement. Source : FIG-0007_deploiement.dot, établie d’après le code 1.0.0.*

# 12. Données et sécurité


Aucune base de données : l’état d’une partie est en mémoire. Les journaux sont des fichiers texte. Le serveur écoute sur 127.0.0.1, sans authentification : ne pas l’exposer sur un réseau.

# 13. Interfaces entre composants


**Tableau TAB-0009 : API REST**

| Requête | Effet | Erreurs |
|-----------------------------------|---------------------------------------------|------------|
| POST /api/parties | Créer une partie (contreOrdinateur, simple, glouton, septiemeStricte) | — |
| POST /api/parties/{id}/coups/{case} | Coup humain, case 0 à 13 | 404, 409 |
| POST /api/parties/{id}/ordinateur | Coup de l’ordinateur | 404, 409 |


La réponse contient id, cases, scores, joueur, coupsPermis, tourOrdinateur, finie et vainqueur (-1 si nulle ou non terminée).

# 14. Vue logique, vue physique et données

Le modèle Position représente un état. Regles fournit les opérations du moteur. Joueur choisit un coup et Vue présente les informations. Partie orchestre le jeu local. ServiceParties conserve les sessions web.

Le parent Maven agrège songo-jeu, songo-angular, songo-react et songo-web. Le serveur dépend des trois autres modules. Les clients web transmettent les actions à l’API et ne contiennent pas les règles du jeu.

Le serveur produit un jar exécutable et sert les ressources sous /angular/ et /react/, sur 127.0.0.1:8080.

Les sessions web sont indexées par identifiant, limitées à 500 et restent en mémoire.

# 15. Séquence d’un coup web

![Du navigateur au moteur, puis tour facultatif de l’ordinateur.](../09_Diagrams/FIG-0009_sequence_web.png)

*Figure FIG-0009 : Séquence d’un coup web. Source : FIG-0009_sequence_web.mmd, établie d’après SongoWeb.java et ServiceParties.java.*


Le mini jeu TikTok est un projet Cocos Creator assemblé dans songo-social/dist/cocos par src/preparer.js : SongoJeu gère l’affichage, Plateforme la sauvegarde et la publicité, et moteur.js est généré. Toutes les sources sont dans songo-social/src et les essais dans songo-social/tests.

Le module songo-social s’exécute entièrement dans le navigateur. Il contient une copie JavaScript des règles, à maintenir avec le moteur Java. Il s’appuie sur Web Audio et sur les SDK des plateformes pour la sauvegarde et la publicité.

# 16. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 17. Conclusions


L’architecture permet d’ajouter une interface, une variante ou un joueur sans modifier la boucle de jeu.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
