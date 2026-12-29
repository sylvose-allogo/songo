package songo.vue;

import static songo.modele.Position.COTE;

import java.io.PrintStream;
import songo.modele.Position;

/**
 * Dessine le plateau et les messages en mode texte.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/vue/VueConsole.java<br>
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

    private final PrintStream sortie;

    public VueConsole(PrintStream sortie) {
        this.sortie = sortie;
    }

    @Override
    public void afficher(Position position) {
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
        sortie.print(texte);
        sortie.flush();
    }

    @Override
    public void message(String texte) {
        sortie.println(texte);
    }
}
