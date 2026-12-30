package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Interdit la 7e case avec 1 ou 2 graines, sauf contrainte.
 *
 * <p><b>Fonctionnalités détaillées</b> — Restriction de la 7e case.
 * <ul>
 *   <li>Interdit de jouer la 7e case avec 1 ou 2 graines si un autre coup existe</li>
 *   <li>Indique qu'une 7e case est faible</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeCase.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(FiltreSeptiemeCase.class);

    static boolean estFaible(Position position, int numeroCase) {
        return numeroCase % COTE == COTE - 1 && position.graines(numeroCase) <= 2;
    }

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        JOURNAL.trace("FiltreSeptiemeCase : {} coups à filtrer", coups.size());
        return coups.size() > 1
            ? coups
                  .stream()
                  .filter(c -> !estFaible(position, c))
                  .toList()
            : coups;
    }
}
