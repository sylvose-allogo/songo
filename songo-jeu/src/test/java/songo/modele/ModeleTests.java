package songo.modele;

import static songo.tests.Verification.egal;

import java.util.List;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import songo.tests.Verification;

/**
 * Position initiale et immuabilité.
 *
 * <p>Fichier : songo-jeu/src/test/java/songo/modele/ModeleTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class ModeleTests {

    @TestFactory
    List<DynamicTest> etat() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    public static void lancer(Verification verification) {
        verification.cas("position initiale", () -> {
            Position position = Position.initiale(1);
            egal(35, position.grainesDe(0));
            egal(35, position.grainesDe(1));
            egal(1, position.joueur());
            egal(0, position.coupsSansCapture());
        });
        verification.cas("immuabilité", () -> {
            int[] cases = new int[Position.TOTAL_CASES];
            int[] scores = new int[2];
            Position position = new Position(cases, scores, 0, 0);
            cases[0] = 9;
            scores[0] = 9;
            position.cases()[1] = 9;
            position.scores()[1] = 9;
            egal(0, position.grainesDe(0));
            egal(0, position.score(0) + position.score(1));
        });
    }
}
