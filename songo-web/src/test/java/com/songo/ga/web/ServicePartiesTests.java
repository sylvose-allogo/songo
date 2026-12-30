package com.songo.ga.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

/**
 * Alternance humain et ordinateur, refus des coups invalides.
 *
 * <p><b>Fonctionnalités détaillées</b> — Tests du service web.
 * <ul>
 *   <li>Alternance humain et ordinateur</li>
 *   <li>Refus des coups invalides et des parties inconnues</li>
 * </ul>
 *
 * <p>Fichier : songo-web/src/test/java/com/songo/ga/web/ServicePartiesTests.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
class ServicePartiesTests {

    private final ServiceParties service = new ServiceParties();

    @Test
    void humainPuisOrdinateur() {
        var debut = service.creer(new ServiceParties.Demande(true, false, false, false));
        var apres = service.jouer(debut.id(), 0);
        assertTrue(apres.tourOrdinateur());
        assertThrows(IllegalStateException.class, () -> service.jouer(debut.id(), 7));
        assertEquals(0, service.jouerOrdinateur(debut.id()).joueur());
    }

    @Test
    void refusDesCoupsInvalides() {
        var debut = service.creer(new ServiceParties.Demande(false, true, false, true));
        assertThrows(IllegalStateException.class, () -> service.jouer(debut.id(), 7));
        assertThrows(IllegalStateException.class, () -> service.jouerOrdinateur(debut.id()));
        assertThrows(NoSuchElementException.class, () -> service.jouer("inconnue", 0));
    }
}
