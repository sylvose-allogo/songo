---
title: "Décisions d’architecture"
subtitle: "Songo — SONGO-DOC-ARC-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-ARC-0002 |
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

Aucun.

**Liste des tableaux**

- Tableau TAB-0010 : ADR

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie ARC.

# 2. Objectifs


Consigner les décisions et leurs raisons.

# 3. Périmètre


Décisions observables dans le code.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Registre des décisions


**Tableau TAB-0010 : ADR**

| ID | Décision | Raison | Conséquence |
|------------|------------------------------------|---------------------------------------------|----------------------------------|
| ADR-001 | Position immuable | Explorer des coups sans altérer la partie | Copies de tableaux |
| ADR-002 | Patron de méthode (ReglesAbstraites) | Les variantes ne changent que le semis et la cession | Héritage |
| ADR-003 | Chaîne de FiltreCoups | Ajouter une restriction sans modifier le moteur | L’ordre des filtres compte |
| ADR-004 | Spring hors du domaine | Domaine testable et réutilisable | Assemblage manuel dans SongoRunner |
| ADR-005 | Negamax avec alpha-bêta | Jeu à information parfaite | Coût croissant avec la profondeur |
| ADR-006 | Parties web en mémoire | Simplicité | Perdues à l’arrêt ; 500 au plus |
| ADR-007 | Moteur partagé (songo-jeu) | Mêmes règles en local et sur le web | Vérifier chaque mode après un changement du moteur |
| ADR-008 | Deux clients web (Angular et React) | Clients alternatifs de la même API | Évaluer les corrections sur les deux clients |


## Mini jeu TikTok en Cocos Creator

Contexte : TikTok n’accepte plus les mini jeux HTML. Décision : sources dans songo-social/src, projet Cocos Creator assemblé par src/preparer.js. Alternatives : Unity (réécriture des règles en C#), LayaAir. Conséquence : une construction et un essai propres à TikTok.

# 7. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 8. Conclusions


Les raisons sont déduites du code et du ReadMe.md ; à confirmer par le responsable.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
