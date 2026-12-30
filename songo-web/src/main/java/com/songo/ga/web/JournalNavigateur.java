package com.songo.ga.web;

import com.songo.ga.Journal;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Reçoit les actions des interfaces Angular et React (le navigateur ne peut pas écrire sur le disque)
 * et les ajoute à logs/songo-angular_DATE.log ou logs/songo-react_DATE.log.
 *
 * <p><b>Fonctionnalités détaillées</b> — Journal des navigateurs.
 * <ul>
 *   <li>POST /api/journal/{module} pour angular et react</li>
 *   <li>Nettoie et tronque chaque message à 500 caractères</li>
 *   <li>Limite chaque fichier à environ 10 Mo</li>
 * </ul>
 *
 * <p>Fichier : songo-web/src/main/java/com/songo/ga/web/JournalNavigateur.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\\Data\\workspace\\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-30<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@RestController
class JournalNavigateur {

    private static final Logger JOURNAL = LoggerFactory.getLogger(JournalNavigateur.class);
    private static final DateTimeFormatter HORODATAGE = DateTimeFormatter.ofPattern(
        "yyyy-MM-dd_HH-mm-ss"
    );
    private static final long TAILLE_MAXIMALE = 10_000_000;

    private final Map<String, Path> fichiers = Map.of(
        "angular",
        Journal.chemin("songo-angular"),
        "react",
        Journal.chemin("songo-react")
    );

    @PostMapping("/api/journal/{module}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    synchronized void ajouter(
        @PathVariable("module") String module,
        @RequestBody Map<String, String> corps
    ) {
        Path fichier = fichiers.get(module);
        if (fichier == null) {
            JOURNAL.warn("Module de journal inconnu");
            return;
        }
        // Une seule ligne, de longueur bornée, par message.
        String message = corps.getOrDefault("message", "").replaceAll("\\p{Cntrl}", " ");
        message = message.substring(0, Math.min(message.length(), 500));
        try {
            Files.createDirectories(fichier.getParent());
            if (Files.exists(fichier) && Files.size(fichier) > TAILLE_MAXIMALE) {
                return;
            }
            Files.writeString(
                fichier,
                LocalDateTime.now().format(HORODATAGE) + "   " + message + System.lineSeparator(),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
        } catch (IOException erreur) {
            JOURNAL.warn("Journal {} non écrit : {}", module, erreur.getMessage());
        }
    }
}
