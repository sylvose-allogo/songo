package com.songo.ga.regles;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Assemble la variante et la restriction choisies, pour la console, Swing et le web.
 *
 * <p><b>Fonctionnalités détaillées</b> — Fabrique des règles.
 * <ul>
 *   <li>Choisit la variante songo ou initiation</li>
 *   <li>Ajoute au besoin la restriction stricte de la 7e case</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/FabriqueRegles.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class FabriqueRegles {

    private static final Logger JOURNAL = LoggerFactory.getLogger(FabriqueRegles.class);

    private FabriqueRegles() {}

    public static Regles creer(boolean simple, boolean septiemeStricte, int victoire, int limite) {
        JOURNAL.debug(
            "Création des règles : simple={}, 7e stricte={}, victoire={}, limite={}",
            simple,
            septiemeStricte,
            victoire,
            limite
        );
        List<FiltreCoups> ajouts = septiemeStricte
            ? List.of(new FiltreSeptiemeStricte(variante(simple, victoire, limite, List.of())))
            : List.of();
        return variante(simple, victoire, limite, ajouts);
    }

    private static Regles variante(
        boolean simple,
        int victoire,
        int limite,
        List<FiltreCoups> ajouts
    ) {
        return simple
            ? new ReglesSimplifiees(victoire, limite, ajouts)
            : new ReglesSongo(victoire, limite, ajouts);
    }
}
