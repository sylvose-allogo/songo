package songo;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Nom du fichier journal : logs/&lt;module&gt;-YYYY-MM-DD-HH-MI-SS.log, à la racine du projet.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/Journal.java<br>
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

    private static final DateTimeFormatter HORODATAGE =
        DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");

    private Journal() {}

    /** Propriété Spring Boot qui active le journal du module. */
    public static String propriete(String module) {
        Path racine = racine(Path.of("").toAbsolutePath());
        return "logging.file.name=" + racine.resolve(fichier(module, LocalDateTime.now()));
    }

    /** Premier dossier parent contenant .mvn ; à défaut, le dossier de départ. */
    static Path racine(Path depart) {
        for (Path dossier = depart; dossier != null; dossier = dossier.getParent()) {
            if (Files.isDirectory(dossier.resolve(".mvn"))) {
                return dossier;
            }
        }
        return depart;
    }

    static String fichier(String module, LocalDateTime instant) {
        return "logs/" + module + "-" + HORODATAGE.format(instant) + ".log";
    }
}
