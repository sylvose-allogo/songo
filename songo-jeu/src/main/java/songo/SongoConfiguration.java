package songo;

import java.nio.charset.Charset;
import java.util.Scanner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import songo.vue.Vue;
import songo.vue.VueConsole;

/**
 * Fournit à Spring la vue console et le lecteur du clavier.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/SongoConfiguration.java<br>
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

    @Bean
    Vue affichage() {
        return new VueConsole(System.out);
    }

    @Bean
    Scanner entree() {
        return new Scanner(System.in, Charset.defaultCharset());
    }
}
