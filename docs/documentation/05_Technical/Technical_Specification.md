---
title: "Spécification technique"
subtitle: "Songo — SONGO-DOC-TEC-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TEC-0001 |
| Catégorie | TEC |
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

- Tableau TAB-0013 : Erreurs

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie TEC.

# 2. Objectifs


Décrire l’implémentation, l’API et la construction.

# 3. Périmètre


Sources Java des modules songo-jeu et songo-web ; clients web.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Classes, interfaces et méthodes


Inventaire extrait du code source (commentaires Javadoc repris tels quels ; méthodes privées exclues).

### Journal

Source : `songo-jeu/src/main/java/com/songo/ga/Journal.java`

Nom du fichier journal : logs/&lt;module&gt;-YYYY-MM-DD-HH-MI-SS.log, à la racine du projet.

- `public static String propriete(String module)` : Propriété Spring Boot qui active le journal du module.
- `static Path racine(Path depart)` : Premier dossier parent contenant pom.xml et songo-jeu/pom.xml ; à défaut, le dossier de départ.
- `static String fichier(String module, LocalDateTime instant)`

### Options

Source : `songo-jeu/src/main/java/com/songo/ga/Options.java`

Valeurs immuables de la ligne de commande : lit, contrôle les bornes et refuse toute option inconnue. Les joueurs sont numérotés 0 et 1 en interne.  Rôle : traduire les arguments du programme en réglages typés, que SongoRunner utilise pour assembler les règles, les joueurs et la vue.  But : concentrer la lecture et le contrôle des arguments en un seul endroit, pour que le reste du jeu ne reçoive que des valeurs valides.  Fonctionnalités :

- `static Options lire(String[] arguments)` : Lit la ligne de commande en partant des valeurs par défaut.

### Songo

Source : `songo-jeu/src/main/java/com/songo/ga/Songo.java`

Point d’entrée Spring Boot de la console et de l’interface Swing.   Options : java -jar songo-jeu/target/songo-exec.jar [options] --aide                            affiche l’aide --ia=0|1|2                        joueur tenu par l’ordinateur (0 = aucun, défaut 2) --profondeur=N                    force de l’ordinateur, 1 à 10 (défaut 6) --commence=1|2                    joueur qui commence (défaut 1) --limite=N                        fin après N coups sans capture, 1 à 10000 (défaut 200) --victoire=N                      graines pour gagner, 36 à 70 (défaut 40) --test                            vérifie les règles puis quitte --interface=console|graphique     affichage (défaut console) --variante=songo|simple           règles (défaut songo) --ordinateur=alphabeta|glouton    type d’ordinateur (défaut alphabeta) --septieme-stricte                7e case : 8 graines, capture ou contrainte En jeu : case 1 à 7, ou q pour quitter. Web : java -jar songo-web/target/songo-web.jar (http://127.0.0.1:8080)

- `public static void main(String[] arguments)`

### SongoConfiguration

Source : `songo-jeu/src/main/java/com/songo/ga/SongoConfiguration.java`

Fournit à Spring la vue console et le lecteur du clavier.

- `Vue affichage()`
- `Scanner entree()`

### SongoRunner

Source : `songo-jeu/src/main/java/com/songo/ga/SongoRunner.java`

Lit la ligne de commande, assemble règles, joueurs et vue, puis affiche l’aide, lance l’autotest ou une partie. Code de retour 1 si une option est invalide.   Options : java -jar songo-jeu/target/songo-exec.jar [options] --aide                            affiche l’aide --ia=0|1|2                        joueur tenu par l’ordinateur (0 = aucun, défaut 2) --profondeur=N                    force de l’ordinateur, 1 à 10 (défaut 6) --commence=1|2                    joueur qui commence (défaut 1) --limite=N                        fin après N coups sans capture, 1 à 10000 (défaut 200) --victoire=N                      graines pour gagner, 36 à 70 (défaut 40) --test                            vérifie les règles puis quitte --interface=console|graphique     affichage (défaut console) --variante=songo|simple           règles (défaut songo) --ordinateur=alphabeta|glouton    type d’ordinateur (défaut alphabeta) --septieme-stricte                7e case : 8 graines, capture ou contrainte En jeu : case 1 à 7, ou q pour quitter. Web : java -jar songo-web/target/songo-web.jar (http://127.0.0.1:8080)

- `public void run(ApplicationArguments arguments)`
- `public int getExitCode()`

### Tests

Source : `songo-jeu/src/main/java/com/songo/ga/Tests.java`

Autotest de l’option --test : captures, 7e case, solidarité, fin de partie et conservation des 70 graines sur 5000 parties aléatoires.

- `static void lancer()`

### Partie

Source : `songo-jeu/src/main/java/com/songo/ga/jeu/Partie.java`

Boucle de jeu : affiche la position, demande un coup au joueur, applique les règles, annonce le résultat ou l’abandon.

- `public Partie(Regles moteur, Joueur[] joueurs, Vue affichage)`
- `public void derouler(Position position)`

### Joueur

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/Joueur.java`

Contrat d’un joueur : choisir une case légale, ou ABANDON.

- `int choisir(Position position)` : Retourne une case légale, ou Abandon.

### JoueurGlouton

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGlouton.java`

Ordinateur débutant : choisit le meilleur gain immédiat.

- `public JoueurGlouton(Regles moteur, Vue affichage)`
- `public int choisir(Position position)`

### JoueurGraphique

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGraphique.java`

Joueur Swing : attend le clic sur une case permise.

- `public JoueurGraphique(Regles moteur, SaisieParClic saisie)`
- `public int choisir(Position position)`

### JoueurHumain

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurHumain.java`

Joueur au clavier : propose les cases permises, redemande après une saisie invalide, q pour quitter.

- `public JoueurHumain(Regles moteur, Scanner entree, Vue affichage)`
- `public int choisir(Position position)`

### JoueurOrdinateur

Source : `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurOrdinateur.java`

Ordinateur : negamax avec élagage alpha-bêta, profondeur réglable.

- `public JoueurOrdinateur(Regles moteur, int profondeur, Vue affichage)`
- `public int choisir(Position position)`

### Position

Source : `songo-jeu/src/main/java/com/songo/ga/modele/Position.java`

État immuable : 14 cases, scores, joueur au trait et coups sans capture.

- `public Position(int[] cases, int[] scores, int joueur, int coupsSansCapture)`
- `public static Position initiale(int joueur)`
- `public int graines(int numeroCase)`
- `public int[] cases()`
- `public int[] scores()`
- `public int score(int qui)`
- `public int joueur()`
- `public int coupsSansCapture()`
- `public int grainesDe(int qui)`

### FabriqueRegles

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FabriqueRegles.java`

Assemble la variante et la restriction choisies, pour la console, Swing et le web.

- `public static Regles creer(boolean simple, boolean septiemeStricte, int victoire, int limite)`

### FiltreCoups

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreCoups.java`

Contrat d’une restriction sur les coups ; les filtres s’enchaînent.

- `List<Integer> filtrer(Position position, List<Integer> coups)`

### FiltreSeptiemeCase

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeCase.java`

Interdit la 7e case avec 1 ou 2 graines, sauf contrainte.

- `static boolean estFaible(Position position, int numeroCase)`
- `public List<Integer> filtrer(Position position, List<Integer> coups)`

### FiltreSeptiemeStricte

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeStricte.java`

Restriction optionnelle : 7e case seulement avec 8 graines, une capture ou par contrainte.

- `public FiltreSeptiemeStricte(Regles reference)` : Reference : moteur de la même variante, sans ce filtre, pour simuler.
- `public List<Integer> filtrer(Position position, List<Integer> coups)`

### FiltreSolidarite

Source : `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSolidarite.java`

Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible.

- `public List<Integer> filtrer(Position position, List<Integer> coups)`

### RegleCapture

Source : `songo-jeu/src/main/java/com/songo/ga/regles/RegleCapture.java`

Prises de 2 à 4 graines, chaîne, première case protégée, fin de grand tour et grand chelem.

- `int capturer(int[] cases, int derniere, int adversaire, boolean grenier)`

### Regles

Source : `songo-jeu/src/main/java/com/songo/ga/regles/Regles.java`

Contrat du moteur : coups légaux, application d’un coup, fin, scores et vainqueur.

- `List<Integer> coupsLegaux(Position position)`
- `Position jouerCoup(Position position, int numeroCase)`
- `boolean estFinie(Position position)`
- `int[] scoresFinaux(Position position)`
- `int vainqueur(Position position)` : 0 ou 1 pour le gagnant, -1 si la partie est nulle.

### ReglesAbstraites

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesAbstraites.java`

Tronc commun des variantes (patron de méthode) : filtres, captures, fin de partie et décompte.

- `abstract Semis semer(int[] cases, int origine, int graines)` : Distribue les graines retirées de la case d'origine.
- `boolean cedeLesGraines(Position position, int origine)` : Vrai si le coup donne ses graines à l'adversaire au lieu de semer.
- `public final List<Integer> coupsLegaux(Position position)`
- `public final Position jouerCoup(Position position, int origine)`
- `public boolean estFinie(Position position)`
- `public int[] scoresFinaux(Position position)`
- `public int vainqueur(Position position)`

### ReglesSimplifiees

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSimplifiees.java`

Variante d’initiation : semis en boucle, sans grenier ni interdit de la 7e case.

- `public ReglesSimplifiees(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- `super(scoreVictoire, limiteSansCapture, List.of(new FiltreSolidarite()), ajouts)`
- `Semis semer(int[] cases, int origine, int graines)`

### ReglesSongo

Source : `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSongo.java`

Variante Ewondo et Bulu : grenier, 7e case et solidarité.

- `public ReglesSongo(int scoreVictoire, int limiteSansCapture)`
- `this(scoreVictoire, limiteSansCapture, List.of())`
- `public ReglesSongo(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- `super(…)`
- `boolean cedeLesGraines(Position position, int origine)`
- `Semis semer(int[] cases, int origine, int graines)` : Un tour sans la case d'origine, puis le surplus chez l'adversaire.

### PanneauSongo

Source : `songo-jeu/src/main/java/com/songo/ga/vue/PanneauSongo.java`

Plateau Swing : 14 boutons, scores, messages et file des clics.

- `public PanneauSongo()`
- `super(new BorderLayout(8, 8))`
- `JButton bouton(int numeroCase)`
- `void montrer(Position position)`
- `void ecrire(String texte)`
- `void fermer()` : Appelée à la fermeture : libère la partie en attente.
- `public int attendreClic(List<Integer> permises)`

### SaisieParClic

Source : `songo-jeu/src/main/java/com/songo/ga/vue/SaisieParClic.java`

Contrat d’attente d’un clic sur une case permise.

- `int attendreClic(List<Integer> permises)` : Retourne la case cliquée, ou -1 si la fenêtre est fermée.

### Vue

Source : `songo-jeu/src/main/java/com/songo/ga/vue/Vue.java`

Contrat de sortie : afficher la position, demander une saisie, écrire un message.

- `void afficher(Position position)`
- `void demander(String texte)`
- `void message(String texte)`

### VueConsole

Source : `songo-jeu/src/main/java/com/songo/ga/vue/VueConsole.java`

Dessine le plateau et les messages en mode texte.

- `public VueConsole(PrintStream sortie)`
- `public void afficher(Position position)`
- `public void demander(String texte)`
- `public void message(String texte)`

### VueGraphique

Source : `songo-jeu/src/main/java/com/songo/ga/vue/VueGraphique.java`

Fenêtre Swing ; la partie tourne hors du fil graphique et attend la fermeture.

- `public VueGraphique()`
- `public void windowClosed(WindowEvent evenement)`
- `public SaisieParClic saisie()`
- `public void afficher(Position position)`
- `public void demander(String texte)`
- `public void message(String texte)`
- `public void attendreFermeture()`

### ServiceParties

Source : `songo-web/src/main/java/com/songo/ga/web/ServiceParties.java`

Parties web en mémoire (500 au plus) : créer, jouer un coup humain, faire jouer l’ordinateur. Lève une erreur pour un coup refusé ou une partie inconnue.

- `public void afficher(Position position) {}`
- `public void demander(String texte) {}`
- `public void message(String texte) {}`
- `public record Demande(…)`
- `public record Etat(…)`
- `protected boolean removeEldestEntry(Map.Entry<String, Session> ancienne)`
- `public Etat creer(Demande demande)`
- `public Etat jouer(String id, int numeroCase)` : Coup d'un joueur humain.
- `public Etat jouerOrdinateur(String id)`

### SongoWeb

Source : `songo-web/src/main/java/com/songo/ga/web/SongoWeb.java`

Serveur web : sert /angular/ et /react/ et expose l’API POST /api/parties, /api/parties/{id}/coups/{case} (case 0 à 13) et /api/parties/{id}/ordinateur.

- `public static void main(String[] arguments)`
- `public void addViewControllers(ViewControllerRegistry registre)`
- `Controleur(ServiceParties service)`
- `void introuvable() {}`
- `void refuse() {}`

# 7. Clients web


songo-angular (src/main.ts) et songo-react (src/main.jsx) affichent le plateau, les quatre options de création et jouent le tour de l’ordinateur après 700 ms. En erreur, ils invitent à lancer une nouvelle partie.

# 8. Exceptions et erreurs


**Tableau TAB-0013 : Erreurs**

| Situation | Traitement |
|------------------------|---------------------------------------------|
| Option invalide | IllegalArgumentException ; message, aide, code 1 |
| Joueur inconnu (Options) | IllegalArgumentException |
| Coup web refusé | IllegalStateException ; HTTP 409 |
| Partie inconnue | NoSuchElementException ; HTTP 404 |


# 9. Configuration


- songo-jeu : pas de serveur web, console limitée à WARN, journal à INFO pour le paquet com.songo.ga.
- songo-web : server.address=127.0.0.1, server.port=8080.
- pom.xml : date commune du build (songo.horodatage.timestamp) et suppression des anciens journaux avec « clean ».

# 10. Compilation


Depuis la racine :

```
mvn clean install
```

Pendant la phase package, le module songo-social lance « sh construire.sh » (exec-maven-plugin). Le script crée dans songo-social/dist les archives songo-web.zip, songo-facebook.zip, songo-youtube.zip et songo-tiktok.zip ; si l’une échoue, les autres sont tout de même construites et le build échoue. Le dossier dist/cocos est conservé par le script et par « mvn clean ».

# 11. Organisation des sources et journaux

songo-jeu/src/main/java/com/songo/ga contient le modèle, les règles, les joueurs, la boucle et les vues ; songo-web/src/main/java/com/songo/ga/web contient le contrôleur et le service. Les composants web sont songo-angular/src/main.ts et songo-react/src/main.jsx ; chaque module a ses dépendances npm et ses styles.

Les modules web utilisent frontend-maven-plugin pour installer Node et exécuter npm. Le serveur produit songo-web/target/songo-web.jar. La classe Journal configure les journaux d’exécution, placés dans logs/.

Les signatures complètes, méthodes privées et numéros de ligne figurent dans SONGO-DOC-TEC-0003 (Java_Catalog).


## Mini jeu TikTok

Sources dans songo-social/src, essais dans songo-social/tests. La commande « node src/preparer.js » assemble le projet Cocos Creator 3.8 dans songo-social/dist/cocos (scripts, moteur en module ES, sons WAV). L’archive songo-tiktok.zip contient ce projet sans ses caches : le mini jeu reste à construire avec Cocos Creator. La sauvegarde utilise TTMinis.game.getStorageSync et setStorageSync sous la clé songo ; hors TikTok, sys.localStorage. Les publicités utilisent createRewardedVideoAd et createInterstitialAd ; les identifiants d’emplacement sont vides par défaut.


# 12. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 13. Conclusions


L’inventaire doit être régénéré après tout changement de signature.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
