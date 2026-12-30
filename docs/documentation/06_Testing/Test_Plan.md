---
title: "Plan de tests"
subtitle: "Songo — SONGO-DOC-TST-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TST-0001 |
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

- Tableau TAB-0015 : Niveaux

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TST.

# 2. Objectifs


Définir la stratégie.

# 3. Périmètre


Unitaire, intégration, régression, système et usabilité, mutation.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Stratégie


**Tableau TAB-0015 : Niveaux**

| Niveau | Commande | Objet |
|---------------------------------|---------------------------------|--------------------------------|
| Unitaire, intégration, régression | mvn test | Classes, assemblages, empreintes |
| Système et usabilité | mvn verify | Jar songo-exec.jar |
| Mutation | mvn -Pmutation test -pl songo-jeu | Seuil 80 % (non mesuré) |


# 7. Prérequis et données


JDK 25, Maven 3.9, accès à Maven Central au premier build. Les positions de test sont construites par la classe Outils. Les empreintes de RegressionTests ne changent que si une règle change volontairement.

# 8. Critères de sortie


Aucun échec ni erreur ; documentation et matrice à jour.

# 9. Usabilité avec des joueurs


Non réalisée. Protocole : 3 à 5 personnes jouent 5 coups contre l’ordinateur sans explication ; noter les hésitations.

# 10. Commandes complémentaires et consignation

| Commande | Portée prévue |
|----------------------|------------------------------------------------|
| mvn clean install | Construction et installation de tous les modules |
| sh songo-social/construire.sh | Création et vérification des quatre distributions |

Les positions ciblées sont construites avec Outils.poser et Outils.paire ; les régressions utilisent des générateurs pseudo-aléatoires à graines fixes. Les tests d’utilisabilité automatisés sont dans SystemeIT ; l’essai avec des joueurs reste à faire. Les tests manuels du navigateur sont à réaliser sur les deux interfaces.

Après chaque exécution, consigner la version, la date, le nombre de tests, le code de retour et les anomalies.


## Mini jeu TikTok

Automatisé : « node songo-social/tests/tiktokTest.mjs » (Node 22.18 ou plus), avec Cocos et SDK simulés. Manuel, à réaliser : aperçu dans Cocos Creator, puis téléphone avec TikTok (menu, sons, sauvegarde, publicités vues, interrompues ou indisponibles, arrière-plan, disposition, taille du paquet).


# 11. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 12. Conclusions


La couverture des clients web et du contrôleur REST reste à ajouter.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
