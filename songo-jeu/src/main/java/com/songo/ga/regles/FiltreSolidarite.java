package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;
import static com.songo.ga.modele.Position.TOTAL_CASES;

import com.songo.ga.modele.Position;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible.
 *
 * <p><b>Fonctionnalités détaillées</b> — Règle de solidarité.
 * <ul>
 *   <li>Si le camp adverse est vide, impose de lui donner 7 graines ou le maximum possible</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/FiltreSolidarite.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(FiltreSolidarite.class);

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        JOURNAL.trace("FiltreSolidarite : {} coups à filtrer", coups.size());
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
