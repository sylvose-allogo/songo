package com.songo.ga;

import com.songo.ga.jeu.Partie;
import com.songo.ga.joueur.Joueur;
import com.songo.ga.joueur.JoueurGlouton;
import com.songo.ga.joueur.JoueurGraphique;
import com.songo.ga.joueur.JoueurHumain;
import com.songo.ga.joueur.JoueurOrdinateur;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.FabriqueRegles;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import com.songo.ga.vue.VueGraphique;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.stereotype.Component;

/**
 * Lit la ligne de commande, assemble règles, joueurs et vue, puis affiche l’aide, lance l’autotest ou une partie. Code de retour 1 si une option est invalide.
 *
 * <pre>
 * Options : java -jar songo-jeu/target/songo-exec.jar [options]
 * --aide                            affiche l’aide
 * --ia=0|1|2                        joueur tenu par l’ordinateur (0 = aucun, défaut 2)
 * --profondeur=N                    force de l’ordinateur, 1 à 10 (défaut 6)
 * --commence=1|2                    joueur qui commence (défaut 1)
 * --limite=N                        fin après N coups sans capture, 1 à 10000 (défaut 200)
 * --victoire=N                      graines pour gagner, 36 à 70 (défaut 40)
 * --test                            vérifie les règles puis quitte
 * --interface=console|graphique     affichage (défaut console)
 * --variante=songo|simple           règles (défaut songo)
 * --ordinateur=alphabeta|glouton    type d’ordinateur (défaut alphabeta)
 * --septieme-stricte                7e case : 8 graines, capture ou contrainte
 * En jeu : case 1 à 7, ou q pour quitter.
 * Web : java -jar songo-web/target/songo-web.jar (http://127.0.0.1:8080)
 * </pre>
 *
 * <p><b>Fonctionnalités détaillées</b> — Assemblage d'une partie.
 * <ul>
 *   <li>Affiche l'aide (--aide) ou l'erreur d'option avec l'aide</li>
 *   <li>Lance l'autotest (--test)</li>
 *   <li>Choisit les règles, la vue (console ou Swing) et les joueurs (humain, graphique, glouton, alpha-bêta)</li>
 *   <li>Déroule la partie et attend la fermeture de la fenêtre</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/SongoRunner.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@Component
class SongoRunner implements ApplicationRunner, ExitCodeGenerator {

    private static final Logger JOURNAL = LoggerFactory.getLogger(SongoRunner.class);

    private static final String TEXTE_AIDE = """
    SONGO - java -jar target/songo-exec.jar [options]
      --aide            cette aide
      --ia=0|1|2        joueur tenu par l'ordinateur (0 = aucun, défaut 2)
      --profondeur=N    force de l'ordinateur, 1 à 10 (défaut 6)
      --commence=1|2    joueur qui commence (défaut 1)
      --limite=N        fin après N coups sans capture, 1 à 10000 (défaut 200)
      --victoire=N      graines pour gagner, 36 à 70 (défaut 40)
      --test            vérifie les règles puis quitte
      --interface=console|graphique   (défaut console)
      --variante=songo|simple         règles (défaut songo)
      --ordinateur=alphabeta|glouton  (défaut alphabeta)
      --septieme-stricte              7e case : 8 graines, capture ou contrainte
    En jeu : numéro d'une case (1 à 7) ou q pour quitter.""";

    private final Vue affichage;
    private final Scanner entree;
    private int codeRetour;

    SongoRunner(Vue affichage, Scanner entree) {
        this.affichage = affichage;
        this.entree = entree;
    }

    @Override
    public void run(ApplicationArguments arguments) {
        Options choix;
        try {
            choix = Options.lire(arguments.getSourceArgs());
        } catch (IllegalArgumentException erreur) {
            JOURNAL.info("Option invalide : {}", erreur.getMessage());
            affichage.message("Option invalide : " + erreur.getMessage());
            affichage.message(TEXTE_AIDE);
            codeRetour = 1;
            return;
        }
        JOURNAL.info("Démarrage : {}", choix);
        if (choix.aide()) {
            affichage.message(TEXTE_AIDE);
        } else if (choix.test()) {
            Tests.lancer();
        } else {
            jouer(choix);
        }
        JOURNAL.info("Fin du programme");
    }

    @Override
    public int getExitCode() {
        return codeRetour;
    }

    private void jouer(Options choix) {
        JOURNAL.debug("Préparation de la partie : {}", choix);
        Regles moteur = FabriqueRegles.creer(
            choix.simple(),
            choix.septiemeStricte(),
            choix.victoire(),
            choix.limite()
        );
        VueGraphique fenetre = choix.graphique() ? new VueGraphique() : null;
        Vue sortie = fenetre != null ? fenetre : affichage;
        Joueur[] joueurs = new Joueur[2];
        for (int i = 0; i < joueurs.length; i++) {
            if (i != choix.ia()) {
                joueurs[i] =
                    fenetre != null
                        ? new JoueurGraphique(moteur, fenetre.saisie())
                        : new JoueurHumain(moteur, entree, sortie);
            } else {
                joueurs[i] = choix.glouton()
                    ? new JoueurGlouton(moteur, sortie)
                    : new JoueurOrdinateur(moteur, choix.profondeur(), sortie);
            }
        }
        new Partie(moteur, joueurs, sortie).derouler(Position.initiale(choix.premier()));
        if (fenetre != null) {
            fenetre.attendreFermeture();
        }
    }
}
