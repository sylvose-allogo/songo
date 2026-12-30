---
title: "Rapport de tests"
subtitle: "Songo — SONGO-DOC-TST-0003"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TST-0003 |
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

- Tableau TAB-0017 : Exécution
- Tableau TAB-0018 : Résultats par classe

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TST.

# 2. Objectifs


Rapporter les résultats observés.

# 3. Périmètre


Journaux du dossier logs/, build du 2026-12-29 à 07:33 (Windows). Les tests n’ont pas été relancés pendant la génération.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Synthèse


**Tableau TAB-0017 : Exécution**

| Attribut | Valeur |
|-----------------|---------------------------------------------|
| Identifiant | RUN-2026-12-29-07-33-02 |
| Version | 1.0.0 |
| Exécutés | 73 |
| Échecs et erreurs | 0 |
| Verdict | BUILD SUCCESS (code de retour Maven non consigné) |


# 7. Détail


**Tableau TAB-0018 : Résultats par classe**

| Classe | Exécutés | Échecs | Erreurs | Ignorés | Durée (s) |
|-------------------|------------|------------|------------|------------|------------|
| ApplicationTests | 1 | 0 | 0 | 0 | 1.410 |
| JournalTests | 2 | 0 | 0 | 0 | 0.020 |
| ModeleTests | 2 | 0 | 0 | 0 | 0.013 |
| OptionsTests | 13 | 0 | 0 | 0 | 0.016 |
| ReglesTests | 29 | 0 | 0 | 0 | 0.030 |
| IntegrationTests | 6 | 0 | 0 | 0 | 0.018 |
| RegressionTests | 2 | 0 | 0 | 0 | 0.442 |
| ExtensionsTests | 6 | 0 | 0 | 0 | 0.165 |
| SystemeIT | 10 | 0 | 0 | 0 | 12.20 |
| ServicePartiesTests | 2 | 0 | 0 | 0 | 0.157 |


Jeu songo-social (2026-12-29) : 2000 parties sans perte de graines ; 8000 parties identiques aux règles Java (JDK 21) ; essai Chromium réussi (7e case stricte, reprise). Mini jeu TikTok : essais tiktokTest.mjs réussis avec Cocos et SDK simulés (200 parties). Sons, publicités et plateformes non testés.

Construction de songo-social (2026-12-29) : les quatre archives sont créées et vérifiées ; une panne provoquée sur TikTok fait échouer le script après la construction des trois autres. Bilan Maven SUCCESS et FAILURE vérifié sur une maquette sans Spring Boot (exec-maven-plugin 3.1.0). Le build complet « mvn clean install » n’a pas été relancé.

# 8. Anomalies


Aucun échec. Des avertissements signalent le chargement dynamique de l’agent Byte Buddy par les bibliothèques de test ; une future version du JDK l’interdira par défaut.

# 9. Portée de la preuve

Les résultats ci-dessus proviennent des journaux fournis avec l’archive. Les tests n’ont été relancés pendant la génération : ces résultats sont historiques et ne remplacent pas une exécution sur l’environnement cible.

| Champ de la prochaine exécution | Valeur |
|---------------------------------|---------------|
| Identifiant d’exécution | À renseigner |
| Commande et type | À renseigner |
| Exécutés, réussis, échoués | Non mesuré |
| Code de retour | Non disponible |
| Rapport et anomalies | À renseigner |


# 10. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 11. Conclusions


73 exécutions, 0 échec ou erreur. La mutation et l’usabilité avec des joueurs ne sont pas mesurées.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
