package songo.regles;

import static songo.modele.Position.COTE;
import static songo.modele.Position.TOTAL_CASES;

import java.util.List;
import songo.modele.Position;

/**
 * Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/FiltreSolidarite.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class FiltreSolidarite implements FiltreCoups {

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        if (position.grainesDe(1 - position.joueur()) > 0) {
            return coups;
        }
        int maximum = coups
            .stream()
            .mapToInt(c -> grainesTransmises(position, c))
            .max()
            .orElse(0);
        int exige = Math.max(1, Math.min(maximum, COTE));
        return coups
            .stream()
            .filter(c -> grainesTransmises(position, c) >= exige)
            .toList();
    }

    private static int grainesTransmises(Position position, int numeroCase) {
        int graines = position.graines(numeroCase);
        if (graines >= TOTAL_CASES) {
            return COTE + graines - (TOTAL_CASES - 1);
        }
        return Math.max(0, Math.min(COTE, graines - (COTE - 1 - (numeroCase % COTE))));
    }
}
