package com.songo.ga.joueur;

import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.SaisieParClic;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Joueur Swing : attend le clic sur une case permise.
 *
 * <p><b>Fonctionnalités détaillées</b> — Joueur à la souris.
 * <ul>
 *   <li>Active les cases permises et attend un clic</li>
 *   <li>La fermeture de la fenêtre vaut abandon</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/joueur/JoueurGraphique.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(JoueurGraphique.class);

    private final Regles moteur;
    private final SaisieParClic saisie;

    public JoueurGraphique(Regles moteur, SaisieParClic saisie) {
        this.moteur = moteur;
        this.saisie = saisie;
    }

    @Override
    public int choisir(Position position) {
        JOURNAL.debug("Clic attendu, joueur {}", position.joueur() + 1);
        return saisie.attendreClic(moteur.coupsLegaux(position));
    }
}
