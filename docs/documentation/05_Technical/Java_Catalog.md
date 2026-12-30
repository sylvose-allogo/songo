---
title: "Catalogue des classes Java"
subtitle: "Songo — SONGO-DOC-TEC-0003"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|---|---|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-TEC-0003 |
| Version du document | 1.0.0 |
| Version du projet | 1.0.0 |
| Sources | Code source du projet Songo |
| Date de génération | 2026-12-29 |
| Statut | DRAFT |

**Historique des versions**

| Version | Date | Description |
|------------|------------|-------------------|
| 1.0.0 | 2026-12-29 | Première génération |

# Introduction
Cet inventaire est extrait des fichiers Java de l’archive. Les signatures affichées sont les déclarations simples reconnues sur une ligne. Pour les déclarations multilignes et les détails des paramètres, consulter le fichier source indiqué.
# Classes et interfaces
## Journal
Source — `songo-jeu/src/main/java/com/songo/ga/Journal.java`.
- L33 `public final class Journal`
- L42 `public static String propriete(String module)`
- L72 `static Path racine(Path depart)`
- L84 `static String fichier(String module, LocalDateTime instant)`
## Options
Source — `songo-jeu/src/main/java/com/songo/ga/Options.java`.
- L71 `record Options(`
- L94 `static Options lire(String[] arguments)`
- L141 `private static int valeur(String argument, String[] parties, int minimum, int maximum)`
- L152 `private static boolean choix(String argument, String[] parties, String defaut, String autre)`
## Songo
Source — `songo-jeu/src/main/java/com/songo/ga/Songo.java`.
- L49 `public class Songo`
- L58 `public static void main(String[] arguments)`
## SongoConfiguration
Source — `songo-jeu/src/main/java/com/songo/ga/SongoConfiguration.java`.
- L32 `class SongoConfiguration`
- L37 `Vue affichage()`
- L43 `Scanner entree()`
## SongoRunner
Source — `songo-jeu/src/main/java/com/songo/ga/SongoRunner.java`.
- L61 `class SongoRunner implements ApplicationRunner, ExitCodeGenerator`
- L84 `SongoRunner(Vue affichage, Scanner entree)`
- L90 `public void run(ApplicationArguments arguments)`
- L113 `public int getExitCode()`
- L117 `private void jouer(Options choix)`
## Tests
Source — `songo-jeu/src/main/java/com/songo/ga/Tests.java`.
- L31 `final class Tests`
- L37 `private static void verifier(boolean condition, String nom)`
- L46 `private static Position poser(int[]... paires)`
- L54 `private static int[] paire(int numeroCase, int graines)`
- L58 `static void lancer()`
## Partie
Source — `songo-jeu/src/main/java/com/songo/ga/jeu/Partie.java`.
- L31 `public final class Partie`
- L39 `public Partie(Regles moteur, Joueur[] joueurs, Vue affichage)`
- L45 `public void derouler(Position position)`
## Joueur
Source — `songo-jeu/src/main/java/com/songo/ga/joueur/Joueur.java`.
- L24 `public interface Joueur`
- L25 `int ABANDON = -1`
- L28 `int choisir(Position position)`
## JoueurGlouton
Source — `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGlouton.java`.
- L31 `public final class JoueurGlouton implements Joueur`
- L38 `public JoueurGlouton(Regles moteur, Vue affichage)`
- L44 `public int choisir(Position position)`
## JoueurGraphique
Source — `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGraphique.java`.
- L28 `public final class JoueurGraphique implements Joueur`
- L35 `public JoueurGraphique(Regles moteur, SaisieParClic saisie)`
- L41 `public int choisir(Position position)`
## JoueurHumain
Source — `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurHumain.java`.
- L33 `public final class JoueurHumain implements Joueur`
- L41 `public JoueurHumain(Regles moteur, Scanner entree, Vue affichage)`
- L48 `public int choisir(Position position)`
## JoueurOrdinateur
Source — `songo-jeu/src/main/java/com/songo/ga/joueur/JoueurOrdinateur.java`.
- L32 `public final class JoueurOrdinateur implements Joueur`
- L36 `private static final int INFINI = 10_000`
- L37 `private static final int VALEUR_VICTOIRE = 1_000`
- L43 `public JoueurOrdinateur(Regles moteur, int profondeur, Vue affichage)`
- L50 `public int choisir(Position position)`
- L75 `private int evaluer(Position position, int reste, int alpha, int beta)`
## Position
Source — `songo-jeu/src/main/java/com/songo/ga/modele/Position.java`.
- L27 `public final class Position`
- L29 `public static final int COTE = 7`
- L30 `public static final int TOTAL_CASES = 2 * COTE`
- L31 `public static final int GRAINES_DEPART = 5`
- L38 `public Position(int[] cases, int[] scores, int joueur, int coupsSansCapture)`
- L45 `public static Position initiale(int joueur)`
- L51 `public int graines(int numeroCase)`
- L55 `public int[] cases()`
- L59 `public int[] scores()`
- L63 `public int score(int qui)`
- L67 `public int joueur()`
- L71 `public int coupsSansCapture()`
- L75 `public int grainesDe(int qui)`
## FabriqueRegles
Source — `songo-jeu/src/main/java/com/songo/ga/regles/FabriqueRegles.java`.
- L26 `public final class FabriqueRegles`
- L32 `public static Regles creer(boolean simple, boolean septiemeStricte, int victoire, int limite)`
## FiltreCoups
Source — `songo-jeu/src/main/java/com/songo/ga/regles/FiltreCoups.java`.
- L26 `public interface FiltreCoups`
- L27 `List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSeptiemeCase
Source — `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeCase.java`.
- L29 `final class FiltreSeptiemeCase implements FiltreCoups`
- L33 `static boolean estFaible(Position position, int numeroCase)`
- L38 `public List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSeptiemeStricte
Source — `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeStricte.java`.
- L28 `public final class FiltreSeptiemeStricte implements FiltreCoups`
- L32 `private static final int MINIMUM = 8`
- L37 `public FiltreSeptiemeStricte(Regles reference)`
- L42 `public List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSolidarite
Source — `songo-jeu/src/main/java/com/songo/ga/regles/FiltreSolidarite.java`.
- L29 `final class FiltreSolidarite implements FiltreCoups`
- L34 `public List<Integer> filtrer(Position position, List<Integer> coups)`
- L51 `private static int grainesTransmises(Position position, int numeroCase)`
## RegleCapture
Source — `songo-jeu/src/main/java/com/songo/ga/regles/RegleCapture.java`.
- L28 `final class RegleCapture`
- L32 `int capturer(int[] cases, int derniere, int adversaire, boolean grenier)`
## Regles
Source — `songo-jeu/src/main/java/com/songo/ga/regles/Regles.java`.
- L25 `public interface Regles`
- L26 `List<Integer> coupsLegaux(Position position)`
- L28 `Position jouerCoup(Position position, int numeroCase)`
- L30 `boolean estFinie(Position position)`
- L32 `int[] scoresFinaux(Position position)`
- L35 `int vainqueur(Position position)`
## ReglesAbstraites
Source — `songo-jeu/src/main/java/com/songo/ga/regles/ReglesAbstraites.java`.
- L34 `public abstract class ReglesAbstraites implements Regles`
- L39 `record Semis(int derniere, boolean grenier) {}`
- L41 `private static final int MINIMUM_TABLIER = 10`
- L62 `abstract Semis semer(int[] cases, int origine, int graines)`
- L65 `boolean cedeLesGraines(Position position, int origine)`
- L70 `public final List<Integer> coupsLegaux(Position position)`
- L84 `public final Position jouerCoup(Position position, int origine)`
- L107 `public boolean estFinie(Position position)`
- L118 `public int[] scoresFinaux(Position position)`
- L128 `public int vainqueur(Position position)`
## ReglesSimplifiees
Source — `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSimplifiees.java`.
- L28 `public final class ReglesSimplifiees extends ReglesAbstraites`
- L32 `public ReglesSimplifiees(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- L37 `Semis semer(int[] cases, int origine, int graines)`
## ReglesSongo
Source — `songo-jeu/src/main/java/com/songo/ga/regles/ReglesSongo.java`.
- L31 `public final class ReglesSongo extends ReglesAbstraites`
- L35 `public ReglesSongo(int scoreVictoire, int limiteSansCapture)`
- L39 `public ReglesSongo(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- L49 `boolean cedeLesGraines(Position position, int origine)`
- L55 `Semis semer(int[] cases, int origine, int graines)`
## PanneauSongo
Source — `songo-jeu/src/main/java/com/songo/ga/vue/PanneauSongo.java`.
- L42 `public final class PanneauSongo extends JPanel implements SaisieParClic`
- L46 `private static final long serialVersionUID = 1L`
- L47 `private static final int FERMETURE = -1`
- L50 `private final JButton[] boutons = new JButton[TOTAL_CASES]`
- L55 `public PanneauSongo()`
- L77 `JButton bouton(int numeroCase)`
- L81 `void montrer(Position position)`
- L97 `void ecrire(String texte)`
- L103 `void fermer()`
- L110 `public int attendreClic(List<Integer> permises)`
- L124 `private void desactiver()`
## SaisieParClic
Source — `songo-jeu/src/main/java/com/songo/ga/vue/SaisieParClic.java`.
- L23 `public interface SaisieParClic`
- L25 `int attendreClic(List<Integer> permises)`
## Vue
Source — `songo-jeu/src/main/java/com/songo/ga/vue/Vue.java`.
- L23 `public interface Vue`
- L24 `void afficher(Position position)`
- L26 `void demander(String texte)`
- L28 `void message(String texte)`
## VueConsole
Source — `songo-jeu/src/main/java/com/songo/ga/vue/VueConsole.java`.
- L29 `public final class VueConsole implements Vue`
- L35 `public VueConsole(PrintStream sortie)`
- L40 `public void afficher(Position position)`
- L56 `public void demander(String texte)`
- L63 `public void message(String texte)`
## VueGraphique
Source — `songo-jeu/src/main/java/com/songo/ga/vue/VueGraphique.java`.
- L32 `public final class VueGraphique implements Vue`
- L36 `private static final int PAUSE_MILLISECONDES = 600`
- L41 `public VueGraphique()`
- L62 `public SaisieParClic saisie()`
- L67 `public void afficher(Position position)`
- L79 `public void demander(String texte)`
- L84 `public void message(String texte)`
- L89 `public void attendreFermeture()`
## ServiceParties
Source — `songo-web/src/main/java/com/songo/ga/web/ServiceParties.java`.
- L42 `public class ServiceParties`
- L45 `private static final int MAXIMUM_PARTIES = 500`
- L54 `public record Demande(`
- L61 `public record Etat(`
- L72 `private static final class Session`
- L88 `public Etat creer(Demande demande)`
- L104 `public Etat jouer(String id, int numeroCase)`
- L118 `public Etat jouerOrdinateur(String id)`
- L131 `private Session session(String id)`
- L139 `private Etat etat(String id, Session session)`
## SongoWeb
Source — `songo-web/src/main/java/com/songo/ga/web/SongoWeb.java`.
- L44 `public class SongoWeb implements WebMvcConfigurer`
- L53 `public static void main(String[] arguments)`
- L63 `public void addViewControllers(ViewControllerRegistry registre)`
- L75 `static class Controleur`
# Conclusion
Cet inventaire ne remplace pas Javadoc et ne décrit pas toutes les déclarations multilignes.
