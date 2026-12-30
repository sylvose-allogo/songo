package com.songo.ga.regles;

import com.songo.ga.modele.Position;
import java.util.List;

/**
 * Contrat du moteur : coups légaux, application d’un coup, fin, scores et vainqueur.
 *
 * <p><b>Fonctionnalités détaillées</b> — Contrat du moteur.
 * <ul>
 *   <li>Coups légaux et application d'un coup</li>
 *   <li>Fin de partie, scores finaux et vainqueur</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/Regles.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public interface Regles {
    List<Integer> coupsLegaux(Position position);

    Position jouerCoup(Position position, int numeroCase);

    boolean estFinie(Position position);

    int[] scoresFinaux(Position position);

    /** 0 ou 1 pour le gagnant, -1 si la partie est nulle. */
    int vainqueur(Position position);
}
