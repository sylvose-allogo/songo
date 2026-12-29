package songo.regles;

import static songo.modele.Position.TOTAL_CASES;

import java.util.List;

/**
 * Variante d’initiation : semis en boucle, sans grenier ni interdit de la 7e case.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/ReglesSimplifiees.java<br>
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

    public ReglesSimplifiees(int scoreVictoire, int limiteSansCapture, List<FiltreCoups> ajouts) {
        super(scoreVictoire, limiteSansCapture, List.of(new FiltreSolidarite()), ajouts);
    }

    @Override
    Semis semer(int[] cases, int origine, int graines) {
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
