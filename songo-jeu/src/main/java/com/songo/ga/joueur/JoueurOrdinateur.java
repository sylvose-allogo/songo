package com.songo.ga.joueur;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ordinateur : negamax avec élagage alpha-bêta, profondeur réglable.
 *
 * <p><b>Fonctionnalités détaillées</b> — Ordinateur fort.
 * <ul>
 *   <li>Recherche negamax avec élagage alpha-bêta</li>
 *   <li>Profondeur réglable de 1 à 10</li>
 *   <li>Évalue la victoire, la défaite, la nulle et l'écart des captures</li>
 *   <li>Annonce la case jouée</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/joueur/JoueurOrdinateur.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class JoueurOrdinateur implements Joueur {

    private static final Logger JOURNAL = LoggerFactory.getLogger(JoueurOrdinateur.class);

    private static final int INFINI = 10_000;
    private static final int VALEUR_VICTOIRE = 1_000;

    private final Regles moteur;
    private final int profondeur;
    private final Vue affichage;

    public JoueurOrdinateur(Regles moteur, int profondeur, Vue affichage) {
        this.moteur = moteur;
        this.profondeur = profondeur;
        this.affichage = affichage;
    }

    @Override
    public int choisir(Position position) {
        JOURNAL.debug(
            "Recherche alpha-bêta, joueur {}, profondeur {}",
            position.joueur() + 1,
            profondeur
        );
        int meilleur = ABANDON;
        int maximum = -INFINI;
        for (int c : moteur.coupsLegaux(position)) {
            int valeur = -evaluer(moteur.jouerCoup(position, c), profondeur - 1, -INFINI, -maximum);
            if (valeur > maximum) {
                maximum = valeur;
                meilleur = c;
            }
        }
        affichage.message(
            "L'ordinateur (J" +
                (position.joueur() + 1) +
                ") joue la case " +
                ((meilleur % COTE) + 1) +
                "."
        );
        return meilleur;
    }

    private int evaluer(Position position, int reste, int alpha, int beta) {
        int moi = position.joueur();
        if (moteur.estFinie(position)) {
            int gagnant = moteur.vainqueur(position);
            return gagnant < 0 ? 0 : gagnant == moi ? VALEUR_VICTOIRE : -VALEUR_VICTOIRE;
        }
        if (reste == 0) {
            return position.score(moi) - position.score(1 - moi);
        }
        for (int c : moteur.coupsLegaux(position)) {
            alpha = Math.max(
                alpha,
                -evaluer(moteur.jouerCoup(position, c), reste - 1, -beta, -alpha)
            );
            if (alpha >= beta) {
                break;
            }
        }
        return alpha;
    }
}
