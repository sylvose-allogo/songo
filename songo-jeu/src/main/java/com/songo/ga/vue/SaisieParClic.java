package com.songo.ga.vue;

import java.util.List;

/**
 * Contrat d’attente d’un clic sur une case permise.
 *
 * <p><b>Fonctionnalités détaillées</b> — Contrat de saisie à la souris.
 * <ul>
 *   <li>Attend le clic sur une case permise</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/vue/SaisieParClic.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public interface SaisieParClic {
    /** Retourne la case cliquée, ou -1 si la fenêtre est fermée. */
    int attendreClic(List<Integer> permises);
}
