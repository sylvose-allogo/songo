package com.songo.ga;

import com.songo.ga.vue.Vue;
import com.songo.ga.vue.VueConsole;
import java.nio.charset.Charset;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Fournit à Spring la vue console et le lecteur du clavier.
 *
 * <p><b>Fonctionnalités détaillées</b> — Configuration Spring.
 * <ul>
 *   <li>Fournit la vue console sur la sortie standard</li>
 *   <li>Fournit le lecteur du clavier avec l'encodage du système</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/SongoConfiguration.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@Configuration(proxyBeanMethods = false)
class SongoConfiguration {

    private static final Logger JOURNAL = LoggerFactory.getLogger(SongoConfiguration.class);

    @Bean
    Vue affichage() {
        JOURNAL.debug("Création de la vue console");
        return new VueConsole(System.out);
    }

    @Bean
    Scanner entree() {
        JOURNAL.debug("Création du lecteur clavier");
        return new Scanner(System.in, Charset.defaultCharset());
    }
}
