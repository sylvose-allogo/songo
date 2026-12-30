package com.songo.ga.regles;

import com.songo.ga.modele.Position;
import java.util.List;

/**
 * Contrat d’une restriction sur les coups ; les filtres s’enchaînent.
 *
 * <p><b>Fonctionnalités détaillées</b> — Contrat d'une restriction.
 * <ul>
 *   <li>Réduit la liste des coups permis</li>
 *   <li>Les filtres s'appliquent en chaîne</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/FiltreCoups.java<br>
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
