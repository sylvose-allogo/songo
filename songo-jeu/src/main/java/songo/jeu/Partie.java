package songo.jeu;

import songo.joueur.Joueur;
import songo.modele.Position;
import songo.regles.Regles;
import songo.vue.Vue;

/**
 * Boucle de jeu : affiche la position, demande un coup au joueur, applique les règles, annonce le résultat ou l’abandon.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/jeu/Partie.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class Partie {

    private final Regles moteur;
    private final Joueur[] joueurs;
    private final Vue affichage;

    public Partie(Regles moteur, Joueur[] joueurs, Vue affichage) {
        this.moteur = moteur;
        this.joueurs = joueurs.clone();
        this.affichage = affichage;
    }

    public void derouler(Position position) {
        while (!moteur.estFinie(position)) {
            affichage.afficher(position);
            int coup = joueurs[position.joueur()].choisir(position);
            if (coup == Joueur.ABANDON) {
                affichage.message("Partie abandonnée.");
                return;
            }
            position = moteur.jouerCoup(position, coup);
        }
        affichage.afficher(position);
        int[] scores = moteur.scoresFinaux(position);
        int gagnant = moteur.vainqueur(position);
        affichage.message(
            "\nFin de partie : J1 = " +
                scores[0] +
                ", J2 = " +
                scores[1] +
                ". " +
                (gagnant < 0 ? "Partie nulle." : "Victoire du joueur " + (gagnant + 1) + ".")
        );
    }
}
