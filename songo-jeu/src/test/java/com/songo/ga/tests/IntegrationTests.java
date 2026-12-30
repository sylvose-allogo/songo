package com.songo.ga.tests;

import static com.songo.ga.tests.Outils.paire;
import static com.songo.ga.tests.Outils.poser;
import static com.songo.ga.tests.Verification.egal;
import static com.songo.ga.tests.Verification.vrai;

import com.songo.ga.jeu.Partie;
import com.songo.ga.joueur.Joueur;
import com.songo.ga.joueur.JoueurHumain;
import com.songo.ga.joueur.JoueurOrdinateur;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.regles.ReglesSongo;
import com.songo.ga.vue.Vue;
import com.songo.ga.vue.VueConsole;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/**
 * Moteur, joueurs, partie et vue console assemblés.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests d'intégration.
 * <ul>
 *   <li>Moteur, joueurs, partie et vue console assemblés</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/tests/IntegrationTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class IntegrationTests {

    @TestFactory
    List<DynamicTest> assemblage() {
        Verification verification = new Verification();
        lancer(verification);
        return verification.essais();
    }

    private static final Regles MOTEUR = new ReglesSongo(40, 200);

    /** Joue une partie à partir d'une position et retourne l'affichage. */
    private static String derouler(Position depart, String saisies, int ia) {
        ByteArrayOutputStream tampon = new ByteArrayOutputStream();
        Vue affichage = new VueConsole(new PrintStream(tampon, true, StandardCharsets.UTF_8));
        Scanner entree = new Scanner(saisies);
        Joueur[] joueurs = new Joueur[2];
        for (int i = 0; i < 2; i++) {
            joueurs[i] =
                i == ia
                    ? new JoueurOrdinateur(MOTEUR, 3, affichage)
                    : new JoueurHumain(MOTEUR, entree, affichage);
        }
        new Partie(MOTEUR, joueurs, affichage).derouler(depart);
        return tampon.toString(StandardCharsets.UTF_8);
    }

    public static void lancer(Verification verification) {
        Position presque = poser(0, 38, 20, 0, paire(6, 3), paire(7, 1), paire(9, 1), paire(12, 6));
        verification.cas("victoire du joueur 1", () ->
            vrai(derouler(presque, "7\n", -1).contains("Victoire du joueur 1."))
        );
        verification.cas("victoire du joueur 2", () ->
            vrai(
                derouler(
                    poser(1, 20, 38, 0, paire(13, 3), paire(0, 1), paire(2, 1), paire(5, 6)),
                    "7\n",
                    -1
                ).contains("Victoire du joueur 2.")
            )
        );
        verification.cas("l'ordinateur saisit la victoire", () -> {
            String texte = derouler(presque, "", 0);
            vrai(texte.contains("L'ordinateur (J1) joue la case 7."));
            vrai(texte.contains("Victoire du joueur 1."));
        });
        verification.cas("l'ordinateur évite une défaite immédiate", () -> {
            Position position = poser(
                0,
                20,
                38,
                0,
                paire(0, 1),
                paire(3, 1),
                paire(5, 6),
                paire(13, 3),
                paire(9, 8)
            );
            int coup = new JoueurOrdinateur(
                MOTEUR,
                4,
                new VueConsole(new PrintStream(new ByteArrayOutputStream()))
            ).choisir(position);
            Position suite = MOTEUR.jouerCoup(position, coup);
            for (int riposte : MOTEUR.coupsLegaux(suite)) {
                egal(false, MOTEUR.jouerCoup(suite, riposte).score(1) >= 40);
            }
        });
        verification.cas("l'invite nomme le bon joueur", () -> {
            vrai(derouler(Position.initiale(0), "q\n", -1).contains("Joueur 1, case"));
            vrai(derouler(Position.initiale(1), "q\n", -1).contains("Joueur 2, case"));
        });
        verification.cas("abandon et fin de saisie", () -> {
            vrai(derouler(Position.initiale(0), "q\n", -1).contains("Partie abandonnée."));
            vrai(derouler(Position.initiale(0), "", -1).contains("Partie abandonnée."));
        });
    }
}
