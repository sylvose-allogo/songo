package songo.joueur;

import static songo.modele.Position.COTE;

import java.util.List;
import java.util.Scanner;
import songo.modele.Position;
import songo.regles.Regles;
import songo.vue.Vue;

/**
 * Joueur au clavier : propose les cases permises, redemande après une saisie invalide, q pour quitter.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/joueur/JoueurHumain.java<br>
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
