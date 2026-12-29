package songo.regles;

import java.util.List;
import songo.modele.Position;

/**
 * Contrat du moteur : coups légaux, application d’un coup, fin, scores et vainqueur.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/Regles.java<br>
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
