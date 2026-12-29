package songo.regles;

import static songo.modele.Position.COTE;

import java.util.List;
import songo.modele.Position;

/**
 * Interdit la 7e case avec 1 ou 2 graines, sauf contrainte.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/FiltreSeptiemeCase.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class FiltreSeptiemeCase implements FiltreCoups {

    static boolean estFaible(Position position, int numeroCase) {
        return numeroCase % COTE == COTE - 1 && position.graines(numeroCase) <= 2;
    }

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        return coups.size() > 1
            ? coups
                  .stream()
                  .filter(c -> !estFaible(position, c))
                  .toList()
            : coups;
    }
}
