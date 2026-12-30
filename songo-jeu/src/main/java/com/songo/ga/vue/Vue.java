package com.songo.ga.vue;

import com.songo.ga.modele.Position;

/**
 * Contrat de sortie : afficher la position, demander une saisie, écrire un message.
 *
 * <p><b>Fonctionnalités détaillées</b> — Contrat de sortie.
 * <ul>
 *   <li>Affiche la position, demande une saisie et écrit un message</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/vue/Vue.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public interface Vue {
    void afficher(Position position);

    void demander(String texte);

    void message(String texte);
}
