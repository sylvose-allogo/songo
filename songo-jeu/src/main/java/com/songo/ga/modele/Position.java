package com.songo.ga.modele;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * État immuable : 14 cases, scores, joueur au trait et coups sans capture.
 *
 * <p><b>Fonctionnalités détaillées</b> — État immuable du jeu.
 * <ul>
 *   <li>14 cases, 2 scores, joueur au trait et coups sans capture</li>
 *   <li>Position initiale à 5 graines par case</li>
 *   <li>Copies défensives des tableaux</li>
 *   <li>Total des graines d'un camp</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/modele/Position.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class Position {

    public static final int COTE = 7;
    public static final int TOTAL_CASES = 2 * COTE;
    public static final int GRAINES_DEPART = 5;

    private final int[] cases;
    private final int[] scores;
    private final int joueur;
    private final int coupsSansCapture;

    public Position(int[] cases, int[] scores, int joueur, int coupsSansCapture) {
        this.cases = cases.clone();
        this.scores = scores.clone();
        this.joueur = joueur;
        this.coupsSansCapture = coupsSansCapture;
    }

    public static Position initiale(int joueur) {
        int[] cases = new int[TOTAL_CASES];
        Arrays.fill(cases, GRAINES_DEPART);
        return new Position(cases, new int[2], joueur, 0);
    }

    public int graines(int numeroCase) {
        return cases[numeroCase];
    }

    public int[] cases() {
        return cases.clone();
    }

    public int[] scores() {
        return scores.clone();
    }

    public int score(int qui) {
        return scores[qui];
    }

    public int joueur() {
        return joueur;
    }

    public int coupsSansCapture() {
        return coupsSansCapture;
    }

    public int grainesDe(int qui) {
        return IntStream.range(qui * COTE, (qui + 1) * COTE)
            .map(c -> cases[c])
            .sum();
    }
}
