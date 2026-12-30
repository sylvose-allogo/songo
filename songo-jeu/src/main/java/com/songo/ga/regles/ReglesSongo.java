package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;
import static com.songo.ga.modele.Position.TOTAL_CASES;

import com.songo.ga.modele.Position;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Variante Ewondo et Bulu : grenier, 7e case et solidarité.
 *
 * <p><b>Fonctionnalités détaillées</b> — Variante Ewondo et Bulu.
 * <ul>
 *   <li>Semis avec grenier au-delà de 13 graines</li>
 *   <li>Solidarité et restriction de la 7e case</li>
 *   <li>7e case faible jouée par contrainte : les graines vont à l'adversaire</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/ReglesSongo.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class ReglesSongo extends ReglesAbstraites {

    private static final Logger JOURNAL = LoggerFactory.getLogger(ReglesSongo.class);

    public ReglesSongo(int scoreVictoire, int limiteSansCapture) {
        this(scoreVictoire, limiteSansCapture, List.of());
    }

    public ReglesSongo(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts) {
        super(
            scoreVictoire,
            limiteSansCapture,
            List.of(new FiltreSolidarite(), new FiltreSeptiemeCase()),
            ajouts
        );
    }

    @Override
    boolean cedeLesGraines(Position position, int origine) {
        return FiltreSeptiemeCase.estFaible(position, origine);
    }

    /** Un tour sans la case d'origine, puis le surplus chez l'adversaire. */
    @Override
    Semis semer(int[] cases, int origine, int graines) {
        JOURNAL.trace("Semis : case {}, {} graines", origine, graines);
        int adversaire = 1 - origine / COTE;
        int derniere = origine;
        int premierTour = Math.min(graines, TOTAL_CASES - 1);
        for (int i = 0; i < premierTour; i++) {
            derniere = (derniere + 1) % TOTAL_CASES;
            cases[derniere]++;
        }
        int reste = graines - premierTour;
        for (int i = 0; i < reste; i++) {
            derniere = adversaire * COTE + (i % COTE);
            cases[derniere]++;
        }
        return new Semis(derniere, reste > 0);
    }
}
