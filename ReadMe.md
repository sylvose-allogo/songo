# Songo (Songo'o)

Jeu de semailles Fang à deux joueurs (Gabon, Guinée équatoriale, Cameroun, etc.), en Java, pour la console, Swing et le web (Angular, React), avec une version JavaScript pour les réseaux sociaux. Référence des règles : [Club Awalé](https://www.clubawale.com/post/comment-jouer-le-songo).

Le Songo (ou Songo'o) est un jeu de stratégie traditionnel de la famille des mancalas (jeux de semailles), très populaire en Afrique centrale, notamment au Cameroun et au Gabon. C'est aussi un sujet classique d'étude et de développement en informatique (voir la section 12).

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Chemin | `D:\Data\workspace\Songo` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |

Détail par module : [songo-jeu](songo-jeu/ReadMe.md), [songo-angular](songo-angular/ReadMe.md), [songo-react](songo-react/ReadMe.md), [songo-web](songo-web/ReadMe.md), [songo-social](songo-social/ReadMe.md).

## 1. Fonctionnalités

- Partie à deux, ou contre l'ordinateur (recherche alpha-bêta, profondeur réglable)
- Application automatique des règles, seuls les coups permis sont proposés
- Captures simples et en chaîne, grenier, solidarité, grand chelem, interdit de la 7e case
- Objectif de victoire, joueur qui commence et limite de coups paramétrables
- Interfaces console, Swing, Angular et React
- Jeu pour les réseaux sociaux (`songo-social`) : son, sauvegarde, publicité, 7e case stricte ; paquets Facebook et YouTube
- Mini jeu TikTok natif (Cocos Creator) : [songo-social](songo-social/ReadMe.md#mini-jeu-tiktok)
- Deux variantes, deux ordinateurs et une restriction optionnelle
- Abandon à tout moment (`q`, ou fermeture de la fenêtre)
- Vérification intégrée des règles (`--test`)

Le détail des fonctionnalités de chaque programme est dans [Fonctionnalités détaillées par programme](docs/documentation/05_Technical/Program_Features.md).

Les classes Java sont dans le paquet `com.songo.ga` (serveur web : `com.songo.ga.web`), identique au `groupId` Maven. Les fichiers TypeScript et JavaScript n'ont pas de paquet : leurs imports relatifs sont inchangés.

## 2. Installation et lancement

Technologies : JDK 25 ou plus (`java.version` du `pom.xml`), en version finale et non en préversion (`-ea`), Maven 3.9 (build avec 3.9.9), Spring Boot 4.2.1. Le premier lancement télécharge les dépendances depuis Maven Central.

```
mvn clean install
java -jar songo-jeu/target/songo-exec.jar
```

Lancer Maven depuis la racine du projet (voir [Journaux](#journaux)).

Si les accents s'affichent mal sous Windows :

```
CHCP 65001
java -Dstdout.encoding=UTF-8 -jar songo-jeu/target/songo-exec.jar
```

### Options

| Option | Effet | Défaut |
|---|---|---|
| `--aide` | Affiche l'aide | |
| `--ia=0\|1\|2` | Joueur tenu par l'ordinateur (0 = aucun) | 2 |
| `--profondeur=N` | Force de l'ordinateur, 1 à 10 | 6 |
| `--commence=1\|2` | Joueur qui commence | 1 |
| `--limite=N` | Fin après N coups sans capture, 1 à 10000 | 200 |
| `--victoire=N` | Graines pour gagner, 36 à 70 | 40 |
| `--test` | Vérifie les règles puis quitte | |
| `--interface=console\|graphique` | Type d'affichage | console |
| `--variante=songo\|simple` | Règles | songo |
| `--ordinateur=alphabeta\|glouton` | Type d'ordinateur (`--profondeur` ne concerne qu'alphabeta) | alphabeta |
| `--septieme-stricte` | 7e case : au moins 8 graines, capture ou contrainte | désactivé |

### Journaux

Tous les journaux sont créés dans le dossier `logs/` à la racine du projet (`D:\Data\workspace\Songo\logs`). Leur nom est `<module>_YYYY-MM-DD_HH-MI-SS.log` (année, mois, jour, heure sur 24 h, minute, seconde), par exemple `songo-jeu_2026-12-30_00-50-26.log`.

#### Journaux du build

Pendant les tests, les messages écrits par l'application vont dans `logs/songo-jeu_…` et `logs/songo-web_…`, avec la même date pour tout le build. L'heure est celle de Montréal (`songo.fuseau.timeZone` dans `pom.xml`). La sortie de Maven (compilation, résultats des tests, bilan) reste à la console. Pour la garder dans un fichier, hors de `logs/` :

```
mvn clean install -l construction.log
```

Avec `-l`, rien ne s'affiche à la console.

#### Journaux d'exécution

Chaque lancement de l'application ajoute un fichier :

| Fichier | Contenu | Niveau |
|---|---|---|
| `songo-jeu-…` | Démarrage, options, coups joués, abandon, résultat, fin du programme, option invalide | INFO pour le paquet `com.songo.ga`, WARN pour le reste |
| `songo-web-…` | Messages du serveur, parties créées, coups joués (INFO) et refusés (WARN) | INFO |

La console du jeu n'affiche que les messages WARN et ERROR, pour ne pas gêner la partie. Le dossier `logs/` est trouvé en remontant depuis le dossier courant jusqu'à celui qui contient `pom.xml` et `songo-jeu/pom.xml` ; si aucun n'est trouvé, il est créé dans le dossier courant. Les tests système ne créent pas de journal d'exécution. `npm run build` ou `npm run dev` lancés seuls n'écrivent pas de journal.

#### Fonctionnement et entretien

| Élément | Rôle |
|---|---|
| `songo-jeu/src/main/java/com/songo/ga/Journal.java` | Nom et emplacement des journaux d'exécution |
| `pom.xml` | Date commune du build et suppression des anciens journaux avec `clean` |

`mvn clean` supprime aussi les dossiers `.angular`, `node`, `node_modules` et `dist` (racine, modules et `songo-social/dist`) ; le build suivant retélécharge donc Node et les dépendances web (accès Internet requis).

`logs/` est ignoré par Git. `mvn clean` supprime les `.log` de `logs/` quand le projet parent fait partie du build (pas avec `-pl` limité à des modules). Sous Windows, un journal ouvert par une application en cours ne peut pas être supprimé : un avertissement est affiché et le build continue.

### Dépannage

| Symptôme | Cause et solution |
|---|---|
| `MessageSourceProperties` introuvable dans `ApplicationTests` | Observé avec le JDK `24-ea+7`, cause probable : utiliser un JDK final (`mvn -v` indique le JDK utilisé) |

## Interfaces web

| Module | Contenu |
|---|---|
| `songo-jeu` | Règles, console, Swing |
| `songo-angular` | Interface Angular 22.3 |
| `songo-react` | Interface React 19.3 (Vite 8.4) |
| `songo-web` | Serveur Spring Boot : API REST et les deux interfaces |

```
mvn clean install
java -jar songo-web/target/songo-web.jar
```

Puis ouvrir http://127.0.0.1:8080/angular/ ou http://127.0.0.1:8080/react/. Maven télécharge Node 22.24.0 dans chaque module web (accès Internet requis).

| Requête | Effet |
|---|---|
| `POST /api/parties` | Nouvelle partie (`contreOrdinateur`, `simple`, `glouton`, `septiemeStricte`) |
| `POST /api/parties/{id}/coups/{case}` | Coup humain, case 0 à 13 |
| `POST /api/parties/{id}/ordinateur` | Coup de l’ordinateur |

Le serveur applique les règles. Un coup refusé renvoie 409, une partie inconnue 404. Les parties sont gardées en mémoire (500 au plus) et perdues à l’arrêt. Le serveur n’écoute que sur la machine locale et n’a pas d’authentification. Sur le web, l’objectif (40 graines), la limite (200 coups) et la profondeur (6) sont fixes.

Développement : lancer le serveur, puis `npm install` et `npm run dev` dans `songo-angular` ou `songo-react` (Node 22.22.3 ou plus).

### Vérification des modules web (29 décembre 2026)

| Famille | Résultat |
|---|---|
| Construction Angular et React (`mvn clean install`) | Réussie |
| Service web (`ServicePartiesTests`) | 2 / 2 réussis |
| Jar du serveur `songo-web.jar` | Construit |
| Parcours navigateur (un coup, réponse de l’ordinateur) | Réussi sur les deux, avec un serveur de test à la place de Spring |
| Contrôleur REST | Non vérifié |

## Jeu pour les réseaux sociaux

`songo-social` est un jeu en JavaScript sur canvas, sans serveur, construit par `mvn install` (qui lance `sh construire.sh`). Il reprend les règles en copie. Le mini jeu TikTok est un projet Cocos Creator distinct qui génère son moteur depuis la même copie. Détails, limites et publication : [songo-social/ReadMe.md](songo-social/ReadMe.md).

## 3. Règles du jeu

### Matériel

14 cases en deux rangées de 7, et 70 graines (5 par case au départ). Chaque joueur possède la rangée située devant lui.

```
        1    2    3    4    5    6    7
  J2 |  5 |  5 |  5 |  5 |  5 |  5 |  5 |
  J1 |  5 |  5 |  5 |  5 |  5 |  5 |  5 |
        7    6    5    4    3    2    1
```

Les cases sont numérotées de 1 à 7 dans le sens du semis de chaque joueur.

### Semis

Le joueur ramasse toutes les graines d'une de ses cases et les dépose une à une : de droite à gauche dans son camp, puis de gauche à droite chez l'adversaire.

**Grenier (14 graines ou plus)** : après un tour complet sans la case de départ, le reste est semé uniquement chez l'adversaire.

### Captures

- La dernière graine doit tomber chez l'adversaire, dans une case qui contient alors 2, 3 ou 4 graines.
- **Chaîne** : les cases adverses précédentes contenant 2 à 4 graines sont prises aussi, sans interruption.
- **Première case adverse** : pas de prise si le semis s'y termine, mais elle peut faire partie d'une chaîne.
- **Fin de grand tour** : si le grenier se termine sur cette première case, une seule graine est prise.
- **Grand chelem** : si la prise devait vider tout le camp adverse, rien n'est capturé.

### 7e case

Il est interdit d'y jouer 1 ou 2 graines, sauf par contrainte (aucun autre coup). Les graines s'ajoutent alors aux captures de l'adversaire (interprétation retenue du texte de référence).

### Solidarité

Si le camp adverse est vide, il faut lui donner au moins 7 graines, ou à défaut le maximum possible.

### Fin de partie

La partie s'arrête dès qu'une de ces conditions est remplie :

- un joueur atteint l'objectif (40 par défaut) ;
- il reste moins de 10 graines sur le tablier ;
- aucun coup n'est possible (solidarité impossible comprise) ;
- la limite de coups sans capture est atteinte (ajout du programme contre les boucles).

Si personne n'a atteint l'objectif par ses captures, chacun ajoute les graines de son camp. Le gagnant doit atteindre l'objectif et avoir plus que l'autre, sinon la partie est nulle.

### Variantes

Les règles changent selon les communautés.

- **Objectif** : `--victoire=36` à `70`.
- **Variante simple** (initiation) : ni grenier ni interdit de la 7e case ; le semis continue en boucle en sautant la case de départ. Les autres règles sont inchangées.
- **7e case stricte** : d'après une version citée par [Games Rules](https://gamesrules.net/songo/), appliquée ici dès le premier coup.

### Règle, choix retenu, Games Rules

Référence principale : [Club Awalé](https://www.clubawale.com/post/comment-jouer-le-songo), qui décrit la version la plus répandue chez les Ewondo et les Bulu.

| Règle | Choix retenu (Club Awalé) | Games Rules |
|---|---|---|
| Mise en place | 2 × 7 cases, 5 graines par case | Non relu |
| Qui commence | Libre (`--commence=1\|2`) | Non relu |
| Semis | Une graine par case, sans en sauter, en boucle | Non relu |
| 14 graines ou plus | Un tour sans la case de départ, puis le camp adverse seulement | Non relu |
| Prise | Dernière graine chez l'adversaire, total de 2 à 4 | Non relu |
| Prise en chaîne | Cases précédentes contenant 2 à 4 graines | Non relu |
| Première case adverse | Pas de prise isolée, mais prise possible dans une chaîne | Non relu |
| Fin de grand tour sur la première case | Une seule graine prise | Non relu |
| 7e case | 1 ou 2 graines interdites sauf contrainte ; elles reviennent alors à l'adversaire | Variante stricte : au moins 8 graines, capture ou contrainte (`--septieme-stricte`) |
| Vider le camp adverse | Coup jouable, mais aucune prise | Non relu |
| Solidarité | Donner au moins 7 graines, sinon le maximum | Non relu |
| Fin de partie | 40 graines, moins de 10 sur le tablier, ou solidarité impossible | Non relu |
| Graines restantes | À chaque propriétaire du camp | Non relu |
| Victoire | Au moins 40 graines, sinon nulle | Non relu |

« Non relu » : la page [Games Rules](https://gamesrules.net/songo/) n'a pas pu être consultée lors de cette révision. La variante de la 7e case est reprise de la version précédente de ce fichier, sans nouvelle vérification.

La limite de coups sans capture (`--limite`, 200 par défaut) ne figure pas dans les règles du Club Awalé : c'est une protection du programme contre les boucles.

### Interface graphique

`java -jar songo-jeu/target/songo-exec.jar --interface=graphique`. Seules les cases permises sont cliquables. La rangée du bas est J1. Les messages apparaissent sous le plateau.

## 4. Architecture

```
pom.xml                        parent (5 modules)
logs/                          journaux (créé automatiquement)
songo-angular/  songo-react/  songo-web/
songo-social/                  jeu pour les réseaux sociaux
songo-jeu/
src/main/java/com/songo/ga/
├── Songo.java                 point d'entrée Spring Boot
├── Journal.java               nom des journaux d'exécution
├── SongoConfiguration.java    beans d'entrée et de sortie
├── SongoRunner.java           ligne de commande et assemblage
├── Options.java, Tests.java
├── modele/   Position
├── regles/   Regles, ReglesAbstraites, ReglesSongo, ReglesSimplifiees,
│             RegleCapture, FiltreCoups et ses filtres
├── joueur/   Joueur, JoueurHumain, JoueurGraphique, JoueurOrdinateur, JoueurGlouton
├── jeu/      Partie
└── vue/      Vue, VueConsole, VueGraphique, PanneauSongo, SaisieParClic
src/main/resources/application.properties
src/test/java/com/songo/ga/           tests JUnit
```

Spring Boot reste en périphérie : le jeu (`modele`, `regles`, `joueur`, `jeu`, `vue`) ne dépend d'aucune classe Spring.

Déroulement d'un tour : `Partie` demande à `Vue` d'afficher la `Position`, demande un coup au `Joueur`, puis `Regles` produit la nouvelle `Position`.

## 5. Design patterns

| Pattern | Où | Intérêt |
|---|---|---|
| Stratégie | `Joueur` (humain, ordinateur) | Changer de type de joueur sans toucher à `Partie` |
| Chaîne de filtres (proche de la chaîne de responsabilité) | `FiltreCoups` | Appliquer les restrictions l'une après l'autre |
| Patron de méthode | `ReglesAbstraites` | Les variantes ne redéfinissent que le semis et la cession |
| Objet valeur immuable | `Position` | Explorer des coups sans altérer la partie |
| Injection de dépendances et racine de composition | Spring (`SongoConfiguration`), `SongoRunner`, constructeurs | Assembler les implémentations hors du domaine |

## 6. Principes SOLID

- **Responsabilité unique** : règles, captures, recherche de coup et affichage sont séparés.
- **Ouvert/fermé** : une restriction est une nouvelle classe `FiltreCoups` ; elle s'injecte par le constructeur de la variante.
- **Substitution de Liskov** : tout `Joueur` retourne une case légale ou `Abandon`.
- **Ségrégation des interfaces** : `Regles`, `Joueur`, `Vue` et `FiltreCoups` sont ciblées.
- **Inversion des dépendances** : `Partie` et les joueurs dépendent de `Regles` et `Vue`, pas des classes concrètes du moteur et de l'affichage.

## 7. Paradigmes

- **Orienté objet** : interfaces, encapsulation, polymorphisme.
- **Fonctionnel** : interface fonctionnelle, lambdas, streams, état immuable.
- **Impératif** : boucles de semis et de capture.
- **Déclaratif** (ponctuel) : filtrage et sommes par streams.

## 8. Intelligence artificielle

`JoueurOrdinateur` utilise l'algorithme negamax avec élagage alpha-bêta. Il évalue une position par la différence des captures ; une victoire vaut 1000, une défaite -1000 et une nulle 0.

## 9. Tests

JUnit, lancé par Maven.

| Commande | Familles |
|---|---|
| `mvn test` | Unitaire, intégration (dont le contexte Spring), régression |
| `mvn verify` | Les mêmes, puis système et usabilité sur `songo-jeu/target/songo-exec.jar` |
| `mvn -Pmutation test -pl songo-jeu` | Mutation avec PIT (seuil 80 %, rapport dans `songo-jeu/target/pit-reports`) |

- **Unitaire** : `ModeleTests`, `ReglesTests`, `OptionsTests`, `JournalTests`
- **Extensions** : `ExtensionsTests` (variante, restriction, glouton, clics)
- **Intégration** : `IntegrationTests`, `ApplicationTests`
- **Régression** : `RegressionTests` (empreintes figées, à ne modifier que si une règle change volontairement)
- **Système et usabilité** : `SystemeIT`
- **Mutation** : PIT

### Résultats

`mvn clean install` réussi le 29 décembre 2026 à 05:00 (`BUILD SUCCESS`, `release 25`, Windows) avec 72 tests ; les journaux du même jour à 20:43 en montrent 73. Le 30 décembre 2026, les 73 tests ont réussi avec JDK 25 et JUnit, Spring étant remplacé par des substituts (ce n’est pas un build Maven).

| Famille | Résultat |
|---|---|
| Unitaire (dont `JournalTests`) | 46 / 46 réussis |
| Extensions | 6 / 6 réussis |
| Intégration (moteur, joueurs, vue) | 6 / 6 réussis |
| Intégration Spring (`ApplicationTests`) | 1 / 1 réussi |
| Régression | 2 / 2 réussis |
| Système et usabilité automatisée | 10 / 10 réussis |
| Service web | 2 / 2 réussis |
| Usabilité avec des joueurs | Non réalisé |
| Mutation (PIT) | Non mesuré |
| **Total exécuté** | **73 / 73 réussis** |

Après le build de 05:00, `.mvn/` et `outils/` ont été retirés, les POM adaptés et les paquets renommés ; un `mvn clean install` complet reste à faire pour les confirmer (ANO-005).

### Usabilité : essai avec des joueurs

Avec 3 à 5 personnes : lancer une partie contre l'ordinateur sans explication, jouer 5 coups, quitter, puis noter les hésitations (numérotation des cases, sens du semis, coups refusés).

## 10. Conventions de nommage

### Obligatoire (langage Java et compilateur)

| Règle | Exemple refusé |
|---|---|
| Un identifiant ne commence pas par un chiffre ; il contient lettres, chiffres, `_` ou `$` | `7case`, `ma-case` |
| Ni mot réservé, ni `true`, `false`, `null` ; `_` seul est réservé | `int case;` |
| La casse compte : `position` et `Position` sont deux noms différents | |
| Une classe publique de premier niveau est dans un fichier du même nom (exigé par `javac`) | `public class Partie` dans `Jeu.java` |
| `var`, `yield`, `record`, `sealed`, `permits` ne nomment pas un type | `class record {}` |

Références : [JLS, identifiants](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.8), [JLS, déclarations de types](https://docs.oracle.com/javase/specs/jls/se21/html/jls-7.html#jls-7.6).

### Recommandé (Oracle et Google), appliqué ici

| Élément | Convention | Exemple |
|---|---|---|
| Classe, interface, record, fichier | PascalCase | `JoueurGlouton` |
| Méthode, variable, paramètre | camelCase | `coupsLegaux` |
| Constante (`static final` immuable) | UPPER_SNAKE_CASE | `TOTAL_CASES` |
| Paquetage | minuscules | `com.songo.ga.regles` |

Le compilateur accepte un programme qui ne suit pas ces recommandations. Différences à connaître :

- Les [conventions d'Oracle](https://www.oracle.com/java/technologies/javase/codeconventions-namingconventions.html) sont anciennes et ne sont plus mises à jour.
- Le [guide de Google](https://google.github.io/styleguide/javaguide.html) termine les classes de test par `Test` ; ce projet garde `Tests`, et `IT` pour les tests Maven Failsafe.
- Google indente de 2 espaces ; ce projet garde 4. Seul le nommage a été revu.

## 11. Étendre le programme

| Extension | Contrat | Déjà fourni | Option |
|---|---|---|---|
| Interface graphique | `Vue`, et un `Joueur` qui attend les clics | `VueGraphique`, `PanneauSongo`, `JoueurGraphique` | `--interface=graphique` |
| Autre variante | `Regles` (ou hériter de `ReglesAbstraites`) | `ReglesSimplifiees` | `--variante=simple` |
| Autre ordinateur | `Joueur` | `JoueurGlouton` | `--ordinateur=glouton` |
| Nouvelle restriction | `FiltreCoups` | `FiltreSeptiemeStricte` | `--septieme-stricte` |

Chaque nouveauté se branche dans `SongoRunner`, avec son option dans `Options`.

## 12. Le songo et sa culture

D'après [Thot Cursus, « Cameroun : le songo, un jeu éducatif »](https://cursus.edu/fr/17149/cameroun-le-songo-un-jeu-educatif) (2008) :

- Jeu beti, pratiqué chez les Ewondo du Cameroun et des peuples cousins du Gabon, de Guinée équatoriale et du Moyen-Congo.
- Il portait autrefois une dimension religieuse et une philosophie de vie.
- Les parties s'accompagnent de joutes verbales : proverbes, taquineries et encouragements.
- Le plateau peut être une tige de bambou, de palmier ou de raphia, creusée de deux rangées de 7 trous.
- Serge Mbarga Owona l'a porté sur ordinateur ; le jeu est aujourd'hui vu comme un vecteur de culture à préserver.

### Le Songo'o en informatique

#### Développement d'un jeu ou d'une application

- **Modélisation** : le plateau se représente par un tableau circulaire de 14 cases contenant chacune 5 graines au départ, en Java, C, Python ou JavaScript par exemple. Ici, c'est le rôle de `Position`.
- **Règles** : le programme gère le semis dans le sens des aiguilles d'une montre, les prises dans le camp adverse, les interdits (comme affamer l'adversaire) et le score. La victoire demande 40 graines par défaut ; `--victoire=36` abaisse l'objectif à plus de la moitié des 70 graines.
- **Interfaces** : ligne de commande pour un projet académique, application web ou jeu mobile multijoueur. Ce projet propose la console, Swing et le web (Angular, React).

#### Intelligence artificielle et théorie des jeux

- **Algorithmes de décision** : comme les échecs ou l'awalé, le Songo'o est un jeu à information parfaite, bien adapté à Minimax et à l'élagage alpha-bêta. Ce projet en utilise la forme negamax (section 8).
- **Apprentissage par renforcement** : le jeu peut aussi servir à entraîner des modèles capables de stratégies à long terme. C'est une piste d'évolution, non réalisée dans ce projet.

#### Préservation et valorisation culturelle

- **Numérisation du patrimoine** : des initiatives adaptent ces jeux traditionnels au web et au mobile pour les faire découvrir aux jeunes générations et permettre de jouer en ligne. Par exemple, [songo-game.com](https://www.songo-game.com/) propose une application mobile avec jeu contre l'IA, parties en ligne et classements.

#### Pour aller plus loin

Liens consultés pour cette mise à jour (décembre 2026) :

- [Le360 Afrique : Songo'o, un jeu de stratégie](https://afrique.le360.ma/societe/cameroun-songoo-un-jeu-de-strategie-qui-dame-le-pion-aux-siecles_OLWFTQK2SVALRJGIS5PTRYQOWE/)
- [Escale à jeux : règles du songo (PDF)](https://regle.escaleajeux.fr/songo_rg.pdf) (certaines règles diffèrent de celles de la section 3)
- [Songo, jeu mobile](https://www.songo-game.com/)
- [Scribd : devoir sur une application web Songo](https://fr.scribd.com/document/1059909858/devoir-songo-complet) (description seule consultée)
- [Scribd : programmation du jeu Songo en C](https://fr.scribd.com/document/796925864/Ict103-Avant-Projet-Janvier-2023) (titre seul consulté)

Liens non vérifiés :

- [Actu Cameroun : des informaticiens modernisent le songo à Ngaoundéré](https://actucameroun.com/2019/06/21/numerique-des-informaticiens-modernisent-le-songo-a-ngaoundere/)
- [Journal Étudiant : le jeu de songo, du physique au numérique](https://www.journaletudiant.com/jeu-de-songo-du-physique-au-numerique/)
- [Vidéo YouTube](https://www.youtube.com/watch?v=QpxzXR0XDfQ&t=10)

## 13. Description des classes

| Classe | Rôle |
|---|---|
| `Songo` | Point d’entrée Spring Boot de la console et de l’interface Swing. |
| `SongoRunner` | Lit la ligne de commande, assemble règles, joueurs et vue, puis affiche l’aide, lance l’autotest ou une partie. Code de retour 1 si une option est invalide. |
| `SongoConfiguration` | Fournit à Spring la vue console et le lecteur du clavier. |
| `Options` | Valeurs immuables de la ligne de commande : lit, contrôle les bornes et refuse toute option inconnue. Les joueurs sont numérotés 0 et 1 en interne. |
| `Tests` | Autotest de l’option --test : captures, 7e case, solidarité, fin de partie et conservation des 70 graines sur 5000 parties aléatoires. |
| `Journal` | Nom des journaux d'exécution (`logs/<module>_YYYY-MM-DD_HH-MI-SS.log`) et recherche de la racine du projet. |
| `Partie` | Boucle de jeu : affiche la position, demande un coup au joueur, applique les règles, annonce le résultat ou l’abandon. |
| `Joueur` | Contrat d’un joueur : choisir une case légale, ou ABANDON. |
| `JoueurHumain` | Joueur au clavier : propose les cases permises, redemande après une saisie invalide, q pour quitter. |
| `JoueurGraphique` | Joueur Swing : attend le clic sur une case permise. |
| `JoueurOrdinateur` | Ordinateur : negamax avec élagage alpha-bêta, profondeur réglable. |
| `JoueurGlouton` | Ordinateur débutant : choisit le meilleur gain immédiat. |
| `Position` | État immuable : 14 cases, scores, joueur au trait et coups sans capture. |
| `Regles` | Contrat du moteur : coups légaux, application d’un coup, fin, scores et vainqueur. |
| `ReglesAbstraites` | Tronc commun des variantes (patron de méthode) : filtres, captures, fin de partie et décompte. |
| `ReglesSongo` | Variante Ewondo et Bulu : grenier, 7e case et solidarité. |
| `ReglesSimplifiees` | Variante d’initiation : semis en boucle, sans grenier ni interdit de la 7e case. |
| `FabriqueRegles` | Assemble la variante et la restriction choisies, pour la console, Swing et le web. |
| `RegleCapture` | Prises de 2 à 4 graines, chaîne, première case protégée, fin de grand tour et grand chelem. |
| `FiltreCoups` | Contrat d’une restriction sur les coups ; les filtres s’enchaînent. |
| `FiltreSeptiemeCase` | Interdit la 7e case avec 1 ou 2 graines, sauf contrainte. |
| `FiltreSeptiemeStricte` | Restriction optionnelle : 7e case seulement avec 8 graines, une capture ou par contrainte. |
| `FiltreSolidarite` | Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible. |
| `Vue` | Contrat de sortie : afficher la position, demander une saisie, écrire un message. |
| `VueConsole` | Dessine le plateau et les messages en mode texte. |
| `VueGraphique` | Fenêtre Swing ; la partie tourne hors du fil graphique et attend la fermeture. |
| `PanneauSongo` | Plateau Swing : 14 boutons, scores, messages et file des clics. |
| `SaisieParClic` | Contrat d’attente d’un clic sur une case permise. |
| `ApplicationTests` | Intégration Spring : le contexte démarre et affiche l’aide. |
| `OptionsTests` | Valeurs par défaut, toutes les options et options refusées. |
| `JournalTests` | Nom des journaux et dossier racine. |
| `ModeleTests` | Position initiale et immuabilité. |
| `ReglesTests` | Tests unitaires des captures, des filtres et du moteur. |
| `IntegrationTests` | Moteur, joueurs, partie et vue console assemblés. |
| `Outils` | Construction de positions de test. |
| `RegressionTests` | Empreintes de référence des parties et des choix de l’ordinateur. |
| `SystemeIT` | Tests système et d’usabilité sur le jar exécutable. |
| `Verification` | Collecte les cas sous forme de tests dynamiques JUnit. |
| `ExtensionsTests` | Variante simple, 7e case stricte, glouton et clics Swing. |
| `ServiceParties` | Parties web en mémoire (500 au plus) : créer, jouer un coup humain, faire jouer l’ordinateur. Lève une erreur pour un coup refusé ou une partie inconnue. |
| `SongoWeb` | Serveur web : sert /angular/ et /react/ et expose l’API POST /api/parties, /api/parties/{id}/coups/{case} (case 0 à 13) et /api/parties/{id}/ordinateur. |
| `ServicePartiesTests` | Alternance humain et ordinateur, refus des coups invalides. |

## Journaux

Tous les journaux sont dans `logs/`, à la racine, nommés `<module>_AAAA-MM-JJ_HH-MM-SS.log`.

| Module | Contenu du journal |
| --- | --- |
| songo-parent | phases du build Maven |
| songo-jeu | phases du build, tests, actions de la console et de l’interface Swing |
| songo-web | phases du build, tests, requêtes et parties (avec le moteur utilisé par le serveur) |
| songo-angular, songo-react | phases du build ; actions du navigateur, reçues par songo-web (`POST /api/journal/{module}`) |
| songo-social | phases du build et sortie de `construire.sh` |

Sur Facebook, YouTube et TikTok, le jeu ne peut pas écrire sur votre disque : ses actions vont dans la console de l’appareil. Le calcul des règles est au niveau `trace`, désactivé par défaut (`LOGGING_LEVEL_SONGO=trace`). Les messages détaillés de Maven, npm et Angular restent dans la console.
