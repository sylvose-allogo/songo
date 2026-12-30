package com.songo.ga.vue;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import java.io.PrintStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Dessine le plateau et les messages en mode texte.
 *
 * <p><b>Fonctionnalités détaillées</b> — Vue texte.
 * <ul>
 *   <li>Dessine le plateau avec la numérotation des cases</li>
 *   <li>Affiche les captures, les demandes et les messages</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/vue/VueConsole.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class VueConsole implements Vue {

    private static final Logger JOURNAL = LoggerFactory.getLogger(VueConsole.class);

    private final PrintStream sortie;

    public VueConsole(PrintStream sortie) {
        this.sortie = sortie;
    }

    @Override
    public void afficher(Position position) {
        JOURNAL.debug("Affichage du plateau");
        StringBuilder haut = new StringBuilder("  J2 |");
        StringBuilder bas = new StringBuilder("  J1 |");
        for (int i = 0; i < COTE; i++) {
            haut.append(String.format(" %2d |", position.graines(COTE + i)));
            bas.append(String.format(" %2d |", position.graines(COTE - 1 - i)));
        }
        sortie.println("\n        1    2    3    4    5    6    7");
        sortie.println(haut);
        sortie.println(bas);
        sortie.println("        7    6    5    4    3    2    1");
        sortie.println("  Captures : J1 = " + position.score(0) + ", J2 = " + position.score(1));
    }

    @Override
    public void demander(String texte) {
        JOURNAL.debug("Question : {}", texte);
        sortie.print(texte);
        sortie.flush();
    }

    @Override
    public void message(String texte) {
        JOURNAL.debug("Message : {}", texte);
        sortie.println(texte);
    }
}
