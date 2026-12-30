package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Prises de 2 à 4 graines, chaîne, première case protégée, fin de grand tour et grand chelem.
 *
 * <p><b>Fonctionnalités détaillées</b> — Captures.
 * <ul>
 *   <li>Prises de 2 à 4 graines, en chaîne vers l'arrière</li>
 *   <li>Première case adverse protégée, sauf une graine en fin de grand tour</li>
 *   <li>Grand chelem : aucune prise si tout le camp adverse serait vidé</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/RegleCapture.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class RegleCapture {

    private static final Logger JOURNAL = LoggerFactory.getLogger(RegleCapture.class);

    int capturer(int[] cases, int derniere, int adversaire, boolean grenier) {
        JOURNAL.trace("Capture évaluée, dernière case {}", derniere);
        int premiere = adversaire * COTE;
        if (derniere == premiere) {
            // Jamais de prise isolée, sauf une graine en fin de grand tour.
            if (!grenier) {
                return 0;
            }
            cases[derniere]--;
            return 1;
        }
        if (derniere / COTE != adversaire) {
            return 0;
        }
        int[] apres = cases.clone();
        int prise = 0;
        for (int c = derniere; c >= premiere && apres[c] >= 2 && apres[c] <= 4; c--) {
            prise += apres[c];
            apres[c] = 0;
        }
        // Grand chelem : on ne vide jamais tout le camp adverse.
        for (int c = premiere; c < premiere + COTE; c++) {
            if (apres[c] > 0) {
                System.arraycopy(apres, 0, cases, 0, cases.length);
                return prise;
            }
        }
        return 0;
    }
}
