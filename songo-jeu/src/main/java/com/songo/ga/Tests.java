package com.songo.ga;

import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.regles.ReglesSongo;
import java.util.List;
import java.util.Random;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Autotest de l’option --test : captures, 7e case, solidarité, fin de partie et conservation des 70 graines sur 5000 parties aléatoires.
 *
 * <p><b>Fonctionnalités détaillées</b> — Autotest de l'option --test.
 * <ul>
 *   <li>Vérifie la capture en chaîne, la première case protégée, le grand chelem et le grenier</li>
 *   <li>Vérifie la 7e case, la solidarité, la fin de partie et la nulle</li>
 *   <li>Joue 5000 parties aléatoires et contrôle la conservation des 70 graines</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/Tests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class Tests {

    private static final Logger JOURNAL = LoggerFactory.getLogger(Tests.class);

    private Tests() {}

    private static void verifier(boolean condition, String nom) {
        JOURNAL.debug("Autotest : {} -> {}", nom, condition);
        if (!condition) {
            throw new AssertionError("Échec : " + nom);
        }
        System.out.println("OK  " + nom);
    }

    /** Position de test : paires {case, graines}, joueur 1 au trait. */
    private static Position poser(int[]... paires) {
        int[] cases = new int[Position.TOTAL_CASES];
        for (int[] paire : paires) {
            cases[paire[0]] = paire[1];
        }
        return new Position(cases, new int[2], 0, 0);
    }

    private static int[] paire(int numeroCase, int graines) {
        return new int[] { numeroCase, graines };
    }

    static void lancer() {
        JOURNAL.debug("Lancement de l’autotest");
        Regles moteur = new ReglesSongo(40, 200);
        Position resultat = moteur.jouerCoup(
            poser(paire(6, 3), paire(7, 3), paire(8, 2), paire(9, 1), paire(12, 5)),
            6
        );
        verifier(resultat.score(0) == 9, "capture en chaîne 2 + 3 + 4");

        resultat = moteur.jouerCoup(poser(paire(5, 2), paire(7, 2), paire(9, 5)), 5);
        verifier(resultat.score(0) == 0, "première case adverse protégée");

        resultat = moteur.jouerCoup(poser(paire(5, 3), paire(7, 1), paire(8, 1)), 5);
        verifier(resultat.score(0) == 0 && resultat.grainesDe(1) == 4, "grand chelem annulé");

        resultat = moteur.jouerCoup(poser(paire(2, 14), paire(10, 1)), 2);
        verifier(resultat.score(0) == 1 && resultat.graines(2) == 0, "grenier : une graine prise");

        verifier(
            !moteur.coupsLegaux(poser(paire(0, 5), paire(6, 1), paire(9, 5))).contains(6),
            "7e case restreinte"
        );
        verifier(
            moteur.coupsLegaux(poser(paire(6, 1), paire(9, 5))).contains(6),
            "7e case permise si forcée"
        );
        verifier(
            moteur.coupsLegaux(poser(paire(0, 2), paire(5, 9))).equals(List.of(5)),
            "solidarité"
        );

        resultat = moteur.jouerCoup(poser(paire(6, 2), paire(9, 5)), 6);
        verifier(
            resultat.score(1) == 2 && resultat.graines(7) == 0,
            "7e case forcée : graines à l'adversaire"
        );
        verifier(
            !moteur.coupsLegaux(poser(paire(0, 5), paire(6, 2), paire(7, 1))).contains(6),
            "7e case : 2 graines interdites"
        );
        verifier(
            moteur.coupsLegaux(poser(paire(6, 1))).equals(List.of(6)),
            "solidarité par la 7e case"
        );
        verifier(moteur.estFinie(poser(paire(0, 5), paire(7, 4))), "fin sous 10 graines");
        verifier(
            moteur.vainqueur(
                new Position(new int[Position.TOTAL_CASES], new int[] { 39, 31 }, 0, 0)
            ) == -1,
            "nulle si personne n'atteint l'objectif"
        );

        Random hasard = new Random(1);
        for (int partie = 0; partie < 5000; partie++) {
            Position position = Position.initiale(partie % 2);
            while (!moteur.estFinie(position)) {
                List<Integer> legaux = moteur.coupsLegaux(position);
                position = moteur.jouerCoup(position, legaux.get(hasard.nextInt(legaux.size())));
                int somme =
                    position.score(0) +
                    position.score(1) +
                    position.grainesDe(0) +
                    position.grainesDe(1);
                if (somme != Position.TOTAL_CASES * Position.GRAINES_DEPART) {
                    throw new AssertionError("Graines non conservées");
                }
            }
        }
        System.out.println("OK  5000 parties aléatoires, 70 graines conservées");
    }
}
