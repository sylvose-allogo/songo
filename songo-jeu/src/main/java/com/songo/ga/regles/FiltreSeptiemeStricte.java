package com.songo.ga.regles;

import static com.songo.ga.modele.Position.COTE;

import com.songo.ga.modele.Position;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Restriction optionnelle : 7e case seulement avec 8 graines, une capture ou par contrainte.
 *
 * <p><b>Fonctionnalités détaillées</b> — Restriction stricte optionnelle.
 * <ul>
 *   <li>Autorise la 7e case avec au moins 8 graines, en cas de capture ou par contrainte</li>
 * </ul>
 *
 * <p>Fichier : songo-jeu/src/main/java/com/songo/ga/regles/FiltreSeptiemeStricte.java<br>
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

    private static final Logger JOURNAL = LoggerFactory.getLogger(FiltreSeptiemeStricte.class);

    private static final int MINIMUM = 8;

    private final Regles reference;

    /** Reference : moteur de la même variante, sans ce filtre, pour simuler. */
    public FiltreSeptiemeStricte(Regles reference) {
        this.reference = reference;
    }

    @Override
    public List<Integer> filtrer(Position position, List<Integer> coups) {
        JOURNAL.trace("FiltreSeptiemeStricte : {} coups à filtrer", coups.size());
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
