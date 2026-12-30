package com.songo.ga.tests;

import com.songo.ga.modele.Position;

/**
 * Construction de positions de test.
 *
 * <p><b>Fonctionnalités détaillées</b> — Outils de test.
 * <ul>
 *   <li>Construit des positions de test</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/tests/Outils.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class Outils {

    private Outils() {}

    /** Paires {case, graines} ; joueur au trait, scores et compteur au choix. */
    public static Position poser(int joueur, int score0, int score1, int coups, int[]... paires) {
        int[] cases = new int[Position.TOTAL_CASES];
        for (int[] paire : paires) {
            cases[paire[0]] = paire[1];
        }
        return new Position(cases, new int[] { score0, score1 }, joueur, coups);
    }

    public static Position poser(int[]... paires) {
        return poser(0, 0, 0, 0, paires);
    }

    public static int[] paire(int numeroCase, int graines) {
        return new int[] { numeroCase, graines };
    }
}
