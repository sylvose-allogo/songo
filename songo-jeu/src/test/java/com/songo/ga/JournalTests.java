package com.songo.ga;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Nom du fichier journal : préfixe du module et date YYYY-MM-DD_HH-MI-SS.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests des journaux.
 * <ul>
 *   <li>Racine du projet</li>
 *   <li>Format du nom du fichier</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/JournalTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
final class JournalTests {

    @Test
    void racineDuProjet(@TempDir Path dossier) throws IOException {
        Files.createFile(dossier.resolve("pom.xml"));
        Path module = Files.createDirectory(dossier.resolve("songo-jeu"));
        Files.createFile(module.resolve("pom.xml"));
        assertEquals(dossier, Journal.racine(module));
    }

    @Test
    void nomDuFichier() {
        assertEquals(
            "logs/songo-jeu_2026-01-02_03-04-05.log",
            Journal.fichier("songo-jeu", LocalDateTime.of(2026, 1, 2, 3, 4, 5))
        );
    }
}
