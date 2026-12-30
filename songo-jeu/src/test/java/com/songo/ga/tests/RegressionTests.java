package com.songo.ga.tests;

import static com.songo.ga.tests.Verification.egal;

import com.songo.ga.joueur.Joueur;
import com.songo.ga.joueur.JoueurOrdinateur;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.regles.ReglesSongo;
import com.songo.ga.vue.VueConsole;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Empreintes de référence des parties et des choix de l’ordinateur.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests de régression.
 * <ul>
 *   <li>Empreintes de référence des parties et des choix de l'ordinateur</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/tests/RegressionTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class RegressionTests {

    @TestFactory
    List<DynamicTest> empreintes() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    private static final long EMPREINTE_PARTIES = 6940791733771511656L;
    private static final long EMPREINTE_ORDINATEUR = -9005999485050753265L;

    public static void lancer(Verification verification) {
        Regles moteur = new ReglesSongo(40, 200);
        verification.cas("2000 parties de référence", () -> {
            Random hasard = new Random(2026);
            long empreinte = 0;
            for (int partie = 0; partie < 2000; partie++) {
                Position position = Position.initiale(partie % 2);
                while (!moteur.estFinie(position)) {
                    List<Integer> coups = moteur.coupsLegaux(position);
                    position = moteur.jouerCoup(position, coups.get(hasard.nextInt(coups.size())));
                    empreinte =
                        31 * empreinte +
                        coups.hashCode() +
                        Arrays.hashCode(position.cases()) +
                        7L * Arrays.hashCode(position.scores());
                }
                empreinte = 31 * empreinte + Arrays.hashCode(moteur.scoresFinaux(position));
            }
            egal(EMPREINTE_PARTIES, empreinte);
        });
        verification.cas("choix de l'ordinateur", () -> {
            Joueur ordinateur = new JoueurOrdinateur(
                moteur,
                4,
                new VueConsole(new PrintStream(OutputStream.nullOutputStream()))
            );
            long empreinte = 0;
            for (int partie = 0; partie < 6; partie++) {
                Position position = Position.initiale(partie % 2);
                Random hasard = new Random(partie);
                for (int tour = 0; !moteur.estFinie(position); tour++) {
                    List<Integer> coups = moteur.coupsLegaux(position);
                    int choix = ordinateur.choisir(position);
                    empreinte = 31 * empreinte + choix;
                    position = moteur.jouerCoup(
                        position,
                        tour % 3 == 0 ? coups.get(hasard.nextInt(coups.size())) : choix
                    );
                }
            }
            egal(EMPREINTE_ORDINATEUR, empreinte);
        });
    }
}
