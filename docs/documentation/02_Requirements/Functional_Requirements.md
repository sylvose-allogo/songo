---
title: "Exigences fonctionnelles"
subtitle: "Songo — SONGO-DOC-REQ-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-REQ-0001 |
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

- Figure FIG-0008 : Cas d’utilisation

**Liste des tableaux**

- Tableau TAB-0005 : Scénarios

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie REQ.

# 2. Objectifs


Spécifier ce que fait le logiciel.

# 3. Périmètre


Exigences reconstituées à partir du code, des tests et du ReadMe.md ; elles restent à approuver.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Exigences


### REQ-FUNC-001 : Plateau initial

14 cases de 5 graines, 7 par joueur.

- Priorité (proposée) : Haute
- Source : code Position et ReadMe.md
- Critère d’acceptation : La position initiale totalise 70 graines.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-002 : Semis

Semer une graine par case à partir de la case choisie.

- Priorité (proposée) : Haute
- Source : code ReglesSongo et ReadMe.md
- Critère d’acceptation : Les cases reçoivent les graines dans l’ordre prévu.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-003 : Grenier

À 14 graines ou plus : un tour sans la case de départ, puis le camp adverse seul.

- Priorité (proposée) : Haute
- Source : code ReglesSongo et ReadMe.md
- Critère d’acceptation : Le reste est semé chez l’adversaire.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-004 : Captures

Prendre 2 à 4 graines chez l’adversaire, avec chaîne et première case protégée.

- Priorité (proposée) : Haute
- Source : code RegleCapture et ReadMe.md
- Critère d’acceptation : Les scores augmentent selon la règle.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-005 : Grand chelem

Aucune prise si elle vide tout le camp adverse.

- Priorité (proposée) : Haute
- Source : code RegleCapture et ReadMe.md
- Critère d’acceptation : Aucune graine capturée.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-006 : 7e case

1 ou 2 graines interdites sauf contrainte ; alors cédées à l’adversaire.

- Priorité (proposée) : Haute
- Source : code FiltreSeptiemeCase et ReadMe.md
- Critère d’acceptation : Coup absent des coups permis s’il existe une autre possibilité.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-007 : Solidarité

Nourrir un camp adverse vide (7 graines ou le maximum).

- Priorité (proposée) : Haute
- Source : code FiltreSolidarite et ReadMe.md
- Critère d’acceptation : Seuls les coups suffisants sont proposés.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-008 : Fin de partie

Objectif atteint, moins de 10 graines, limite sans capture ou blocage.

- Priorité (proposée) : Haute
- Source : code ReglesAbstraites et ReadMe.md
- Critère d’acceptation : estFinie retourne vrai.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-009 : Résultat

Calculer les scores finaux et le vainqueur ou la nulle.

- Priorité (proposée) : Haute
- Source : code ReglesAbstraites et ReadMe.md
- Critère d’acceptation : Scores et vainqueur conformes.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-010 : Joueur humain

Proposer les coups permis, refuser une saisie invalide, q pour quitter.

- Priorité (proposée) : Haute
- Source : code JoueurHumain et ReadMe.md
- Critère d’acceptation : Message « Coup non autorisé. » puis nouvelle demande.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-011 : Ordinateur alpha-bêta

Negamax avec élagage, profondeur 1 à 10.

- Priorité (proposée) : Haute
- Source : code JoueurOrdinateur et ReadMe.md
- Critère d’acceptation : Saisit une victoire et évite une défaite immédiate.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-012 : Ordinateur glouton

Choisir le meilleur gain immédiat.

- Priorité (proposée) : Moyenne
- Source : code JoueurGlouton et ReadMe.md
- Critère d’acceptation : La capture disponible est prise.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-013 : Variante simple

Semis en boucle, sans grenier ni interdit de la 7e case.

- Priorité (proposée) : Moyenne
- Source : code ReglesSimplifiees et ReadMe.md
- Critère d’acceptation : Comportement de la variante vérifié.
- Cas d’utilisation : UC-001
- Statut : À valider

### REQ-FUNC-014 : 7e case stricte

Option : 8 graines, capture ou contrainte.

- Priorité (proposée) : Basse
- Source : code FiltreSeptiemeStricte et ReadMe.md
- Critère d’acceptation : Le filtre ne s’applique que si l’option est donnée.
- Cas d’utilisation : UC-001
- Statut : À valider

### REQ-FUNC-015 : Ligne de commande

Lire les options, contrôler les bornes, refuser l’inconnu.

- Priorité (proposée) : Haute
- Source : code Options et ReadMe.md
- Critère d’acceptation : Code de retour 1 et aide sur option invalide.
- Cas d’utilisation : UC-001
- Statut : À valider

### REQ-FUNC-016 : Aide

Afficher toutes les options avec --aide.

- Priorité (proposée) : Moyenne
- Source : code SongoRunner et ReadMe.md
- Critère d’acceptation : Toutes les options sont citées.
- Cas d’utilisation : UC-004
- Statut : À valider

### REQ-FUNC-017 : Autotest

--test vérifie les règles et 5000 parties aléatoires.

- Priorité (proposée) : Moyenne
- Source : code Tests et ReadMe.md
- Critère d’acceptation : Toutes les lignes affichent OK.
- Cas d’utilisation : UC-005
- Statut : À valider

### REQ-FUNC-018 : Interface Swing

Plateau cliquable ; seules les cases permises sont actives.

- Priorité (proposée) : Moyenne
- Source : code PanneauSongo et ReadMe.md
- Critère d’acceptation : Un clic renvoie la case ; la fermeture vaut abandon.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-019 : API web

Créer une partie et jouer les coups ; 409 refusé, 404 inconnue.

- Priorité (proposée) : Haute
- Source : code ServiceParties et ReadMe.md
- Critère d’acceptation : Le service alterne les joueurs et refuse les coups invalides.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-020 : Interfaces Angular et React

Jouer dans un navigateur.

- Priorité (proposée) : Moyenne
- Source : code main.ts / main.jsx et ReadMe.md
- Critère d’acceptation : Une partie se déroule contre le serveur.
- Cas d’utilisation : UC-002
- Statut : À valider

### REQ-FUNC-021 : Abandon

Quitter à tout moment.

- Priorité (proposée) : Moyenne
- Source : code Partie et ReadMe.md
- Critère d’acceptation : Message « Partie abandonnée. ».
- Cas d’utilisation : UC-003
- Statut : À valider

### REQ-FUNC-022 : Jeu pour les réseaux sociaux

Le module songo-social permet de jouer sans serveur, à deux ou contre l’ordinateur, et produit les distributions web, Facebook, YouTube et TikTok (projet Cocos). Vérification : partielle (conservation des graines seulement).

### REQ-FUNC-023 : Son, sauvegarde, publicité et 7e case stricte

songo-social propose des sons pouvant être coupés, reprend la partie sauvegardée, demande une publicité entre deux parties sur Facebook et YouTube et offre la règle stricte de la 7e case. Vérification : partielle (sons et publicités non testés).

### REQ-FUNC-024 : Mini jeu TikTok natif

Le projet Cocos Creator, assemblé depuis songo-social/src, réutilise le moteur JavaScript avec la 7e case stricte toujours active, le son, la sauvegarde et les publicités récompensée et interstitielle. Vérification : partielle (moteur et SDK simulés ; non essayé dans TikTok).

# 7. Cas d’utilisation et scénarios


**Tableau TAB-0005 : Scénarios**

| ID | Scénario nominal | Variante |
|------------|---------------------------------------------|----------------------------------------|
| UC-001 | Le joueur lance le programme avec ses options. | Option invalide : message, aide, code 1. |
| UC-002 | Le joueur choisit une case permise ; les règles s’appliquent. | Saisie refusée : nouvelle demande. |
| UC-003 | Le joueur saisit q ou ferme la fenêtre. | Fin de saisie : abandon. |
| UC-004 | --aide affiche les options. | — |
| UC-005 | --test exécute l’autotest. | Échec : AssertionError. |


La figure FIG-0008 illustre ce point.

![Le joueur configure, joue, abandonne, consulte l’aide et vérifie les règles.](../09_Diagrams/FIG-0008_cas_utilisation.png)

*Figure FIG-0008 : Cas d’utilisation. Source : FIG-0008_cas_utilisation.dot, établie d’après le code 1.0.0.*

# 8. Énoncés de synthèse

Ces sept énoncés regroupent les exigences détaillées ci-dessus. Les exigences déduites du code restent à valider ; la priorité proposée est haute pour le déroulement d’une partie.

| Énoncé | Critère d’acceptation | Source | Exigences détaillées |
|--------------------------------|-------------------------------------------|---------------------------------|----------------------|
| Initialiser une partie | 70 graines, scores nuls, joueur de départ choisi | Position.initiale | REQ-FUNC-001 |
| Présenter les coups autorisés | Aucune case vide ou exclue par les filtres | ReglesAbstraites.coupsLegaux | REQ-FUNC-006, 007, 010 |
| Appliquer un coup | Nouvelles cases, scores et joueur suivant | ReglesAbstraites.jouerCoup, RegleCapture | REQ-FUNC-002 à 005 |
| Terminer une partie | Vainqueur 0 ou 1, -1 si nulle | ReglesAbstraites | REQ-FUNC-008, 009 |
| Jouer contre l’ordinateur | Coup autorisé, glouton ou alpha-bêta | JoueurGlouton, JoueurOrdinateur | REQ-FUNC-011, 012 |
| Jouer dans un navigateur | La réponse fournit l’identifiant et l’état | ServiceParties, SongoWeb | REQ-FUNC-019, 020 |
| Choisir une variante | La fabrique construit les règles choisies | FabriqueRegles, Options | REQ-FUNC-013, 014 |


# 9. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 10. Conclusions


Les priorités sont des propositions à confirmer par le responsable.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
