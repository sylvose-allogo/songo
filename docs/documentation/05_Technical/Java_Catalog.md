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
Source — `songo-jeu/src/main/java/songo/Journal.java`.
- L21 `public final class Journal`
- L29 `public static String propriete(String module)`
- L35 `static Path racine(Path depart)`
- L44 `static String fichier(String module, LocalDateTime instant)`
## Options
Source — `songo-jeu/src/main/java/songo/Options.java`.
- L63 `record Options(`
- L77 `static Options parDefaut()`
- L82 `boolean avecOrdinateur()`
- L92 `boolean estOrdinateur(int joueur)`
- L107 `static Options lire(String[] arguments)`
- L153 `private static int valeur(String argument, String[] parties, int minimum, int maximum)`
- L164 `private static boolean choix(String argument, String[] parties, String defaut, String autre)`
## Songo
Source — `songo-jeu/src/main/java/songo/Songo.java`.
- L38 `public class Songo`
- L40 `public static void main(String[] arguments)`
## SongoConfiguration
Source — `songo-jeu/src/main/java/songo/SongoConfiguration.java`.
- L24 `class SongoConfiguration`
- L27 `Vue affichage()`
- L32 `Scanner entree()`
## SongoRunner
Source — `songo-jeu/src/main/java/songo/SongoRunner.java`.
- L53 `class SongoRunner implements ApplicationRunner, ExitCodeGenerator`
- L76 `SongoRunner(Vue affichage, Scanner entree)`
- L82 `public void run(ApplicationArguments arguments)`
- L105 `public int getExitCode()`
- L109 `private void jouer(Options choix)`
## Tests
Source — `songo-jeu/src/main/java/songo/Tests.java`.
- L22 `final class Tests`
- L26 `private static void verifier(boolean condition, String nom)`
- L34 `private static Position poser(int[]... paires)`
- L42 `private static int[] paire(int numeroCase, int graines)`
- L46 `static void lancer()`
## Partie
Source — `songo-jeu/src/main/java/songo/jeu/Partie.java`.
- L21 `public final class Partie`
- L27 `public Partie(Regles moteur, Joueur[] joueurs, Vue affichage)`
- L33 `public void derouler(Position position)`
## Joueur
Source — `songo-jeu/src/main/java/songo/joueur/Joueur.java`.
- L18 `public interface Joueur`
- L19 `int ABANDON = -1`
- L22 `int choisir(Position position)`
## JoueurGlouton
Source — `songo-jeu/src/main/java/songo/joueur/JoueurGlouton.java`.
- L22 `public final class JoueurGlouton implements Joueur`
- L27 `public JoueurGlouton(Regles moteur, Vue affichage)`
- L33 `public int choisir(Position position)`
## JoueurGraphique
Source — `songo-jeu/src/main/java/songo/joueur/JoueurGraphique.java`.
- L20 `public final class JoueurGraphique implements Joueur`
- L25 `public JoueurGraphique(Regles moteur, SaisieParClic saisie)`
- L31 `public int choisir(Position position)`
## JoueurHumain
Source — `songo-jeu/src/main/java/songo/joueur/JoueurHumain.java`.
- L24 `public final class JoueurHumain implements Joueur`
- L30 `public JoueurHumain(Regles moteur, Scanner entree, Vue affichage)`
- L37 `public int choisir(Position position)`
## JoueurOrdinateur
Source — `songo-jeu/src/main/java/songo/joueur/JoueurOrdinateur.java`.
- L22 `public final class JoueurOrdinateur implements Joueur`
- L24 `private static final int INFINI = 10_000`
- L25 `private static final int VALEUR_VICTOIRE = 1_000`
- L31 `public JoueurOrdinateur(Regles moteur, int profondeur, Vue affichage)`
- L38 `public int choisir(Position position)`
- L58 `private int evaluer(Position position, int reste, int alpha, int beta)`
## Position
Source — `songo-jeu/src/main/java/songo/modele/Position.java`.
- L19 `public final class Position`
- L21 `public static final int COTE = 7`
- L22 `public static final int TOTAL_CASES = 2 * COTE`
- L23 `public static final int GRAINES_DEPART = 5`
- L30 `public Position(int[] cases, int[] scores, int joueur, int coupsSansCapture)`
- L37 `public static Position initiale(int joueur)`
- L43 `public int graines(int numeroCase)`
- L47 `public int[] cases()`
- L51 `public int[] scores()`
- L55 `public int score(int qui)`
- L59 `public int joueur()`
- L63 `public int coupsSansCapture()`
- L67 `public int grainesDe(int qui)`
## FabriqueRegles
Source — `songo-jeu/src/main/java/songo/regles/FabriqueRegles.java`.
- L18 `public final class FabriqueRegles`
- L22 `public static Regles creer(boolean simple, boolean septiemeStricte, int victoire, int limite)`
## FiltreCoups
Source — `songo-jeu/src/main/java/songo/regles/FiltreCoups.java`.
- L20 `public interface FiltreCoups`
- L21 `List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSeptiemeCase
Source — `songo-jeu/src/main/java/songo/regles/FiltreSeptiemeCase.java`.
- L21 `final class FiltreSeptiemeCase implements FiltreCoups`
- L23 `static boolean estFaible(Position position, int numeroCase)`
- L28 `public List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSeptiemeStricte
Source — `songo-jeu/src/main/java/songo/regles/FiltreSeptiemeStricte.java`.
- L21 `public final class FiltreSeptiemeStricte implements FiltreCoups`
- L23 `private static final int MINIMUM = 8`
- L28 `public FiltreSeptiemeStricte(Regles reference)`
- L33 `public List<Integer> filtrer(Position position, List<Integer> coups)`
## FiltreSolidarite
Source — `songo-jeu/src/main/java/songo/regles/FiltreSolidarite.java`.
- L22 `final class FiltreSolidarite implements FiltreCoups`
- L25 `public List<Integer> filtrer(Position position, List<Integer> coups)`
- L41 `private static int grainesTransmises(Position position, int numeroCase)`
## RegleCapture
Source — `songo-jeu/src/main/java/songo/regles/RegleCapture.java`.
- L18 `final class RegleCapture`
- L20 `int capturer(int[] cases, int derniere, int adversaire, boolean grenier)`
## Regles
Source — `songo-jeu/src/main/java/songo/regles/Regles.java`.
- L19 `public interface Regles`
- L20 `List<Integer> coupsLegaux(Position position)`
- L22 `Position jouerCoup(Position position, int numeroCase)`
- L24 `boolean estFinie(Position position)`
- L26 `int[] scoresFinaux(Position position)`
- L29 `int vainqueur(Position position)`
## ReglesAbstraites
Source — `songo-jeu/src/main/java/songo/regles/ReglesAbstraites.java`.
- L24 `public abstract class ReglesAbstraites implements Regles`
- L27 `record Semis(int derniere, boolean grenier) {}`
- L29 `private static final int MINIMUM_TABLIER = 10`
- L50 `abstract Semis semer(int[] cases, int origine, int graines)`
- L53 `boolean cedeLesGraines(Position position, int origine)`
- L58 `public final List<Integer> coupsLegaux(Position position)`
- L71 `public final Position jouerCoup(Position position, int origine)`
- L93 `public boolean estFinie(Position position)`
- L104 `public int[] scoresFinaux(Position position)`
- L114 `public int vainqueur(Position position)`
## ReglesSimplifiees
Source — `songo-jeu/src/main/java/songo/regles/ReglesSimplifiees.java`.
- L20 `public final class ReglesSimplifiees extends ReglesAbstraites`
- L22 `public ReglesSimplifiees(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- L27 `Semis semer(int[] cases, int origine, int graines)`
## ReglesSongo
Source — `songo-jeu/src/main/java/songo/regles/ReglesSongo.java`.
- L22 `public final class ReglesSongo extends ReglesAbstraites`
- L24 `public ReglesSongo(int scoreVictoire, int limiteSansCapture)`
- L28 `public ReglesSongo(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts)`
- L38 `boolean cedeLesGraines(Position position, int origine)`
- L44 `Semis semer(int[] cases, int origine, int graines)`
## PanneauSongo
Source — `songo-jeu/src/main/java/songo/vue/PanneauSongo.java`.
- L33 `public final class PanneauSongo extends JPanel implements SaisieParClic`
- L35 `private static final long serialVersionUID = 1L`
- L36 `private static final int FERMETURE = -1`
- L39 `private final JButton[] boutons = new JButton[TOTAL_CASES]`
- L44 `public PanneauSongo()`
- L66 `JButton bouton(int numeroCase)`
- L70 `void montrer(Position position)`
- L85 `void ecrire(String texte)`
- L90 `void fermer()`
- L96 `public int attendreClic(List<Integer> permises)`
- L109 `private void desactiver()`
## SaisieParClic
Source — `songo-jeu/src/main/java/songo/vue/SaisieParClic.java`.
- L18 `public interface SaisieParClic`
- L20 `int attendreClic(List<Integer> permises)`
## Vue
Source — `songo-jeu/src/main/java/songo/vue/Vue.java`.
- L18 `public interface Vue`
- L19 `void afficher(Position position)`
- L21 `void demander(String texte)`
- L23 `void message(String texte)`
## VueConsole
Source — `songo-jeu/src/main/java/songo/vue/VueConsole.java`.
- L21 `public final class VueConsole implements Vue`
- L25 `public VueConsole(PrintStream sortie)`
- L30 `public void afficher(Position position)`
- L45 `public void demander(String texte)`
- L51 `public void message(String texte)`
## VueGraphique
Source — `songo-jeu/src/main/java/songo/vue/VueGraphique.java`.
- L23 `public final class VueGraphique implements Vue`
- L25 `private static final int PAUSE_MILLISECONDES = 600`
- L30 `public VueGraphique()`
- L50 `public SaisieParClic saisie()`
- L55 `public void afficher(Position position)`
- L66 `public void demander(String texte)`
- L71 `public void message(String texte)`
- L75 `public void attendreFermeture()`
## ServiceParties
Source — `songo-web/src/main/java/songoweb/ServiceParties.java`.
- L34 `public class ServiceParties`
- L37 `private static final int MAXIMUM_PARTIES = 500`
- L46 `public record Demande(`
- L53 `public record Etat(`
- L64 `private static final class Session`
- L80 `public Etat creer(Demande demande)`
- L96 `public Etat jouer(String id, int numeroCase)`
- L110 `public Etat jouerOrdinateur(String id)`
- L123 `private Session session(String id)`
- L131 `private Etat etat(String id, Session session)`
## SongoWeb
Source — `songo-web/src/main/java/songoweb/SongoWeb.java`.
- L32 `public class SongoWeb implements WebMvcConfigurer`
- L34 `public static void main(String[] arguments)`
- L41 `public void addViewControllers(ViewControllerRegistry registre)`
- L52 `static class Controleur`
# Conclusion
Cet inventaire ne remplace pas Javadoc et ne décrit pas toutes les déclarations multilignes.
