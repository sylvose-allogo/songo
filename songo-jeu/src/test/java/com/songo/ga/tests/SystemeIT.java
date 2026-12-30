package com.songo.ga.tests;

import static com.songo.ga.tests.Verification.egal;
import static com.songo.ga.tests.Verification.vrai;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Tests système et d’usabilité sur le jar exécutable.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests système et d'usabilité.
 * <ul>
 *   <li>Exécute le jar songo-exec.jar avec ses options</li>
 *   <li>Vérifie les messages présentés à l'utilisateur</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/tests/SystemeIT.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class SystemeIT {

    @TestFactory
    List<DynamicTest> systeme() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    @TestFactory
    List<DynamicTest> usabilite() {
        Verification verification = new Verification();
        lancerUsabilite(verification);
        return verification.essais();
    }

    private record Resultat(int code, String sortie) {}

    private static Resultat executer(String saisies, String... options)
        throws IOException, InterruptedException
    {
        List<String> commande = new ArrayList<>(
            List.of(
                System.getProperty("java.home") + "/bin/java",
                "-Dstdout.encoding=UTF-8",
                "-Dfile.encoding=UTF-8",
                // Les tests système ne créent pas de fichier journal.
                "-Dlogging.file.name=",
                "-jar",
                System.getProperty("songo.jar", "target/songo-exec.jar")
            )
        );
        commande.addAll(List.of(options));
        Process programme = new ProcessBuilder(commande).redirectErrorStream(true).start();
        programme.getOutputStream().write(saisies.getBytes(StandardCharsets.UTF_8));
        programme.getOutputStream().close();
        String sortie = new String(
            programme.getInputStream().readAllBytes(),
            StandardCharsets.UTF_8
        );
        return new Resultat(programme.waitFor(), sortie);
    }

    public static void lancer(Verification verification) {
        verification.cas("partie complète jusqu'au résultat", () -> {
            Resultat resultat = executer("1\n", "--ia=0", "--limite=1");
            egal(0, resultat.code());
            vrai(resultat.sortie().contains("J1 = 35, J2 = 35. Partie nulle."));
        });
        verification.cas("contre l'ordinateur", () ->
            vrai(executer("1\nq\n", "--profondeur=2").sortie().contains("L'ordinateur (J2) joue"))
        );
        verification.cas("autotest", () -> {
            Resultat resultat = executer("", "--test");
            egal(0, resultat.code());
            vrai(resultat.sortie().contains("70 graines conservées"));
        });
        verification.cas("variante, ordinateur et restriction au choix", () -> {
            Resultat resultat = executer(
                "1\nq\n",
                "--variante=simple",
                "--ordinateur=glouton",
                "--septieme-stricte"
            );
            egal(0, resultat.code());
            vrai(resultat.sortie().contains("L'ordinateur (J2) joue"));
        });
        verification.cas("code d'erreur", () -> egal(1, executer("", "--ia=9").code()));
    }

    /** Critères d'usabilité vérifiables automatiquement. */
    public static void lancerUsabilite(Verification verification) {
        verification.cas("l'aide cite toutes les options", () -> {
            String aide = executer("", "--aide").sortie();
            for (String option : new String[] {
                "--aide",
                "--ia",
                "--profondeur",
                "--commence",
                "--limite",
                "--victoire",
                "--test",
                "--interface",
                "--variante",
                "--ordinateur",
                "--septieme-stricte",
                "q pour quitter",
            }) {
                vrai(aide.contains(option));
            }
        });
        verification.cas("erreur explicite suivie de l'aide", () -> {
            String sortie = executer("", "--profondeur=abc").sortie();
            vrai(sortie.contains("Option invalide : --profondeur=abc"));
            vrai(sortie.contains("--profondeur=N"));
        });
        verification.cas("saisie invalide : message et nouvelle demande", () -> {
            String sortie = executer("9\nabc\n\nq\n", "--ia=0").sortie();
            egal(4, sortie.split("Coup non autorisé.", -1).length);
            egal(5, sortie.split("Joueur 1, case", -1).length);
        });
        verification.cas("invite : coups permis et sortie", () ->
            vrai(
                executer("q\n", "--ia=0")
                    .sortie()
                    .contains("Joueur 1, case [1, 2, 3, 4, 5, 6, 7] (q = quitter)")
            )
        );
        verification.cas("saisie tolérante", () ->
            vrai(executer("  Q  \n", "--ia=0").sortie().contains("Partie abandonnée."))
        );
    }
}
