package com.songo.ga.vue;

import static com.songo.ga.tests.Outils.paire;
import static com.songo.ga.tests.Outils.poser;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.songo.ga.joueur.JoueurGlouton;
import com.songo.ga.joueur.JoueurGraphique;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.FiltreSeptiemeStricte;
import com.songo.ga.regles.Regles;
import com.songo.ga.regles.ReglesSimplifiees;
import com.songo.ga.regles.ReglesSongo;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;

/**
 * Variante simple, 7e case stricte, glouton et clics Swing.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests des extensions.
 * <ul>
 *   <li>Variante simple, 7e case stricte, ordinateur glouton et clics Swing</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/vue/ExtensionsTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
class ExtensionsTests {

    private final Regles songo = new ReglesSongo(40, 200);
    private final Regles simple = new ReglesSimplifiees(40, 200, List.of());

    private final Vue muette = new Vue() {
        @Override
        public void afficher(Position position) {}

        @Override
        public void demander(String texte) {}

        @Override
        public void message(String texte) {}
    };

    @Test
    void varianteSimpleSansInterditNiGrenier() {
        assertTrue(simple.coupsLegaux(poser(paire(0, 5), paire(6, 1), paire(9, 5))).contains(6));
        Position position = simple.jouerCoup(poser(paire(2, 16), paire(13, 5)), 2);
        assertEquals(0, position.graines(2));
        assertEquals(2, position.graines(5));
        assertEquals(1, position.graines(6));
    }

    @Test
    void varianteSimpleConserveLesGraines() {
        Random hasard = new Random(3);
        for (int partie = 0; partie < 500; partie++) {
            Position position = Position.initiale(partie % 2);
            while (!simple.estFinie(position)) {
                List<Integer> coups = simple.coupsLegaux(position);
                position = simple.jouerCoup(position, coups.get(hasard.nextInt(coups.size())));
                assertEquals(
                    70,
                    position.score(0) +
                        position.score(1) +
                        position.grainesDe(0) +
                        position.grainesDe(1)
                );
            }
        }
    }

    @Test
    void septiemeStricte() {
        Regles stricte = new ReglesSongo(40, 200, List.of(new FiltreSeptiemeStricte(songo)));
        assertFalse(stricte.coupsLegaux(poser(paire(0, 5), paire(6, 7), paire(9, 5))).contains(6));
        assertTrue(stricte.coupsLegaux(poser(paire(0, 5), paire(6, 8), paire(9, 5))).contains(6));
        assertTrue(
            stricte
                .coupsLegaux(poser(paire(0, 5), paire(6, 3), paire(9, 1), paire(12, 5)))
                .contains(6)
        );
        assertEquals(List.of(6), stricte.coupsLegaux(poser(paire(6, 5), paire(9, 5))));
    }

    @Test
    void gloutonPrendLaCapture() {
        Position position = poser(paire(0, 2), paire(6, 3), paire(9, 1), paire(12, 5));
        assertEquals(6, new JoueurGlouton(songo, muette).choisir(position));
    }

    @Test
    void joueurGraphiqueAttendLeClic() throws Exception {
        PanneauSongo panneau = new PanneauSongo();
        Position position = Position.initiale(0);
        SwingUtilities.invokeAndWait(() -> panneau.montrer(position));
        CompletableFuture<Integer> choix = CompletableFuture.supplyAsync(() ->
            new JoueurGraphique(songo, panneau).choisir(position)
        );
        for (int essai = 0; essai < 200 && !panneau.bouton(2).isEnabled(); essai++) {
            Thread.sleep(10);
        }
        assertFalse(choix.isDone());
        assertFalse(panneau.bouton(9).isEnabled());
        SwingUtilities.invokeAndWait(() -> panneau.bouton(2).doClick(0));
        assertEquals(2, choix.get(2, TimeUnit.SECONDS));
        assertFalse(panneau.bouton(2).isEnabled());
    }

    @Test
    void fermetureVautAbandon() {
        PanneauSongo panneau = new PanneauSongo();
        panneau.fermer();
        assertEquals(-1, new JoueurGraphique(songo, panneau).choisir(Position.initiale(0)));
    }
}
