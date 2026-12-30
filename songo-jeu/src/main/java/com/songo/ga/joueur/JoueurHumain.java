package com.songo.ga.joueur;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Joueur au clavier : propose les cases permises, redemande après une saisie invalide, q pour quitter.
 *
 * <p><b>Fonctionnalités détaillées</b> — Joueur au clavier.
 * <ul>
 *   <li>Propose les cases permises (1 à 7)</li>
 *   <li>Redemande après une saisie invalide</li>
 *   <li>Quitte avec q ou à la fin de l'entrée</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/joueur/JoueurHumain.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class JoueurHumain implements Joueur {

    private static final Logger JOURNAL = LoggerFactory.getLogger(JoueurHumain.class);

    private final Regles moteur;
    private final Scanner entree;
    private final Vue affichage;

    public JoueurHumain(Regles moteur, Scanner entree, Vue affichage) {
        this.moteur = moteur;
        this.entree = entree;
        this.affichage = affichage;
    }

    @Override
    public int choisir(Position position) {
        JOURNAL.debug("Saisie au clavier attendue, joueur {}", position.joueur() + 1);
        List<Integer> legaux = moteur.coupsLegaux(position);
        List<String> numeros = legaux
            .stream()
            .map(c -> String.valueOf((c % COTE) + 1))
            .toList();
        while (true) {
            affichage.demander(
                "Joueur " + (position.joueur() + 1) + ", case " + numeros + " (q = quitter) : "
            );
            if (!entree.hasNextLine()) {
                return ABANDON;
            }
            String texte = entree.nextLine().trim();
            if (texte.equalsIgnoreCase("q")) {
                return ABANDON;
            }
            int rang = numeros.indexOf(texte);
            if (rang >= 0) {
                return legaux.get(rang);
            }
            affichage.message("Coup non autorisé.");
        }
    }
}
