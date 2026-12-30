---
title: "Exigences non fonctionnelles"
subtitle: "Songo — SONGO-DOC-REQ-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-REQ-0002 |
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

- Tableau TAB-0006 : Exigences non fonctionnelles

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie REQ.

# 2. Objectifs


Spécifier les qualités attendues.

# 3. Périmètre


Portabilité, maintenabilité, sécurité, capacité.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Exigences


**Tableau TAB-0006 : Exigences non fonctionnelles**

| ID | Titre | Description | Critère | Vérification |
|-------------|-----------------------|---------------------------------------------|----------------------------------------|------------------------------------|
| REQ-NFUNC-001 | Portabilité | JDK 25 ou plus ; exécution console, Swing et navigateur. | Build avec release 25. | Journal songo-parent : BUILD SUCCESS |
| REQ-NFUNC-002 | Maintenabilité | Le domaine (modele, regles, joueur, jeu, vue) ne dépend pas de Spring. | Aucun import Spring dans ces paquets. | Contrôle statique à la génération |
| REQ-NFUNC-003 | Immuabilité | La position n’est jamais modifiée en place. | Les tableaux sont copiés. | TEST-UNIT-002 |
| REQ-NFUNC-004 | Traçabilité d’exécution | Un journal horodaté par lancement et par module testé. | Fichiers logs/<module>-date.log. | TEST-UNIT-029, TEST-UNIT-030 |
| REQ-NFUNC-005 | Sécurité | Le serveur web n’écoute que sur 127.0.0.1. | server.address=127.0.0.1. | Inspection de application.properties |
| REQ-NFUNC-006 | Capacité | 500 parties au plus en mémoire. | La moins récemment utilisée est retirée. | NOT_VERIFIED (aucun test automatisé) |
| REQ-NFUNC-007 | Non-régression | Les parties et choix de référence restent identiques. | Empreintes inchangées. | TEST-REGR-001, TEST-REGR-002 |
| REQ-NFUNC-008 | Partage du moteur | Toutes les interfaces utilisent la même logique de jeu. | Le serveur délègue les coups à songo-jeu. | TEST-INTEG-008 (partiel) |
| REQ-NFUNC-009 | Présentation accessible | Les interfaces web libellent les cases et désactivent les coups non disponibles. | Libellés et état des boutons vérifiés dans Angular et React. | TEST-MAN-001 (manuel proposé) |
| REQ-NFUNC-010 | Taille du paquet TikTok | Le paquet respecte les limites de la plateforme. | 30 Mo au plus, dont 4 Mo pour le paquet principal. | NOT_VERIFIED (paquet non construit) |


# 7. Limites

Aucun objectif de temps de réponse ou de disponibilité n’est établi. Une mesure de charge nécessiterait un protocole convenu. Les critères proposés doivent être confirmés avant de servir de seuils de réception.


# 8. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 9. Conclusions


Aucune exigence de performance chiffrée n’est définie dans les sources.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
