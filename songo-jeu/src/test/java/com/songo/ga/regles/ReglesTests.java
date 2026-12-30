package com.songo.ga.regles;

import static com.songo.ga.tests.Outils.paire;
import static com.songo.ga.tests.Outils.poser;
import static com.songo.ga.tests.Verification.egal;
import static com.songo.ga.tests.Verification.vrai;

import com.songo.ga.modele.Position;
import com.songo.ga.tests.Verification;
import java.util.List;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Tests unitaires des captures, des filtres et du moteur.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests des règles.
 * <ul>
 *   <li>Captures, filtres et moteur de jeu</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/regles/ReglesTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class ReglesTests {

    @TestFactory
    List<DynamicTest> moteurDeJeu() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    public static void lancer(Verification verification) {
        captures(verification);
        filtres(verification);
        moteur(verification);
    }

    private static int prise(int derniere, int adversaire, boolean grenier, int[]... paires) {
        return new RegleCapture().capturer(poser(paires).cases(), derniere, adversaire, grenier);
    }

    private static void captures(Verification verification) {
        for (int n = 0; n <= 6; n++) {
            int graines = n;
            verification.cas("prise avec " + n + " graines", () ->
                egal(
                    graines >= 2 && graines <= 4 ? graines : 0,
                    prise(9, 1, false, paire(9, graines), paire(13, 1))
                )
            );
        }
        verification.cas("chaîne jusqu'à la première case", () ->
            egal(9, prise(9, 1, false, paire(7, 4), paire(8, 3), paire(9, 2), paire(12, 1)))
        );
        verification.cas("chaîne interrompue", () ->
            egal(2, prise(10, 1, false, paire(8, 3), paire(9, 5), paire(10, 2)))
        );
        verification.cas("camp du joueur 1 adverse", () ->
            egal(5, prise(1, 0, false, paire(0, 3), paire(1, 2), paire(13, 3), paire(5, 1)))
        );
        verification.cas("pas de prise chez soi", () ->
            egal(0, prise(5, 1, false, paire(5, 2), paire(9, 1)))
        );
        verification.cas("première case seule", () ->
            egal(0, prise(7, 1, false, paire(7, 3), paire(9, 5)))
        );
        verification.cas("fin de grand tour", () ->
            egal(1, prise(7, 1, true, paire(7, 3), paire(9, 5)))
        );
        verification.cas("grand chelem", () ->
            egal(0, prise(8, 1, false, paire(7, 2), paire(8, 2)))
        );
        verification.cas("la dernière case adverse évite le chelem", () ->
            egal(4, prise(8, 1, false, paire(7, 2), paire(8, 2), paire(13, 1)))
        );
    }

    private static void filtres(Verification verification) {
        verification.cas("7e case faible", () -> {
            vrai(FiltreSeptiemeCase.estFaible(poser(paire(6, 2)), 6));
            vrai(FiltreSeptiemeCase.estFaible(poser(paire(13, 1)), 13));
            vrai(!FiltreSeptiemeCase.estFaible(poser(paire(6, 3)), 6));
            vrai(!FiltreSeptiemeCase.estFaible(poser(paire(5, 1)), 5));
        });
        verification.cas("solidarité inactive", () ->
            egal(
                List.of(0, 5),
                new FiltreSolidarite().filtrer(
                    poser(paire(0, 1), paire(5, 9), paire(7, 1)),
                    List.of(0, 5)
                )
            )
        );
        verification.cas("solidarité : 7 graines suffisent", () ->
            egal(
                List.of(0, 1),
                new FiltreSolidarite().filtrer(
                    poser(paire(0, 13), paire(1, 12), paire(5, 3)),
                    List.of(0, 1, 5)
                )
            )
        );
        verification.cas("solidarité : maximum", () ->
            egal(
                List.of(5),
                new FiltreSolidarite().filtrer(poser(paire(3, 4), paire(5, 3)), List.of(3, 5))
            )
        );
        verification.cas("solidarité : grenier", () ->
            egal(
                List.of(0),
                new FiltreSolidarite().filtrer(poser(paire(0, 14), paire(5, 3)), List.of(0, 5))
            )
        );
    }

    private static void moteur(Verification verification) {
        Regles moteur = new ReglesSongo(40, 200);
        verification.cas("semis de 13 graines", () -> {
            Position position = moteur.jouerCoup(poser(paire(2, 13)), 2);
            egal(0, position.graines(2));
            egal(1, position.joueur());
        });
        verification.cas("grenier de 16 graines", () -> {
            Position position = moteur.jouerCoup(poser(paire(2, 16), paire(13, 5)), 2);
            egal(6, position.score(0));
            egal(0, position.graines(7));
            egal(1, position.graines(0));
            egal(0, position.graines(2));
        });
        verification.cas("compteur sans capture", () -> {
            egal(
                4,
                moteur.jouerCoup(poser(0, 0, 0, 3, paire(0, 2), paire(9, 5)), 0).coupsSansCapture()
            );
            egal(
                0,
                moteur
                    .jouerCoup(poser(0, 0, 0, 3, paire(6, 3), paire(9, 1), paire(12, 5)), 6)
                    .coupsSansCapture()
            );
        });
        verification.cas("aucun coup sur case vide", () ->
            egal(List.of(8), moteur.coupsLegaux(poser(1, 0, 0, 0, paire(8, 3), paire(0, 1))))
        );
        verification.cas("fin : objectif exact", () -> {
            vrai(moteur.estFinie(poser(0, 40, 0, 0, paire(0, 5), paire(7, 5))));
            vrai(moteur.estFinie(poser(0, 0, 40, 0, paire(0, 5), paire(7, 5))));
            vrai(!moteur.estFinie(poser(0, 39, 0, 0, paire(0, 5), paire(7, 5))));
        });
        verification.cas("fin : 10 graines", () -> {
            vrai(!moteur.estFinie(poser(paire(0, 5), paire(7, 5))));
            vrai(moteur.estFinie(poser(paire(0, 5), paire(7, 4))));
        });
        verification.cas("fin : limite et blocage", () -> {
            vrai(moteur.estFinie(poser(0, 0, 0, 200, paire(0, 5), paire(7, 5))));
            vrai(moteur.estFinie(poser(paire(7, 12))));
        });
        verification.cas("scores finaux", () -> {
            egal(
                "[35, 25]",
                java.util.Arrays.toString(
                    moteur.scoresFinaux(poser(0, 30, 20, 0, paire(0, 5), paire(7, 5)))
                )
            );
            egal(
                "[40, 20]",
                java.util.Arrays.toString(
                    moteur.scoresFinaux(poser(0, 40, 20, 0, paire(0, 5), paire(7, 5)))
                )
            );
            egal(
                "[20, 40]",
                java.util.Arrays.toString(
                    moteur.scoresFinaux(poser(0, 20, 40, 0, paire(0, 5), paire(7, 5)))
                )
            );
        });
        verification.cas("vainqueur", () -> {
            egal(0, moteur.vainqueur(poser(0, 40, 30, 0)));
            egal(1, moteur.vainqueur(poser(0, 30, 40, 0)));
            egal(-1, moteur.vainqueur(poser(0, 39, 31, 0)));
            Regles courte = new ReglesSongo(36, 200);
            egal(-1, courte.vainqueur(poser(0, 36, 36, 0)));
        });
    }
}
