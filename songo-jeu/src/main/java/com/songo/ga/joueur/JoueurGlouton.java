package com.songo.ga.joueur;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ordinateur débutant : choisit le meilleur gain immédiat.
 *
 * <p><b>Fonctionnalités détaillées</b> — Ordinateur débutant.
 * <ul>
 *   <li>Simule chaque coup légal</li>
 *   <li>Retient le meilleur écart de gain immédiat</li>
 *   <li>Annonce la case jouée</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGlouton.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(JoueurGlouton.class);

    private final Regles moteur;
    private final Vue affichage;

    public JoueurGlouton(Regles moteur, Vue affichage) {
        this.moteur = moteur;
        this.affichage = affichage;
    }

    @Override
    public int choisir(Position position) {
        JOURNAL.debug("Recherche gloutonne, joueur {}", position.joueur() + 1);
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
