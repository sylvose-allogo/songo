package com.songo.ga.tests;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.function.Executable;

/**
 * Collecte les cas sous forme de tests dynamiques JUnit.
 *
 * <p><b>Fonctionnalités détaillées</b> — Assertions dynamiques.
 * <ul>
 *   <li>Rassemble des vérifications sous forme de tests dynamiques JUnit</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/test/java/com/songo/ga/tests/Verification.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class Verification {

    private final List<DynamicTest> essais = new ArrayList<>();

    public void cas(String nom, Executable essai) {
        essais.add(DynamicTest.dynamicTest(nom, essai));
    }

    public List<DynamicTest> essais() {
        return essais;
    }

    public static void egal(Object attendu, Object obtenu) {
        Assertions.assertEquals(attendu, obtenu);
    }

    public static void vrai(boolean condition) {
        Assertions.assertTrue(condition);
    }
}
