package songo;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import songo.tests.Verification;

import java.util.List;

import static songo.tests.Verification.egal;

/**
 * Valeurs par défaut, toutes les options et options refusées.
 *
 * <p>Fichier : songo-jeu/src/test/java/songo/OptionsTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class OptionsTests {

    @TestFactory
    List<DynamicTest> ligneDeCommande() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    public static void lancer(Verification verification) {
        verification.cas("valeurs par défaut", () ->
            egal(
                new Options(1, 6, 0, 200, 40, false, false, false, false, false, false),
                Options.lire(new String[0])
            )
        );
        verification.cas("toutes les options", () ->
            egal(
                new Options(-1, 10, 1, 10000, 70, true, true, true, true, true, true),
                Options.lire(new String[] {
                    "--ia=0",
                    "--profondeur=10",
                    "--commence=2",
                    "--limite=10000",
                    "--victoire=70",
                    "--aide",
                    "--test",
                    "--interface=graphique",
                    "--variante=simple",
                    "--ordinateur=glouton",
                    "--septieme-stricte",
                })
            )
        );
        for (String mauvaise : new String[] {
            "--ia=3",
            "--profondeur=0",
            "--commence=0",
            "--limite=10001",
            "--victoire=35",
            "--victoire",
            "--ia=x",
            "--inconnue",
            "--interface=web",
            "--variante",
            "--ordinateur=x",
        }) {
            verification.cas("option refusée " + mauvaise, () -> {
                try {
                    Options.lire(new String[] { mauvaise });
                    throw new AssertionError("acceptée");
                } catch (IllegalArgumentException attendue) {
                    egal(mauvaise, attendue.getMessage());
                }
            });
        }
    }
}
