---
title: "Conception détaillée"
subtitle: "Songo — SONGO-DOC-DES-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-DES-0001 |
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

Aucun.

**Liste des tableaux**

- Tableau TAB-0011 : Éléments de conception

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie DES.

# 2. Objectifs


Décrire les mécanismes internes.

# 3. Périmètre


Algorithmes et états.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Éléments de conception


**Tableau TAB-0011 : Éléments de conception**

| ID | Élément | Classes | Exigences |
|------------|-----------------------|----------------------------------------|--------------------------|
| DES-001 | Modèle de position | Position | REQ-FUNC-001 |
| DES-002 | Semis | ReglesSongo | REQ-FUNC-002, REQ-FUNC-003 |
| DES-003 | Captures | RegleCapture | REQ-FUNC-004, REQ-FUNC-005 |
| DES-004 | Filtres de coups | FiltreSeptiemeCase, FiltreSolidarite | REQ-FUNC-006, REQ-FUNC-007 |
| DES-005 | Fin et décompte | ReglesAbstraites | REQ-FUNC-008, REQ-FUNC-009 |
| DES-006 | Saisie et boucle de jeu | JoueurHumain, Partie | REQ-FUNC-010, REQ-FUNC-021 |
| DES-007 | Joueurs automatiques | JoueurOrdinateur, JoueurGlouton | REQ-FUNC-011, REQ-FUNC-012 |
| DES-008 | Variantes | ReglesSimplifiees, FiltreSeptiemeStricte | REQ-FUNC-013, REQ-FUNC-014 |
| DES-009 | Ligne de commande | Options, SongoRunner | REQ-FUNC-015, REQ-FUNC-016 |
| DES-010 | Autotest | Tests | REQ-FUNC-017 |
| DES-011 | Interface Swing | PanneauSongo | REQ-FUNC-018 |
| DES-012 | Service web | ServiceParties | REQ-FUNC-019 |
| DES-013 | Clients web | main.ts / main.jsx | REQ-FUNC-020 |
| DES-014 | Mini jeu TikTok | SongoJeu / Plateforme | REQ-FUNC-024 |


# 7. Représentation


Cases 0 à 13 dans le code (0 à 6 pour J1, 7 à 13 pour J2), 1 à 7 à l’écran. Position contient les cases, les deux scores, le joueur au trait et le compteur de coups sans capture.

# 8. Application d’un coup


1. Vider la case d’origine.
2. Si la variante cède les graines (7e case faible), créditer l’adversaire.
3. Sinon semer, puis appliquer RegleCapture.
4. Retourner une nouvelle Position ; le compteur revient à zéro après une prise.

jouerCoup suppose un coup issu de coupsLegaux : les appelants (joueurs, service web) doivent le garantir.

# 9. Recherche alpha-bêta


Évaluation aux feuilles : différence des captures. Victoire 1000, défaite -1000, nulle 0. Profondeur 6 par défaut.

# 10. Concurrence


Swing : la partie tourne hors du fil graphique et reçoit les clics par une BlockingQueue. Web : table synchronisée et verrou par session.

# 11. Contrats principaux

Position : initiale(int joueur) construit le départ ; graines(int), score(int) et grainesDe(int) exposent des valeurs ; cases() et scores() fournissent des copies de lecture.

Regles : coupsLegaux(Position), jouerCoup(Position, int), estFinie(Position), scoresFinaux(Position) et vainqueur(Position). ReglesAbstraites réunit la logique commune ; ReglesSongo et ReglesSimplifiees spécialisent le semis. FabriqueRegles.creer assemble les règles selon les options.

Joueur et vue : Joueur.choisir retourne une case ; Vue affiche, demande et écrit un message ; Partie.derouler coordonne les tours.

Service web : ServiceParties.creer, jouer et jouerOrdinateur retournent un Etat. Une partie inconnue déclenche NoSuchElementException ; un coup refusé déclenche IllegalStateException. La séquence est illustrée par la figure FIG-0009.


# 12. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 13. Conclusions


La validité des coups est contrôlée à la frontière, avant l’appel au moteur.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
