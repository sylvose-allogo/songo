package songo.joueur;

import static songo.modele.Position.COTE;

import songo.modele.Position;
import songo.regles.Regles;
import songo.vue.Vue;

/**
 * Ordinateur débutant : choisit le meilleur gain immédiat.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/joueur/JoueurGlouton.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class JoueurGlouton implements Joueur {

    private final Regles moteur;
    private final Vue affichage;

    public JoueurGlouton(Regles moteur, Vue affichage) {
        this.moteur = moteur;
        this.affichage = affichage;
    }

    @Override
    public int choisir(Position position) {
        int moi = position.joueur();
        int meilleur = ABANDON;
        int gainMax = Integer.MIN_VALUE;
        for (int c : moteur.coupsLegaux(position)) {
            Position suite = moteur.jouerCoup(position, c);
            int gain =
                suite.score(moi) -
                position.score(moi) -
                (suite.score(1 - moi) - position.score(1 - moi));
            if (gain > gainMax) {
                gainMax = gain;
                meilleur = c;
            }
        }
        affichage.message(
            "L'ordinateur (J" + (moi + 1) + ") joue la case " + ((meilleur % COTE) + 1) + "."
        );
        return meilleur;
    }
}
