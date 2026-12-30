---
title: "Règles de gestion"
subtitle: "Songo — SONGO-DOC-REQ-0003"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-REQ-0003 |
| Catégorie | REQ |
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

- Tableau TAB-0007 : Variantes et options

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie REQ.

# 2. Objectifs


Définir les règles du jeu appliquées.

# 3. Périmètre


Variante Ewondo et Bulu (référence citée par le projet : Club Awalé) et options.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Matériel et semis


14 cases en deux rangées de 7, 70 graines, 5 par case. Le joueur sème les graines d’une de ses cases une à une. Avec 14 graines ou plus, après un tour sans la case de départ, le reste va uniquement chez l’adversaire.

# 7. Captures


- La dernière graine tombe chez l’adversaire et la case contient 2 à 4 graines.
- Les cases adverses précédentes contenant 2 à 4 graines sont prises en chaîne.
- Pas de prise si le semis finit sur la première case adverse ; en fin de grand tour sur cette case, une graine est prise.
- Grand chelem : aucune prise.

# 8. 7e case et solidarité


Jouer 1 ou 2 graines depuis la 7e case est interdit sauf contrainte ; elles reviennent alors à l’adversaire. Si le camp adverse est vide, il faut lui donner au moins 7 graines, sinon le maximum.

# 9. Fin et victoire


La partie finit quand un joueur atteint l’objectif (40 par défaut), qu’il reste moins de 10 graines, qu’aucun coup n’est possible ou que la limite de coups sans capture est atteinte (200, protection ajoutée par le programme). Sans objectif atteint, chacun ajoute les graines de son camp. Le gagnant atteint l’objectif et dépasse l’autre ; sinon la partie est nulle.

# 10. Variantes


**Tableau TAB-0007 : Variantes et options**

| Option | Effet |
|------------------|---------------------------------------------|
| --variante=simple | Sans grenier ni interdit de la 7e case |
| --septieme-stricte | 7e case : au moins 8 graines, capture ou contrainte |
| --victoire=36..70 | Objectif de graines |


# 11. Acteurs et déroulement

Le joueur humain choisit une case de son camp ; le joueur informatique choisit selon sa stratégie. Le moteur applique les règles et l’interface présente le résultat.

| Cas | Déroulement |
|------------------------|---------------------------------------------------------|
| Nouvelle partie | Choisir les options, initialiser le plateau, afficher le premier tour |
| Jouer | Sélectionner une case autorisée, appliquer le coup, afficher la position |
| Finir | Calculer les scores et afficher le résultat |

Scénario alternatif : le service web refuse un coup non autorisé ; le joueur choisit un coup permis ou lance une nouvelle partie. La variante simple modifie le semis et retire l’interdit standard de la 7e case.


## Règles du mini jeu TikTok

La 7e case stricte est toujours active et la variante d’initiation n’est pas proposée. Objectif de 40 graines et limite de 200 coups. Le bouton « Conseil » ne montre un coup qu’après une publicité regardée en entier. La publicité interstitielle est limitée à une par minute.


# 12. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 13. Conclusions


Les règles varient selon les communautés ; ce document décrit le choix du programme.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
