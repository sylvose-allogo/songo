package songoweb;

import java.util.NoSuchElementException;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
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
import songo.Journal;

/**
 * Serveur web : sert /angular/ et /react/ et expose l’API POST /api/parties, /api/parties/{id}/coups/{case} (case 0 à 13) et /api/parties/{id}/ordinateur.
 *
 * <p>Fichier : songo-web/src/main/java/songoweb/SongoWeb.java<br>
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

    public static void main(String[] arguments) {
        new SpringApplicationBuilder(SongoWeb.class)
            .properties(Journal.propriete("songo-web"))
            .run(arguments);
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registre) {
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
            return service.creer(demande);
        }

        @PostMapping("/{id}/coups/{numeroCase}")
        ServiceParties.Etat jouer(
            @PathVariable("id") String id,
            @PathVariable("numeroCase") int numeroCase
        ) {
            return service.jouer(id, numeroCase);
        }

        @PostMapping("/{id}/ordinateur")
        ServiceParties.Etat ordinateur(@PathVariable("id") String id) {
            return service.jouerOrdinateur(id);
        }

        @ExceptionHandler(NoSuchElementException.class)
        @ResponseStatus(HttpStatus.NOT_FOUND)
        void introuvable() {}

        @ExceptionHandler(IllegalStateException.class)
        @ResponseStatus(HttpStatus.CONFLICT)
        void refuse() {}
    }
}
