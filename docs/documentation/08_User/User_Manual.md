---
title: "Manuel utilisateur"
subtitle: "Songo — SONGO-DOC-USR-0002"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-USR-0002 |
| Catégorie | USR |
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

- Tableau TAB-0022 : Options de la ligne de commande
- Tableau TAB-0023 : Messages

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie USR.

# 2. Objectifs


Apprendre à jouer avec le programme.

# 3. Périmètre


Console, Swing et web. Les règles sont dans SONGO-DOC-REQ-0003.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Démarrage rapide


Par défaut, vous êtes le joueur 1 (rangée du bas) contre l’ordinateur. Saisissez le numéro d’une case proposée (1 à 7), ou q pour quitter.

```
        1    2    3    4    5    6    7
  J2 |  5 |  5 |  5 |  5 |  5 |  5 |  5 |
  J1 |  5 |  5 |  5 |  5 |  5 |  5 |  5 |
        7    6    5    4    3    2    1
```

# 7. Options


**Tableau TAB-0022 : Options de la ligne de commande**

| Option | Effet | Défaut |
|---------------------------------|-----------------------------|------------|
| --aide | Aide |  |
| --ia=0, 1 ou 2 | Joueur ordinateur (0 = aucun) | 2 |
| --profondeur=N | 1 à 10 (alphabeta) | 6 |
| --commence=1 ou 2 | Qui commence | 1 |
| --limite=N | Coups sans capture, 1 à 10000 | 200 |
| --victoire=N | 36 à 70 | 40 |
| --test | Vérifie les règles |  |
| --interface=console ou graphique | Affichage | console |
| --variante=songo ou simple | Règles | songo |
| --ordinateur=alphabeta ou glouton | Type d’ordinateur | alphabeta |
| --septieme-stricte | 7e case stricte | désactivé |


# 8. Exemples


```
java -jar songo-jeu/target/songo-exec.jar --ia=0
java -jar songo-jeu/target/songo-exec.jar --profondeur=3 --victoire=36
java -jar songo-jeu/target/songo-exec.jar --variante=simple --ordinateur=glouton
```

# 9. Interfaces graphiques


Swing : seules les cases permises sont cliquables. Web : cochez les options puis « Nouvelle partie » ; l’objectif (40), la limite (200) et la profondeur (6) sont fixes.

Mini jeu TikTok : choisir Facile, Moyen, Difficile ou À deux ; la 7e case est toujours stricte. « Conseil (pub) » montre un coup en bleu après une publicité regardée en entier ; le bouton n’apparaît que si la publicité est configurée.

Jeu pour les réseaux sociaux : choisir les règles (songo ou initiation), puis Facile, Moyen, Difficile ou À deux. Toucher une case entourée de jaune pour semer. Le bouton Menu quitte la partie. Le menu permet aussi de rendre la 7e case stricte, de couper le son et de reprendre la partie sauvegardée. Une publicité peut s’afficher après une partie sur Facebook ou YouTube.

# 10. Messages et FAQ


**Tableau TAB-0023 : Messages**

| Message | Sens |
|---------------------------|---------------------------------------|
| Coup non autorisé. | Choisir une case proposée |
| Option invalide : … | Vérifier la syntaxe avec --aide |
| Partie abandonnée. | Sortie demandée |
| Le serveur n’a pas répondu. | Vérifier songo-web, relancer une partie |


**Pourquoi la 7e case n’est-elle pas proposée ?** Elle contient 1 ou 2 graines et un autre coup existe.

# 11. Sessions web et résultat

Dans le navigateur, choisir les options avant « Nouvelle partie ». Seules les cases disponibles sont activées ; au tour de l’ordinateur, attendre la mise à jour du plateau. Dans la fenêtre Swing, fermer la fenêtre vaut abandon.

Pourquoi ma partie a-t-elle disparu ? Les sessions web restent en mémoire : elles disparaissent à l’arrêt du serveur ou peuvent être évincées.

Le résultat final annonce le vainqueur ou la partie nulle selon les scores et le seuil retenu.


# 12. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 13. Conclusions


Bonnes parties.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
