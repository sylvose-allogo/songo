package com.songo.ga.regles;

import static com.songo.ga.modele.Position.TOTAL_CASES;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Variante d’initiation : semis en boucle, sans grenier ni interdit de la 7e case.
 *
 * <p><b>Fonctionnalités détaillées</b> — Variante d'initiation.
 * <ul>
 *   <li>Semis en boucle qui saute la case de départ</li>
 *   <li>Solidarité appliquée ; ni grenier ni restriction de la 7e case</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/ReglesSimplifiees.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class ReglesSimplifiees extends ReglesAbstraites {

    private static final Logger JOURNAL = LoggerFactory.getLogger(ReglesSimplifiees.class);

    public ReglesSimplifiees(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts) {
        super(scoreVictoire, limiteSansCapture, List.of(new FiltreSolidarite()), ajouts);
    }

    @Override
    Semis semer(int[] cases, int origine, int graines) {
        JOURNAL.trace("Semis : case {}, {} graines", origine, graines);
        int derniere = origine;
        for (int restantes = graines; restantes > 0; ) {
            derniere = (derniere + 1) % TOTAL_CASES;
            if (derniere != origine) {
                cases[derniere]++;
                restantes--;
            }
        }
        return new Semis(derniere, false);
    }
}
