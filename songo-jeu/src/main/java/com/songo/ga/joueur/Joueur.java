package com.songo.ga.joueur;

import com.songo.ga.modele.Position;

/**
 * Contrat d’un joueur : choisir une case légale, ou ABANDON.
 *
 * <p><b>Fonctionnalités détaillées</b> — Contrat d'un joueur.
 * <ul>
 *   <li>Choisit une case légale pour une position</li>
 *   <li>Signale l'abandon par la valeur ABANDON</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/joueur/Joueur.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public interface Joueur {
    int ABANDON = -1;

    /** Retourne une case légale, ou Abandon. */
    int choisir(Position position);
}
