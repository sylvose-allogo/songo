package songo.joueur;

import songo.modele.Position;

/**
 * Contrat d’un joueur : choisir une case légale, ou ABANDON.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/joueur/Joueur.java<br>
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
