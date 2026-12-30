package com.songo.ga.vue;

import static com.songo.ga.modele.Position.COTE;
import static com.songo.ga.modele.Position.TOTAL_CASES;

import com.songo.ga.modele.Position;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Plateau Swing : 14 boutons, scores, messages et file des clics.
 *
 * <p><b>Fonctionnalités détaillées</b> — Plateau Swing.
 * <ul>
 *   <li>14 boutons avec nombre de graines et info-bulle</li>
 *   <li>Scores, tour et messages</li>
 *   <li>File des clics et gestion de la fermeture</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/vue/PanneauSongo.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class PanneauSongo extends JPanel implements SaisieParClic {

    private static final Logger JOURNAL = LoggerFactory.getLogger(PanneauSongo.class);

    private static final long serialVersionUID = 1L;
    private static final int FERMETURE = -1;

    private final transient BlockingQueue<Integer> clics = new LinkedBlockingQueue<>();
    private final JButton[] boutons = new JButton[TOTAL_CASES];
    private final JLabel scores = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel message = new JLabel(" ", SwingConstants.CENTER);
    private volatile boolean ferme;

    public PanneauSongo() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JPanel plateau = new JPanel(new GridLayout(2, COTE, 6, 6));
        // Rangée J2 de gauche à droite, rangée J1 de droite à gauche.
        for (int i = 0; i < TOTAL_CASES; i++) {
            int numeroCase = i < COTE ? COTE + i : TOTAL_CASES - 1 - i;
            JButton bouton = new JButton();
            bouton.setFont(bouton.getFont().deriveFont(Font.BOLD, 22f));
            bouton.setEnabled(false);
            bouton.addActionListener(e -> {
                desactiver();
                clics.add(numeroCase);
            });
            boutons[numeroCase] = bouton;
            plateau.add(bouton);
        }
        add(scores, BorderLayout.NORTH);
        add(plateau, BorderLayout.CENTER);
        add(message, BorderLayout.SOUTH);
    }

    JButton bouton(int numeroCase) {
        return boutons[numeroCase];
    }

    void montrer(Position position) {
        JOURNAL.debug("Mise à jour du plateau");
        for (int c = 0; c < TOTAL_CASES; c++) {
            boutons[c].setText(String.valueOf(position.graines(c)));
            boutons[c].setToolTipText("J" + (c / COTE + 1) + ", case " + ((c % COTE) + 1));
        }
        scores.setText(
            "Captures : J1 (bas) = " +
                position.score(0) +
                "   J2 (haut) = " +
                position.score(1) +
                "   |   Au tour de J" +
                (position.joueur() + 1)
        );
    }

    void ecrire(String texte) {
        JOURNAL.debug("Texte affiché : {}", texte);
        message.setText(texte.strip());
    }

    /** Appelée à la fermeture : libère la partie en attente. */
    void fermer() {
        JOURNAL.debug("Fermeture du panneau");
        ferme = true;
        clics.add(FERMETURE);
    }

    @Override
    public int attendreClic(List<Integer> permises) {
        JOURNAL.debug("Cases cliquables : {}", permises);
        if (ferme) {
            return FERMETURE;
        }
        SwingUtilities.invokeLater(() -> permises.forEach(c -> boutons[c].setEnabled(true)));
        try {
            return clics.take();
        } catch (InterruptedException erreur) {
            Thread.currentThread().interrupt();
            return FERMETURE;
        }
    }

    private void desactiver() {
        for (JButton bouton : boutons) {
            bouton.setEnabled(false);
        }
    }
}
