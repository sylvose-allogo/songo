package com.songo.ga;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

/**
 * Intégration Spring : le contexte démarre et affiche l’aide.
 *
 * <p><b>Fonctionnalités détaillées</b> — Test du contexte Spring.
 * <ul>
 *   <li>Le contexte démarre et affiche l'aide</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/ApplicationTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@SpringBootTest(args = "--aide")
@ExtendWith(OutputCaptureExtension.class)
class ApplicationTests {

    @Test
    void contexteEtAide(CapturedOutput sortie) {
        assertTrue(sortie.getOut().contains("--profondeur=N"));
    }
}
