# songo-jeu : moteur du jeu, console et Swing

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Module | `songo-jeu` |
| Chemin | `D:\Data\workspace\Songo\songo-jeu` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |

## But

Fournir le jeu de Songo complet (14 cases, 70 graines) et jouable sans serveur.

## Rôle dans le projet

C'est le cœur du projet : il contient les règles, les joueurs et le déroulement d'une partie. `songo-web` l'utilise comme bibliothèque, ce qui garantit les mêmes règles sur le web, en console et avec Swing. Il ne dépend d'aucun autre module.

## Fonctionnalités

- Partie à deux ou contre l'ordinateur, dans la console ou une fenêtre Swing
- Coups permis calculés automatiquement, captures, 7e case, solidarité, fin de partie
- Variantes `songo` (Ewondo et Bulu) et `simple` (initiation)
- Ordinateur `alphabeta` (negamax, profondeur 1 à 10) ou `glouton` (meilleur gain immédiat)
- Autotest des règles avec `--test`

## Organisation

| Paquet (`src/main/java/com/songo/ga`) | Contenu |
|---|---|
| racine | `Songo`, `SongoRunner`, `SongoConfiguration`, `Options`, `Journal`, `Tests` |
| `modele` | `Position`, état immuable du plateau |
| `regles` | Contrat `Regles`, variantes, captures et filtres de coups, `FabriqueRegles` |
| `joueur` | Contrat `Joueur` : humain (clavier ou clic), ordinateur, glouton |
| `jeu` | `Partie`, la boucle de jeu |
| `vue` | Contrat `Vue`, console et Swing |

Les paquets `modele`, `regles`, `joueur`, `jeu` et `vue` ne dépendent pas de Spring.

Dans le code, les cases sont numérotées de 0 à 13 (0 à 6 pour le joueur 1, 7 à 13 pour le joueur 2) ; à l'écran, de 1 à 7.

## Construction et lancement

Depuis la racine :

```
mvn clean install -pl songo-jeu
java -jar songo-jeu/target/songo-exec.jar
java -jar songo-jeu/target/songo-exec.jar --interface=graphique
java -jar songo-jeu/target/songo-exec.jar --aide
```

| Fichier produit (`target`) | Usage |
|---|---|
| `songo.jar` | Bibliothèque utilisée par `songo-web` |
| `songo-exec.jar` | Application autonome |

## Tests

Unitaires (`ModeleTests`, `ReglesTests`, `OptionsTests`, `JournalTests`), extensions, intégration, régression, puis système et usabilité (`SystemeIT`) sur `songo-exec.jar`. Mutation : `mvn -Pmutation test -pl songo-jeu`.

## Journaux

Pendant les tests du build, les messages de ce module sont écrits dans `../logs/songo-jeu_YYYY-MM-DD_HH-MI-SS.log`.

Chaque lancement de l'application crée aussi un journal `songo-jeu-…` : démarrage, options, coups joués, abandon, résultat, option invalide et fin du programme. La console du jeu n'affiche que les avertissements et les erreurs.

Documentation générale, règles du jeu et journaux : [ReadMe.md](../ReadMe.md).

## Fonctionnalités détaillées par programme

### Journal.java

Gestion des fichiers journaux. Source : `src/main/java/com/songo/ga/Journal.java`

- Construit le nom logs/&lt;module&gt;_AAAA-MM-JJ_HH-MM-SS.log
- Retrouve la racine du projet à partir du dossier courant (pom.xml racine et songo-jeu/pom.xml)
- Reprend le journal le plus récent d'un module, sinon en nomme un nouveau
- Fournit la propriété Spring logging.file.name

### Options.java

Ligne de commande. Source : `src/main/java/com/songo/ga/Options.java`

- Valeurs par défaut : ordinateur en joueur 2, profondeur 6, limite 200, victoire 40
- Options --aide, --test, --ia, --profondeur, --commence, --limite, --victoire, --interface, --variante, --ordinateur, --septieme-stricte
- Contrôle des bornes et des choix ; option inconnue refusée ; la dernière occurrence l'emporte

### Songo.java

Point d'entrée de l'application console et Swing. Source : `src/main/java/com/songo/ga/Songo.java`

- Démarre Spring Boot sans mode « headless » pour permettre Swing
- Configure le journal songo-jeu
- Transmet le code de retour au système (0 succès, 1 option invalide)

### SongoConfiguration.java

Configuration Spring. Source : `src/main/java/com/songo/ga/SongoConfiguration.java`

- Fournit la vue console sur la sortie standard
- Fournit le lecteur du clavier avec l'encodage du système

### SongoRunner.java

Assemblage d'une partie. Source : `src/main/java/com/songo/ga/SongoRunner.java`

- Affiche l'aide (--aide) ou l'erreur d'option avec l'aide
- Lance l'autotest (--test)
- Choisit les règles, la vue (console ou Swing) et les joueurs (humain, graphique, glouton, alpha-bêta)
- Déroule la partie et attend la fermeture de la fenêtre

### Tests.java

Autotest de l'option --test. Source : `src/main/java/com/songo/ga/Tests.java`

- Vérifie la capture en chaîne, la première case protégée, le grand chelem et le grenier
- Vérifie la 7e case, la solidarité, la fin de partie et la nulle
- Joue 5000 parties aléatoires et contrôle la conservation des 70 graines

### Partie.java

Boucle de jeu. Source : `src/main/java/com/songo/ga/jeu/Partie.java`

- Affiche la position avant chaque coup
- Demande le coup au joueur au trait et l'applique
- Gère l'abandon
- Annonce le score final et le vainqueur ou la nulle

### Joueur.java

Contrat d'un joueur. Source : `src/main/java/com/songo/ga/joueur/Joueur.java`

- Choisit une case légale pour une position
- Signale l'abandon par la valeur ABANDON

### JoueurGlouton.java

Ordinateur débutant. Source : `src/main/java/com/songo/ga/joueur/JoueurGlouton.java`

- Simule chaque coup légal
- Retient le meilleur écart de gain immédiat
- Annonce la case jouée

### JoueurGraphique.java

Joueur à la souris. Source : `src/main/java/com/songo/ga/joueur/JoueurGraphique.java`

- Active les cases permises et attend un clic
- La fermeture de la fenêtre vaut abandon

### JoueurHumain.java

Joueur au clavier. Source : `src/main/java/com/songo/ga/joueur/JoueurHumain.java`

- Propose les cases permises (1 à 7)
- Redemande après une saisie invalide
- Quitte avec q ou à la fin de l'entrée

### JoueurOrdinateur.java

Ordinateur fort. Source : `src/main/java/com/songo/ga/joueur/JoueurOrdinateur.java`

- Recherche negamax avec élagage alpha-bêta
- Profondeur réglable de 1 à 10
- Évalue la victoire, la défaite, la nulle et l'écart des captures
- Annonce la case jouée

### Position.java

État immuable du jeu. Source : `src/main/java/com/songo/ga/modele/Position.java`

- 14 cases, 2 scores, joueur au trait et coups sans capture
- Position initiale à 5 graines par case
- Copies défensives des tableaux
- Total des graines d'un camp

### FabriqueRegles.java

Fabrique des règles. Source : `src/main/java/com/songo/ga/regles/FabriqueRegles.java`

- Choisit la variante songo ou initiation
- Ajoute au besoin la restriction stricte de la 7e case

### FiltreCoups.java

Contrat d'une restriction. Source : `src/main/java/com/songo/ga/regles/FiltreCoups.java`

- Réduit la liste des coups permis
- Les filtres s'appliquent en chaîne

### FiltreSeptiemeCase.java

Restriction de la 7e case. Source : `src/main/java/com/songo/ga/regles/FiltreSeptiemeCase.java`

- Interdit de jouer la 7e case avec 1 ou 2 graines si un autre coup existe
- Indique qu'une 7e case est faible

### FiltreSeptiemeStricte.java

Restriction stricte optionnelle. Source : `src/main/java/com/songo/ga/regles/FiltreSeptiemeStricte.java`

- Autorise la 7e case avec au moins 8 graines, en cas de capture ou par contrainte

### FiltreSolidarite.java

Règle de solidarité. Source : `src/main/java/com/songo/ga/regles/FiltreSolidarite.java`

- Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible

### RegleCapture.java

Captures. Source : `src/main/java/com/songo/ga/regles/RegleCapture.java`

- Prises de 2 à 4 graines, en chaîne vers l'arrière
- Première case adverse protégée, sauf une graine en fin de grand tour
- Grand chelem : aucune prise si tout le camp adverse serait vidé

### Regles.java

Contrat du moteur. Source : `src/main/java/com/songo/ga/regles/Regles.java`

- Coups légaux et application d'un coup
- Fin de partie, scores finaux et vainqueur

### ReglesAbstraites.java

Tronc commun des variantes. Source : `src/main/java/com/songo/ga/regles/ReglesAbstraites.java`

- Filtre les coups légaux
- Applique le semis, la capture et le compteur sans capture
- Fin : objectif atteint, limite sans capture, moins de 10 graines ou aucun coup
- Décompte final et vainqueur

### ReglesSimplifiees.java

Variante d'initiation. Source : `src/main/java/com/songo/ga/regles/ReglesSimplifiees.java`

- Semis en boucle qui saute la case de départ
- Solidarité appliquée ; ni grenier ni restriction de la 7e case

### ReglesSongo.java

Variante Ewondo et Bulu. Source : `src/main/java/com/songo/ga/regles/ReglesSongo.java`

- Semis avec grenier au-delà de 13 graines
- Solidarité et restriction de la 7e case
- 7e case faible jouée par contrainte : les graines vont à l'adversaire

### PanneauSongo.java

Plateau Swing. Source : `src/main/java/com/songo/ga/vue/PanneauSongo.java`

- 14 boutons avec nombre de graines et info-bulle
- Scores, tour et messages
- File des clics et gestion de la fermeture

### SaisieParClic.java

Contrat de saisie à la souris. Source : `src/main/java/com/songo/ga/vue/SaisieParClic.java`

- Attend le clic sur une case permise

### Vue.java

Contrat de sortie. Source : `src/main/java/com/songo/ga/vue/Vue.java`

- Affiche la position, demande une saisie et écrit un message

### VueConsole.java

Vue texte. Source : `src/main/java/com/songo/ga/vue/VueConsole.java`

- Dessine le plateau avec la numérotation des cases
- Affiche les captures, les demandes et les messages

### VueGraphique.java

Fenêtre Swing. Source : `src/main/java/com/songo/ga/vue/VueGraphique.java`

- Crée la fenêtre du jeu
- Pause de 600 ms pour suivre les coups de l'ordinateur
- Attend la fermeture à la fin de la partie

### ApplicationTests.java

Test du contexte Spring. Source : `src/test/java/com/songo/ga/ApplicationTests.java`

- Le contexte démarre et affiche l'aide

### JournalTests.java

Tests des journaux. Source : `src/test/java/com/songo/ga/JournalTests.java`

- Racine du projet
- Format du nom du fichier

### OptionsTests.java

Tests de la ligne de commande. Source : `src/test/java/com/songo/ga/OptionsTests.java`

- Valeurs par défaut, toutes les options et options refusées

### ModeleTests.java

Tests du modèle. Source : `src/test/java/com/songo/ga/modele/ModeleTests.java`

- Position initiale et immuabilité

### ReglesTests.java

Tests des règles. Source : `src/test/java/com/songo/ga/regles/ReglesTests.java`

- Captures, filtres et moteur de jeu

### IntegrationTests.java

Tests d'intégration. Source : `src/test/java/com/songo/ga/tests/IntegrationTests.java`

- Moteur, joueurs, partie et vue console assemblés

### Outils.java

Outils de test. Source : `src/test/java/com/songo/ga/tests/Outils.java`

- Construit des positions de test

### RegressionTests.java

Tests de régression. Source : `src/test/java/com/songo/ga/tests/RegressionTests.java`

- Empreintes de référence des parties et des choix de l'ordinateur

### SystemeIT.java

Tests système et d'usabilité. Source : `src/test/java/com/songo/ga/tests/SystemeIT.java`

- Exécute le jar songo-exec.jar avec ses options
- Vérifie les messages présentés à l'utilisateur

### Verification.java

Assertions dynamiques. Source : `src/test/java/com/songo/ga/tests/Verification.java`

- Rassemble des vérifications sous forme de tests dynamiques JUnit

### ExtensionsTests.java

Tests des extensions. Source : `src/test/java/com/songo/ga/vue/ExtensionsTests.java`

- Variante simple, 7e case stricte, ordinateur glouton et clics Swing
