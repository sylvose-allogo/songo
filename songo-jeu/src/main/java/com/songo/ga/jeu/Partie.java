package com.songo.ga.jeu;

import com.songo.ga.joueur.Joueur;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Boucle de jeu : affiche la position, demande un coup au joueur, applique les règles, annonce le résultat ou l’abandon.
 *
 * <p><b>Fonctionnalités détaillées</b> — Boucle de jeu.
 * <ul>
 *   <li>Affiche la position avant chaque coup</li>
 *   <li>Demande le coup au joueur au trait et l'applique</li>
 *   <li>Gère l'abandon</li>
 *   <li>Annonce le score final et le vainqueur ou la nulle</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/jeu/Partie.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(Partie.class);

    private final Regles moteur;
    private final Joueur[] joueurs;
    private final Vue affichage;

    public Partie(Regles moteur, Joueur[] joueurs, Vue affichage) {
        this.moteur = moteur;
        this.joueurs = joueurs.clone();
        this.affichage = affichage;
    }

    public void derouler(Position position) {
        JOURNAL.debug("Début de partie, joueur {}", position.joueur() + 1);
        while (!moteur.estFinie(position)) {
            affichage.afficher(position);
            int coup = joueurs[position.joueur()].choisir(position);
            if (coup == Joueur.ABANDON) {
                JOURNAL.info("Joueur {} : abandon", position.joueur() + 1);
                affichage.message("Partie abandonnée.");
                return;
            }
            JOURNAL.info("Joueur {} : case {}", position.joueur() + 1, (coup % 7) + 1);
            position = moteur.jouerCoup(position, coup);
        }
        affichage.afficher(position);
        int[] scores = moteur.scoresFinaux(position);
        int gagnant = moteur.vainqueur(position);
        JOURNAL.info("Fin de partie : J1 = {}, J2 = {}", scores[0], scores[1]);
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
