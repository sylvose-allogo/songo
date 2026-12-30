---
title: "Fonctionnalités détaillées par programme"
subtitle: "Songo — SONGO-DOC-TEC-0004"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|---|---|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TEC-0004 |
| Version du document | 1.0.0 |
| Version du projet | 1.0.0 |
| Sources | Code source du projet Songo |
| Date de génération | 2026-12-29 |
| Statut | DRAFT |

**Historique des versions**

| Version | Date | Description |
|---------|------------|---------------------|
| 1.0.0 | 2026-12-29 | Première génération |

# Moteur, console et interface Swing (songo-jeu)

## Journal.java

Source : `songo-jeu/src/main/java/com/songo/ga/Journal.java`

Gestion des fichiers journaux.

- Construit le nom logs/&lt;module&gt;_AAAA-MM-JJ_HH-MM-SS.log
- Retrouve la racine du projet à partir du dossier courant (pom.xml racine et songo-jeu/pom.xml)
- Reprend le journal le plus récent d'un module, sinon en nomme un nouveau
- Fournit la propriété Spring logging.file.name

## Options.java

Source : `songo-jeu/src/main/java/com/songo/ga/Options.java`

Ligne de commande.

- Valeurs par défaut : ordinateur en joueur 2, profondeur 6, limite 200, victoire 40
- Options --aide, --test, --ia, --profondeur, --commence, --limite, --victoire, --interface, --variante, --ordinateur, --septieme-stricte
- Contrôle des bornes et des choix ; option inconnue refusée ; la dernière occurrence l'emporte

## Songo.java

Source : `songo-jeu/src/main/java/com/songo/ga/Songo.java`

Point d'entrée de l'application console et Swing.

- Démarre Spring Boot sans mode « headless » pour permettre Swing
- Configure le journal songo-jeu
- Transmet le code de retour au système (0 succès, 1 option invalide)

## SongoConfiguration.java

Source : `songo-jeu/src/main/java/com/songo/ga/SongoConfiguration.java`

Configuration Spring.

- Fournit la vue console sur la sortie standard
- Fournit le lecteur du clavier avec l'encodage du système

## SongoRunner.java

Source : `songo-jeu/src/main/java/com/songo/ga/SongoRunner.java`

Assemblage d'une partie.

- Affiche l'aide (--aide) ou l'erreur d'option avec l'aide
- Lance l'autotest (--test)
- Choisit les règles, la vue (console ou Swing) et les joueurs (humain, graphique, glouton, alpha-bêta)
- Déroule la partie et attend la fermeture de la fenêtre

## Tests.java

Source : `songo-jeu/src/main/java/com/songo/ga/Tests.java`

Autotest de l'option --test.

- Vérifie la capture en chaîne, la première case protégée, le grand chelem et le grenier
- Vérifie la 7e case, la solidarité, la fin de partie et la nulle
- Joue 5000 parties aléatoires et contrôle la conservation des 70 graines

## Partie.java

Source : `songo-jeu/src/main/java/com/songo/ga/jeu/Partie.java`

Boucle de jeu.

- Affiche la position avant chaque coup
- Demande le coup au joueur au trait et l'applique
- Gère l'abandon
- Annonce le score final et le vainqueur ou la nulle

## Joueur.java

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/Joueur.java`

Contrat d'un joueur.

- Choisit une case légale pour une position
- Signale l'abandon par la valeur ABANDON

## JoueurGlouton.java

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGlouton.java`

Ordinateur débutant.

- Simule chaque coup légal
- Retient le meilleur écart de gain immédiat
- Annonce la case jouée

## JoueurGraphique.java

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGraphique.java`

Joueur à la souris.

- Active les cases permises et attend un clic
- La fermeture de la fenêtre vaut abandon

## JoueurHumain.java

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurHumain.java`

Joueur au clavier.

- Propose les cases permises (1 à 7)
- Redemande après une saisie invalide
- Quitte avec q ou à la fin de l'entrée

## JoueurOrdinateur.java

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurOrdinateur.java`

Ordinateur fort.

- Recherche negamax avec élagage alpha-bêta
- Profondeur réglable de 1 à 10
- Évalue la victoire, la défaite, la nulle et l'écart des captures
- Annonce la case jouée

## Position.java

Source : `songo-jeu/src/main/java/com/songo/ga/modele/Position.java`

État immuable du jeu.

- 14 cases, 2 scores, joueur au trait et coups sans capture
- Position initiale à 5 graines par case
- Copies défensives des tableaux
- Total des graines d'un camp

## FabriqueRegles.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FabriqueRegles.java`

Fabrique des règles.

- Choisit la variante songo ou initiation
- Ajoute au besoin la restriction stricte de la 7e case

## FiltreCoups.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreCoups.java`

Contrat d'une restriction.

- Réduit la liste des coups permis
- Les filtres s'appliquent en chaîne

## FiltreSeptiemeCase.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeCase.java`

Restriction de la 7e case.

- Interdit de jouer la 7e case avec 1 ou 2 graines si un autre coup existe
- Indique qu'une 7e case est faible

## FiltreSeptiemeStricte.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeStricte.java`

Restriction stricte optionnelle.

- Autorise la 7e case avec au moins 8 graines, en cas de capture ou par contrainte

## FiltreSolidarite.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSolidarite.java`

Règle de solidarité.

- Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible

## RegleCapture.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/RegleCapture.java`

Captures.

- Prises de 2 à 4 graines, en chaîne vers l'arrière
- Première case adverse protégée, sauf une graine en fin de grand tour
- Grand chelem : aucune prise si tout le camp adverse serait vidé

## Regles.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/Regles.java`

Contrat du moteur.

- Coups légaux et application d'un coup
- Fin de partie, scores finaux et vainqueur

## ReglesAbstraites.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesAbstraites.java`

Tronc commun des variantes.

- Filtre les coups légaux
- Applique le semis, la capture et le compteur sans capture
- Fin : objectif atteint, limite sans capture, moins de 10 graines ou aucun coup
- Décompte final et vainqueur

## ReglesSimplifiees.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSimplifiees.java`

Variante d'initiation.

- Semis en boucle qui saute la case de départ
- Solidarité appliquée ; ni grenier ni restriction de la 7e case

## ReglesSongo.java

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSongo.java`

Variante Ewondo et Bulu.

- Semis avec grenier au-delà de 13 graines
- Solidarité et restriction de la 7e case
- 7e case faible jouée par contrainte : les graines vont à l'adversaire

## PanneauSongo.java

Source : `songo-jeu/src/main/java/com/songo/ga/vue/PanneauSongo.java`

Plateau Swing.

- 14 boutons avec nombre de graines et info-bulle
- Scores, tour et messages
- File des clics et gestion de la fermeture

## SaisieParClic.java

Source : `songo-jeu/src/main/java/com/songo/ga/vue/SaisieParClic.java`

Contrat de saisie à la souris.

- Attend le clic sur une case permise

## Vue.java

Source : `songo-jeu/src/main/java/com/songo/ga/vue/Vue.java`

Contrat de sortie.

- Affiche la position, demande une saisie et écrit un message

## VueConsole.java

Source : `songo-jeu/src/main/java/com/songo/ga/vue/VueConsole.java`

Vue texte.

- Dessine le plateau avec la numérotation des cases
- Affiche les captures, les demandes et les messages

## VueGraphique.java

Source : `songo-jeu/src/main/java/com/songo/ga/vue/VueGraphique.java`

Fenêtre Swing.

- Crée la fenêtre du jeu
- Pause de 600 ms pour suivre les coups de l'ordinateur
- Attend la fermeture à la fin de la partie

# Serveur web (songo-web)

## SongoWeb.java

Source : `songo-web/src/main/java/com/songo/ga/web/SongoWeb.java`

Serveur web.

- Sert les interfaces /angular/ et /react/
- POST /api/parties, /api/parties/{id}/coups/{case} (0 à 13) et /api/parties/{id}/ordinateur
- Réponses 404 (partie introuvable) et 409 (demande refusée)
- Configure les journaux songo-web et songo-jeu

## ServiceParties.java

Source : `songo-web/src/main/java/com/songo/ga/web/ServiceParties.java`

Parties en mémoire.

- Crée une partie avec les options choisies
- Joue un coup humain ou le coup de l'ordinateur
- Conserve au plus 500 parties (les moins utilisées sont retirées)
- Refuse les coups non autorisés et les parties inconnues

## JournalNavigateur.java

Source : `songo-web/src/main/java/com/songo/ga/web/JournalNavigateur.java`

Journal des navigateurs.

- POST /api/journal/{module} pour angular et react
- Nettoie et tronque chaque message à 500 caractères
- Limite chaque fichier à environ 10 Mo

# Interface Angular (songo-angular)

## main.ts

Source : `songo-angular/src/main.ts`

Interface Angular.

- Plateau de 14 cases et scores
- Options : contre l'ordinateur, variante simple, glouton, 7e case stricte
- Nouvelle partie, coups du joueur et réponse différée de l'ordinateur
- Message si le serveur ne répond pas
- Envoie ses actions au journal songo-angular

## styles.css

Source : `songo-angular/src/styles.css`

Styles de l'interface Angular.

- Mise en page, plateau et cases

# Interface React (songo-react)

## main.jsx

Source : `songo-react/src/main.jsx`

Interface React.

- Plateau de 14 cases et scores
- Options : contre l'ordinateur, variante simple, glouton, 7e case stricte
- Nouvelle partie, coups du joueur et réponse différée de l'ordinateur
- Message si le serveur ne répond pas
- Envoie ses actions au journal songo-react

## styles.css

Source : `songo-react/src/styles.css`

Styles de l'interface React.

- Mise en page, plateau et cases

## vite.config.js

Source : `songo-react/vite.config.js`

Configuration Vite.

- Construit l'interface React sous /react/ et relaie l'API en développement

# Réseaux sociaux (songo-social)

## moteur.js

Source : `songo-social/src/moteur.js`

Moteur JavaScript, porté du moteur Java.

- Position initiale, coups légaux, semis, captures et fin de partie
- Variante initiation et 7e case stricte
- Scores finaux et vainqueur
- Ordinateur negamax avec élagage alpha-bêta

## jeu.js

Source : `songo-social/src/jeu.js`

Jeu sur canvas (web, Facebook, YouTube).

- Menu : facile, moyen, difficile ou à deux ; choix des règles et du son
- Plateau adapté au portrait et au paysage
- Sons, sauvegarde et reprise de la partie
- Publicité interstitielle selon la plateforme, au plus une par minute
- Pause et reprise selon la plateforme

## preparer.js

Source : `songo-social/src/preparer.js`

Assemblage du projet Cocos Creator.

- Copie les scripts, génère moteur.js et les sons
- Crée la configuration absente sans écraser celle de Cocos
- Options --sortie=DOSSIER et --aide

## Plateforme.ts

Source : `songo-social/src/Plateforme.ts`

Accès à TikTok.

- Lit et écrit la sauvegarde
- Publicité récompensée et interstitielle (au plus une par minute)
- Fonctionne hors TikTok avec sys.localStorage, sans publicité

## SongoJeu.ts

Source : `songo-social/src/SongoJeu.ts`

Composant Cocos du mini jeu TikTok.

- Menu : facile, moyen, difficile ou à deux
- Règle stricte de la 7e case toujours active
- Son, sauvegarde automatique et reprise
- Conseil contre une publicité récompensée ; publicité interstitielle
- Pause en arrière-plan

## moteur.d.ts

Source : `songo-social/src/moteur.d.ts`

Types du moteur partagé.

- Déclare Position, Choix_Regles et les fonctions de moteur.js

# Construction des distributions

## construire.sh

Source : `songo-social/construire.sh`

Construction des distributions.

- Vérifie les sources et les outils
- Construit web, Facebook, YouTube et TikTok
- Vérifie l'intégrité et le contenu de chaque archive
- Journalise et poursuit après l'échec d'une cible ; option -h, --aide

# Outil de documentation

## generer.py

Source : `docs/documentation/11_Scripts/generer.py`

Génération de la documentation.

- Produit DOCX, HTML et PDF à partir du Markdown
- Contrôle les liens
- Écrit le rapport de validation et le manifeste ; option --controle-seul

# Tests de songo-jeu

## ApplicationTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/ApplicationTests.java`

Test du contexte Spring.

- Le contexte démarre et affiche l'aide

## JournalTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/JournalTests.java`

Tests des journaux.

- Racine du projet
- Format du nom du fichier

## OptionsTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/OptionsTests.java`

Tests de la ligne de commande.

- Valeurs par défaut, toutes les options et options refusées

## ModeleTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/modele/ModeleTests.java`

Tests du modèle.

- Position initiale et immuabilité

## ReglesTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/regles/ReglesTests.java`

Tests des règles.

- Captures, filtres et moteur de jeu

## IntegrationTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/tests/IntegrationTests.java`

Tests d'intégration.

- Moteur, joueurs, partie et vue console assemblés

## Outils.java

Source : `songo-jeu/src/test/java/com/songo/ga/tests/Outils.java`

Outils de test.

- Construit des positions de test

## RegressionTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/tests/RegressionTests.java`

Tests de régression.

- Empreintes de référence des parties et des choix de l'ordinateur

## SystemeIT.java

Source : `songo-jeu/src/test/java/com/songo/ga/tests/SystemeIT.java`

Tests système et d'usabilité.

- Exécute le jar songo-exec.jar avec ses options
- Vérifie les messages présentés à l'utilisateur

## Verification.java

Source : `songo-jeu/src/test/java/com/songo/ga/tests/Verification.java`

Assertions dynamiques.

- Rassemble des vérifications sous forme de tests dynamiques JUnit

## ExtensionsTests.java

Source : `songo-jeu/src/test/java/com/songo/ga/vue/ExtensionsTests.java`

Tests des extensions.

- Variante simple, 7e case stricte, ordinateur glouton et clics Swing

# Tests de songo-web

## ServicePartiesTests.java

Source : `songo-web/src/test/java/com/songo/ga/web/ServicePartiesTests.java`

Tests du service web.

- Alternance humain et ordinateur
- Refus des coups invalides et des parties inconnues

# Essais de songo-social

## moteurTest.js

Source : `songo-social/tests/moteurTest.js`

Essai du moteur.

- Joue 2000 parties et contrôle la conservation des 70 graines

## genererParties.js

Source : `songo-social/tests/genererParties.js`

Génération de parties.

- Produit 8000 parties avec leurs coups légaux pour la comparaison avec Java

## Parite.java

Source : `songo-social/tests/Parite.java`

Parité Java et JavaScript.

- Rejoue les parties et compare coups légaux, cases et scores

## tiktokTest.mjs

Source : `songo-social/tests/tiktokTest.mjs`

Essais du jeu TikTok simulé.

- Assemblage, publicités, son, sauvegarde, pause, reprise et parties complètes

## cc-simule.mjs

Source : `songo-social/tests/cc-simule.mjs`

Simulation du module Cocos « cc ».

- Nœuds, composants, sons, évènements et stockage simulés

## crochets.mjs

Source : `songo-social/tests/crochets.mjs`

Résolution des modules pour les essais.

- Redirige « cc » vers la simulation et résout les imports sans extension
