package songo.joueur;

import songo.modele.Position;
import songo.regles.Regles;
import songo.vue.SaisieParClic;

/**
 * Joueur Swing : attend le clic sur une case permise.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/joueur/JoueurGraphique.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class JoueurGraphique implements Joueur {

    private final Regles moteur;
    private final SaisieParClic saisie;

    public JoueurGraphique(Regles moteur, SaisieParClic saisie) {
        this.moteur = moteur;
        this.saisie = saisie;
    }

    @Override
    public int choisir(Position position) {
        return saisie.attendreClic(moteur.coupsLegaux(position));
    }
}
