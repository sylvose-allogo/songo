package songo.regles;

import java.util.List;
import songo.modele.Position;

/**
 * Contrat d’une restriction sur les coups ; les filtres s’enchaînent.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/FiltreCoups.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@FunctionalInterface
public interface FiltreCoups {
    List<Integer> filtrer(Position position, List<Integer> coups);
}
