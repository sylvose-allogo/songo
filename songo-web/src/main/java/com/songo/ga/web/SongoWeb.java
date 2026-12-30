package com.songo.ga.web;

import com.songo.ga.Journal;
import java.util.NoSuchElementException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Serveur web : sert /angular/ et /react/ et expose l’API POST /api/parties, /api/parties/{id}/coups/{case} (case 0 à 13) et /api/parties/{id}/ordinateur.
 *
 * <p><b>Fonctionnalités détaillées</b> — Serveur web.
 * <ul>
 *   <li>Sert les interfaces /angular/ et /react/</li>
 *   <li>POST /api/parties, /api/parties/{id}/coups/{case} (0 à 13) et /api/parties/{id}/ordinateur</li>
 *   <li>Réponses 404 (partie introuvable) et 409 (demande refusée)</li>
 *   <li>Configure les journaux songo-web et songo-jeu</li>
 * </ul>
 *
 * <p>Fichier : songo-web/src/main/java/com/songo/ga/web/SongoWeb.java<br>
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
public class SongoWeb implements WebMvcConfigurer {

    private static final Logger JOURNAL = LoggerFactory.getLogger(SongoWeb.class);

    @EventListener(ApplicationStartedEvent.class)
    void demarrage() {
        JOURNAL.info("Module songo-web démarré");
    }

    public static void main(String[] arguments) {
        new SpringApplicationBuilder(SongoWeb.class)
            .properties(
                Journal.propriete("songo-web"),
                "songo.journal.jeu=" + Journal.chemin("songo-jeu")
            )
            .run(arguments);
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registre) {
        JOURNAL.debug("Déclaration des routes /angular/ et /react/");
        for (String nom : new String[] { "angular", "react" }) {
            registre.addRedirectViewController("/" + nom, "/" + nom + "/");
            registre
                .addViewController("/" + nom + "/")
                .setViewName("forward:/" + nom + "/index.html");
        }
    }

    @RestController
    @RequestMapping("/api/parties")
    static class Controleur {

        private final ServiceParties service;

        Controleur(ServiceParties service) {
            this.service = service;
        }

        @PostMapping
        ServiceParties.Etat creer(@RequestBody ServiceParties.Demande demande) {
            JOURNAL.debug("POST /api/parties");
            return service.creer(demande);
        }

        @PostMapping("/{id}/coups/{numeroCase}")
        ServiceParties.Etat jouer(
            @PathVariable("id") String id,
            @PathVariable("numeroCase") int numeroCase
        ) {
            JOURNAL.debug("POST partie {}, case {}", id, numeroCase);
            return service.jouer(id, numeroCase);
        }

        @PostMapping("/{id}/ordinateur")
        ServiceParties.Etat ordinateur(@PathVariable("id") String id) {
            JOURNAL.debug("POST partie {}, ordinateur", id);
            return service.jouerOrdinateur(id);
        }

        @ExceptionHandler(NoSuchElementException.class)
        @ResponseStatus(HttpStatus.NOT_FOUND)
        void introuvable() {
            JOURNAL.warn("Réponse 404 : partie introuvable");
        }

        @ExceptionHandler(IllegalStateException.class)
        @ResponseStatus(HttpStatus.CONFLICT)
        void refuse() {
            JOURNAL.warn("Réponse 409 : demande refusée");
        }
    }
}
