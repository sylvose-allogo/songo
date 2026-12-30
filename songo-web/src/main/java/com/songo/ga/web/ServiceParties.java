package com.songo.ga.web;

import com.songo.ga.joueur.Joueur;
import com.songo.ga.joueur.JoueurGlouton;
import com.songo.ga.joueur.JoueurOrdinateur;
import com.songo.ga.modele.Position;
import com.songo.ga.regles.FabriqueRegles;
import com.songo.ga.regles.Regles;
import com.songo.ga.vue.Vue;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Parties web en mémoire (500 au plus) : créer, jouer un coup humain, faire jouer l’ordinateur. Lève une erreur pour un coup refusé ou une partie inconnue.
 *
 * <p><b>Fonctionnalités détaillées</b> — Parties en mémoire.
 * <ul>
 *   <li>Crée une partie avec les options choisies</li>
 *   <li>Joue un coup humain ou le coup de l'ordinateur</li>
 *   <li>Conserve au plus 500 parties (les moins utilisées sont retirées)</li>
 *   <li>Refuse les coups non autorisés et les parties inconnues</li>
 * </ul>
 *
 * <p>Fichier : songo-web/src/main/java/com/songo/ga/web/ServiceParties.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@Service
public class ServiceParties {

    private static final Logger JOURNAL = LoggerFactory.getLogger(ServiceParties.class);
    private static final int MAXIMUM_PARTIES = 500;
    private static final Vue MUETTE = new Vue() {
        public void afficher(Position position) {}

        public void demander(String texte) {}

        public void message(String texte) {}
    };

    public record Demande(
        boolean contreOrdinateur,
        boolean simple,
        boolean glouton,
        boolean septiemeStricte
    ) {}

    public record Etat(
        String id,
        int[] cases,
        int[] scores,
        int joueur,
        List<Integer> coupsPermis,
        boolean tourOrdinateur,
        boolean finie,
        int vainqueur
    ) {}

    private static final class Session {

        Regles regles;
        Position position;
        Joueur ordinateur;
    }

    private final Map<String, Session> parties = Collections.synchronizedMap(
        new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Session> ancienne) {
                return size() > MAXIMUM_PARTIES;
            }
        }
    );

    public Etat creer(Demande demande) {
        Session session = new Session();
        session.regles = FabriqueRegles.creer(demande.simple(), demande.septiemeStricte(), 40, 200);
        session.position = Position.initiale(0);
        if (demande.contreOrdinateur()) {
            session.ordinateur = demande.glouton()
                ? new JoueurGlouton(session.regles, MUETTE)
                : new JoueurOrdinateur(session.regles, 6, MUETTE);
        }
        String id = UUID.randomUUID().toString();
        parties.put(id, session);
        JOURNAL.info("Partie {} créée : {}", id, demande);
        return etat(id, session);
    }

    /** Coup d'un joueur humain. */
    public Etat jouer(String id, int numeroCase) {
        Session session = session(id);
        synchronized (session) {
            Etat avant = etat(id, session);
            if (avant.tourOrdinateur() || !avant.coupsPermis().contains(numeroCase)) {
                JOURNAL.warn("Partie {} : coup {} refusé", id, numeroCase);
                throw new IllegalStateException("Coup non autorisé.");
            }
            session.position = session.regles.jouerCoup(session.position, numeroCase);
            JOURNAL.info("Partie {} : coup {} (joueur)", id, numeroCase);
            return etat(id, session);
        }
    }

    public Etat jouerOrdinateur(String id) {
        Session session = session(id);
        synchronized (session) {
            if (!etat(id, session).tourOrdinateur()) {
                throw new IllegalStateException("Ce n'est pas le tour de l'ordinateur.");
            }
            int coup = session.ordinateur.choisir(session.position);
            session.position = session.regles.jouerCoup(session.position, coup);
            JOURNAL.info("Partie {} : coup {} (ordinateur)", id, coup);
            return etat(id, session);
        }
    }

    private Session session(String id) {
        Session session = parties.get(id);
        if (session == null) {
            throw new NoSuchElementException("Partie introuvable.");
        }
        return session;
    }

    private Etat etat(String id, Session session) {
        Position position = session.position;
        boolean finie = session.regles.estFinie(position);
        return new Etat(
            id,
            position.cases(),
            finie ? session.regles.scoresFinaux(position) : position.scores(),
            position.joueur(),
            finie ? List.of() : session.regles.coupsLegaux(position),
            !finie && session.ordinateur != null && position.joueur() == 1,
            finie,
            finie ? session.regles.vainqueur(position) : -1
        );
    }
}
