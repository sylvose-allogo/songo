package com.songo.ga;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;

/**
 * Point d’entrée Spring Boot de la console et de l’interface Swing.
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
 * <p><b>Fonctionnalités détaillées</b> — Point d'entrée de l'application console et Swing.
 * <ul>
 *   <li>Démarre Spring Boot sans mode « headless » pour permettre Swing</li>
 *   <li>Configure le journal songo-jeu</li>
 *   <li>Transmet le code de retour au système (0 succès, 1 option invalide)</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/Songo.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@SpringBootApplication
public class Songo {

    private static final Logger JOURNAL = LoggerFactory.getLogger(Songo.class);

    @EventListener(ApplicationStartedEvent.class)
    void demarrage() {
        JOURNAL.info("Module songo-jeu démarré");
    }

    public static void main(String[] arguments) {
        System.exit(
            SpringApplication.exit(
                new SpringApplicationBuilder(Songo.class)
                    .headless(false)
                    .properties(Journal.propriete("songo-jeu"))
                    .run(arguments)
            )
        );
    }
}
