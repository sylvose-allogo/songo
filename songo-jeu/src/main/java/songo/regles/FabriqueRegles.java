package songo.regles;

import java.util.List;

/**
 * Assemble la variante et la restriction choisies, pour la console, Swing et le web.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/FabriqueRegles.java<br>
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

    private FabriqueRegles() {}

    public static Regles creer(boolean simple, boolean septiemeStricte, int victoire, int limite) {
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
