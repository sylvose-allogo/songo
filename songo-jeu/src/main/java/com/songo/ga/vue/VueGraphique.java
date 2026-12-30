package com.songo.ga.vue;

import com.songo.ga.modele.Position;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.CountDownLatch;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Fenêtre Swing ; la partie tourne hors du fil graphique et attend la fermeture.
 *
 * <p><b>Fonctionnalités détaillées</b> — Fenêtre Swing.
 * <ul>
 *   <li>Crée la fenêtre du jeu</li>
 *   <li>Pause de 600 ms pour suivre les coups de l'ordinateur</li>
 *   <li>Attend la fermeture à la fin de la partie</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/vue/VueGraphique.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class VueGraphique implements Vue {

    private static final Logger JOURNAL = LoggerFactory.getLogger(VueGraphique.class);

    private static final int PAUSE_MILLISECONDES = 600;

    private final PanneauSongo panneau = new PanneauSongo();
    private final CountDownLatch fermee = new CountDownLatch(1);

    public VueGraphique() {
        JOURNAL.debug("Ouverture de la fenêtre");
        SwingUtilities.invokeLater(() -> {
            JFrame fenetre = new JFrame("Songo");
            fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            fenetre.addWindowListener(
                new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent evenement) {
                        panneau.fermer();
                        fermee.countDown();
                    }
                }
            );
            fenetre.setContentPane(panneau);
            fenetre.setSize(720, 280);
            fenetre.setLocationRelativeTo(null);
            fenetre.setVisible(true);
        });
    }

    public SaisieParClic saisie() {
        return panneau;
    }

    @Override
    public void afficher(Position position) {
        JOURNAL.debug("Affichage du plateau");
        SwingUtilities.invokeLater(() -> panneau.montrer(position));
        // Laisse voir les coups de l'ordinateur.
        try {
            Thread.sleep(PAUSE_MILLISECONDES);
        } catch (InterruptedException erreur) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void demander(String texte) {
        message(texte);
    }

    @Override
    public void message(String texte) {
        JOURNAL.debug("Message : {}", texte);
        SwingUtilities.invokeLater(() -> panneau.ecrire(texte));
    }

    public void attendreFermeture() {
        JOURNAL.debug("Attente de la fermeture");
        try {
            fermee.await();
        } catch (InterruptedException erreur) {
            Thread.currentThread().interrupt();
        }
    }
}
