package songo;

/**
 * Valeurs immuables de la ligne de commande : lit, contrôle les bornes et refuse toute option inconnue. Les joueurs sont numérotés 0 et 1 en interne.
 *
 * <p><b>Rôle :</b> traduire les arguments du programme en réglages typés, que
 * {@code SongoRunner} utilise pour assembler les règles, les joueurs et la vue.
 *
 * <p><b>But :</b> concentrer la lecture et le contrôle des arguments en un seul
 * endroit, pour que le reste du jeu ne reçoive que des valeurs valides.
 *
 * <p><b>Fonctionnalités :</b>
 * <ul>
 *   <li>valeurs par défaut ({@link #parDefaut()}) ;</li>
 *   <li>lecture de la ligne de commande ({@link #lire(String[])}) ;</li>
 *   <li>contrôle des bornes et des choix, refus des options inconnues ;</li>
 *   <li>identification du camp tenu par l'ordinateur
 *       ({@link #estOrdinateur(int)}, {@link #avecOrdinateur()}).</li>
 * </ul>
 *
 * <p>Si une option est répétée, la dernière l'emporte. Les bornes sont contrôlées
 * par {@code lire}, pas par le constructeur canonique.
 *
 * <pre>
 * Options : java -jar songo-jeu/target/songo-exec.jar [options]
 * --aide                            affiche l’aide
 * --ia=0|1|2                        joueur tenu par l’ordinateur (0 = aucun, défaut 2)
 * --profondeur=N                    force de l’ordinateur, 1 à 10 (défaut 6)
 * --commence=1|2                    joueur qui commence (défaut 1)
 * --limite=N                        fin après N coups sans capture, 1 à 10000 (défaut 200)
 * --victoire=N                      graines pour gagner, 36 à 70 (défaut 40)
 * --test                            vérifie les règles puis quitte
 * --interface=console|graphique     affichage (défaut console)
 * --variante=songo|simple           règles (défaut songo)
 * --ordinateur=alphabeta|glouton    type d’ordinateur (défaut alphabeta)
 * --septieme-stricte                7e case : 8 graines, capture ou contrainte
 * En jeu : case 1 à 7, ou q pour quitter.
 * Web : java -jar songo-web/target/songo-web.jar (http://127.0.0.1:8080)
 * </pre>
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/Options.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 *
 * @param ia              joueur tenu par l'ordinateur : 0, 1, ou -1 si aucun
 * @param profondeur      profondeur de recherche alpha-bêta, 1 à 10
 * @param premier         joueur qui commence : 0 ou 1
 * @param limite          nombre de coups sans capture avant la fin, 1 à 10000
 * @param victoire        nombre de graines à prendre pour gagner, 36 à 70
 * @param aide            afficher l'aide
 * @param test            vérifier les règles puis quitter
 * @param graphique       interface graphique au lieu de la console
 * @param simple          règles simplifiées au lieu du Songo
 * @param glouton         ordinateur glouton au lieu d'alpha-bêta
 * @param septiemeStricte règle stricte de la 7e case
 */
record Options(
    int ia,
    int profondeur,
    int premier,
    int limite,
    int victoire,
    boolean aide,
    boolean test,
    boolean graphique,
    boolean simple,
    boolean glouton,
    boolean septiemeStricte
) {
    /** Réglages obtenus sans aucun argument. */
    static Options parDefaut() {
        return lire(new String[0]);
    }

    /** Vrai si l'un des deux camps est tenu par l'ordinateur. */
    boolean avecOrdinateur() {
        return ia >= 0;
    }

    /**
     * Vrai si le camp indiqué est tenu par l'ordinateur.
     *
     * @param joueur numéro interne, 0 ou 1
     * @throws IllegalArgumentException pour tout autre numéro
     */
    boolean estOrdinateur(int joueur) {
        if (joueur != 0 && joueur != 1) {
            throw new IllegalArgumentException("Joueur inconnu : " + joueur);
        }
        return joueur == ia;
    }

    /**
     * Lit la ligne de commande en partant des valeurs par défaut.
     *
     * @param arguments arguments reçus par le programme
     * @return les réglages de la partie
     * @throws IllegalArgumentException si un argument est inconnu ou invalide ;
     *         le message est l'argument fautif
     */
    static Options lire(String[] arguments) {
        int ia = 2;
        int profondeur = 6;
        int premier = 1;
        int limite = 200;
        int victoire = 40;
        boolean aide = false;
        boolean test = false;
        boolean graphique = false;
        boolean simple = false;
        boolean glouton = false;
        boolean septiemeStricte = false;
        for (String argument : arguments) {
            String[] parties = argument.split("=", 2);
            switch (parties[0]) {
                case "--aide" -> aide = true;
                case "--test" -> test = true;
                case "--septieme-stricte" -> septiemeStricte = true;
                case "--ia" -> ia = valeur(argument, parties, 0, 2);
                case "--profondeur" -> profondeur = valeur(argument, parties, 1,10);
                case "--commence" -> premier = valeur(argument, parties, 1,2);
                case "--limite" -> limite = valeur(argument, parties, 1,10000);
                case "--victoire" -> victoire = valeur(argument, parties, 36,70);
                case "--interface" -> graphique = choix(argument, parties, "console", "graphique");
                case "--variante" -> simple = choix(argument, parties, "songo", "simple");
                case "--ordinateur" -> glouton = choix(argument, parties, "alphabeta", "glouton");
                default -> throw new IllegalArgumentException(argument);
            }
        }
        // En interne les joueurs sont numérotés 0 et 1 (-1 : pas d'ordinateur).
        return new Options(
            ia - 1,
            profondeur,
            premier - 1,
            limite,
            victoire,
            aide,
            test,
            graphique,
            simple,
            glouton,
            septiemeStricte
        );
    }

    /** Entier d'une option « --nom=N », compris entre les deux bornes incluses. */
    private static int valeur(String argument, String[] parties, int minimum, int maximum) {
        if (parties.length == 2 && parties[1].matches("\\d{1,5}")) {
            int nombre = Integer.parseInt(parties[1]);
            if (nombre >= minimum && nombre <= maximum) {
                return nombre;
            }
        }
        throw new IllegalArgumentException(argument);
    }

    /** Faux pour la valeur par défaut, vrai pour l'autre. */
    private static boolean choix(String argument, String[] parties, String defaut, String autre) {
        if (parties.length == 2 && (parties[1].equals(defaut) || parties[1].equals(autre))) {
            return parties[1].equals(autre);
        }
        throw new IllegalArgumentException(argument);
    }
}
