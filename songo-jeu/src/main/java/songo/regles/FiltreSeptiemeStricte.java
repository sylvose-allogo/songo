package songo.regles;

import static songo.modele.Position.COTE;

import java.util.List;
import songo.modele.Position;

/**
 * Restriction optionnelle : 7e case seulement avec 8 graines, une capture ou par contrainte.
 *
 * <p>Fichier : songo-jeu/src/main/java/songo/regles/FiltreSeptiemeStricte.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
public final class FiltreSeptiemeStricte implements FiltreCoups {

    private static final int MINIMUM = 8;

    private final Regles reference;

    /** Reference : moteur de la même variante, sans ce filtre, pour simuler. */
    public FiltreSeptiemeStricte(Regles reference) {
        this.reference = reference;
    }

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        if (coups.size() <= 1) {
            return coups;
        }
        int moi = position.joueur();
        return coups
            .stream()
            .filter(
                c ->
                    c % COTE != COTE - 1 ||
                    position.graines(c) >= MINIMUM ||
                    reference.jouerCoup(position, c).score(moi) > position.score(moi)
            )
            .toList();
    }
}
