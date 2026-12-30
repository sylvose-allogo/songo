package com.songo.ga;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Nom du fichier journal : logs/&lt;module&gt;_YYYY-MM-DD_HH-MI-SS.log, à la racine du projet.
 *
 * <p><b>Fonctionnalités détaillées</b> — Gestion des fichiers journaux.
 * <ul>
 *   <li>Construit le nom logs/&lt;module&gt;_AAAA-MM-JJ_HH-MM-SS.log</li>
 *   <li>Retrouve la racine du projet à partir du dossier courant (pom.xml racine et songo-jeu/pom.xml)</li>
 *   <li>Reprend le journal le plus récent d'un module, sinon en nomme un nouveau</li>
 *   <li>Fournit la propriété Spring logging.file.name</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/Journal.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class Journal {

    private static final DateTimeFormatter HORODATAGE = DateTimeFormatter.ofPattern(
        "yyyy-MM-dd_HH-mm-ss"
    );

    private Journal() {}

    /** Propriété Spring Boot qui active le journal du module. */
    public static String propriete(String module) {
        return "logging.file.name=" + chemin(module);
    }

    /** Chemin du journal d’un module, dans logs/ à la racine du projet. */
    public static Path chemin(String module) {
        Path racine = racine(Path.of("").toAbsolutePath());
        return existant(racine.resolve("logs"), module).orElseGet(() ->
            racine.resolve(fichier(module, LocalDateTime.now()))
        );
    }

    /** Journal le plus récent du module, s’il y en a un. */
    static Optional<Path> existant(Path dossier, String module) {
        try (Stream<Path> fichiers = Files.list(dossier)) {
            return fichiers
                .filter(
                    f ->
                        f
                            .getFileName()
                            .toString()
                            .startsWith(module + "_") && f.getFileName().toString().endsWith(".log")
                )
                .max(Comparator.naturalOrder());
        } catch (IOException erreur) {
            return Optional.empty();
        }
    }

    /** Premier dossier parent contenant pom.xml et songo-jeu/pom.xml ; à défaut, le départ. */
    static Path racine(Path depart) {
        for (Path dossier = depart; dossier != null; dossier = dossier.getParent()) {
            if (
                Files.isRegularFile(dossier.resolve("pom.xml")) &&
                Files.isRegularFile(dossier.resolve("songo-jeu/pom.xml"))
            ) {
                return dossier;
            }
        }
        return depart;
    }

    static String fichier(String module, LocalDateTime instant) {
        return "logs/" + module + "_" + HORODATAGE.format(instant) + ".log";
    }
}
