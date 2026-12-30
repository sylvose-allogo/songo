package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;
import static com.songo.ga.modele.Position.TOTAL_CASES;

import com.songo.ga.modele.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Tronc commun des variantes (patron de méthode) : filtres, captures, fin de partie et décompte.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tronc commun des variantes.
 * <ul>
 *   <li>Filtre les coups légaux</li>
 *   <li>Applique le semis, la capture et le compteur sans capture</li>
 *   <li>Fin : objectif atteint, limite sans capture, moins de 10 graines ou aucun coup</li>
 *   <li>Décompte final et vainqueur</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/ReglesAbstraites.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public abstract class ReglesAbstraites implements Regles {

    private static final Logger JOURNAL = LoggerFactory.getLogger(ReglesAbstraites.class);

    /** Dernière case servie ; Grenier : fin de grand tour chez l'adversaire. */
    record Semis(int derniere, boolean grenier) {}

    private static final int MINIMUM_TABLIER = 10;

    private final int scoreVictoire;
    private final int limiteSansCapture;
    private final RegleCapture capture = new RegleCapture();
    private final List<FiltreCoups> filtres;

    ReglesAbstraites(
        int scoreVictoire,
        int limiteSansCapture,
        List<FiltreCoups> deBase,
        List<FiltreCoups> ajouts
    ) {
        this.scoreVictoire = scoreVictoire;
        this.limiteSansCapture = limiteSansCapture;
        List<FiltreCoups> tous = new ArrayList<>(deBase);
        tous.addAll(ajouts);
        this.filtres = List.copyOf(tous);
    }

    /** Distribue les graines retirées de la case d'origine. */
    abstract Semis semer(int[] cases, int origine, int graines);

    /** Vrai si le coup donne ses graines à l'adversaire au lieu de semer. */
    boolean cedeLesGraines(Position position, int origine) {
        return false;
    }

    @Override
    public final List<Integer> coupsLegaux(Position position) {
        JOURNAL.trace("Calcul des coups légaux");
        int debut = position.joueur() * COTE;
        List<Integer> coups = IntStream.range(debut, debut + COTE)
            .filter(c -> position.graines(c) > 0)
            .boxed()
            .toList();
        for (FiltreCoups filtre : filtres) {
            coups = filtre.filtrer(position, coups);
        }
        return coups;
    }

    @Override
    public final Position jouerCoup(Position position, int origine) {
        JOURNAL.trace("Coup simulé ou joué : case {}", origine);
        int moi = position.joueur();
        int autre = 1 - moi;
        int[] cases = position.cases();
        int[] scores = position.scores();
        int graines = cases[origine];
        cases[origine] = 0;

        if (cedeLesGraines(position, origine)) {
            scores[autre] += graines;
            return new Position(cases, scores, autre, 0);
        }

        Semis semis = semer(cases, origine, graines);
        int derniere = semis.derniere();

        int prise = capture.capturer(cases, derniere, autre, semis.grenier());
        scores[moi] += prise;
        return new Position(cases, scores, autre, prise > 0 ? 0 : position.coupsSansCapture() + 1);
    }

    @Override
    public boolean estFinie(Position position) {
        return (
            position.score(0) >= scoreVictoire ||
            position.score(1) >= scoreVictoire ||
            position.coupsSansCapture() >= limiteSansCapture ||
            position.grainesDe(0) + position.grainesDe(1) < MINIMUM_TABLIER ||
            coupsLegaux(position).isEmpty()
        );
    }

    @Override
    public int[] scoresFinaux(Position position) {
        int[] scores = position.scores();
        if (scores[0] < scoreVictoire && scores[1] < scoreVictoire) {
            scores[0] += position.grainesDe(0);
            scores[1] += position.grainesDe(1);
        }
        return scores;
    }

    @Override
    public int vainqueur(Position position) {
        int[] scores = scoresFinaux(position);
        if (scores[0] >= scoreVictoire && scores[0] > scores[1]) {
            return 0;
        }
        return scores[1] >= scoreVictoire && scores[1] > scores[0] ? 1 : -1;
    }
}
