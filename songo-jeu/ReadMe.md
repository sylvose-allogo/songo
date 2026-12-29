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

| Paquet (`src/main/java/songo`) | Contenu |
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

Lors d'un build Maven lancé depuis la racine, la sortie de ce module (compilation, tests, jar) est écrite dans `../logs/songo-jeu-YYYY-MM-DD-HH-MI-SS.log`.

Chaque lancement de l'application crée aussi un journal `songo-jeu-…` : démarrage, options, option invalide et fin du programme. La console du jeu n'affiche que les avertissements et les erreurs.

Documentation générale, règles du jeu et journaux : [readMe.md](../readMe.md).
