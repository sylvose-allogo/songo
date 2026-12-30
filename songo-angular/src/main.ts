/**
 * Interface Angular : plateau, choix contre l’ordinateur, variante, glouton et 7e case stricte ; appelle l’API REST.
 *
 * <p>Fichier : songo-angular/src/main.ts<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 *
 * Interface Angular.
 * Fonctionnalités détaillées :
 * - Plateau de 14 cases et scores
 * - Options : contre l'ordinateur, variante simple, glouton, 7e case stricte
 * - Nouvelle partie, coups du joueur et réponse différée de l'ordinateur
 * - Message si le serveur ne répond pas
 * - Envoie ses actions au journal songo-angular
 */
import { Component, OnInit, provideZonelessChangeDetection, signal } from '@angular/core';
import { bootstrapApplication } from '@angular/platform-browser';

interface Etat {
    id: string;
    cases: number[];
    scores: number[];
    joueur: number;
    coupsPermis: number[];
    tourOrdinateur: boolean;
    finie: boolean;
    vainqueur: number;
}

// Journal : envoyé à songo-web, qui écrit logs/songo-angular_DATE.log.
const journal = (message: string) => {
    const texte = 'main.ts : ' + message;
    console.info(texte);
    fetch('/api/journal/angular', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ message: texte }),
    }).catch(() => console.warn('Journal non transmis'));
};

type Cle = 'contreOrdinateur' | 'simple' | 'glouton' | 'septiemeStricte';

@Component({
    selector: 'app-songo',
    template: ` <main>
        <h1>Songo</h1>
        <fieldset>
            @for (option of libelles; track option[0]) {
                <label
                    ><input
                        type="checkbox"
                        #coche
                        [checked]="options[option[0]]"
                        (change)="cocher(option[0], coche.checked)"
                    />
                    {{ option[1] }}</label
                >
            }
            <button [disabled]="attente()" (click)="nouvelle()">Nouvelle partie</button>
        </fieldset>
        <p role="status">{{ erreur() || statut() }}</p>
        @if (etat(); as e) {
            <p>Joueur 2 (haut) : {{ e.scores[1] }} graines</p>
            <div class="plateau">
                @for (i of ordre; track i) {
                    <button
                        class="case"
                        [attr.aria-label]="
                            'Joueur ' +
                            (i < 7 ? 1 : 2) +
                            ', case ' +
                            ((i % 7) + 1) +
                            ', ' +
                            e.cases[i] +
                            ' graines'
                        "
                        [disabled]="attente() || e.tourOrdinateur || !e.coupsPermis.includes(i)"
                        (click)="jouer(i)"
                    >
                        {{ e.cases[i] }}
                    </button>
                }
            </div>
            <p>Joueur 1 (bas) : {{ e.scores[0] }} graines</p>
        }
    </main>`,
})
class SongoComponent implements OnInit {
    readonly ordre = [7, 8, 9, 10, 11, 12, 13, 6, 5, 4, 3, 2, 1, 0];
    readonly libelles: [Cle, string][] = [
        ['contreOrdinateur', 'Contre l’ordinateur'],
        ['simple', 'Variante simple'],
        ['glouton', 'Ordinateur glouton'],
        ['septiemeStricte', '7e case stricte'],
    ];
    options: Record<Cle, boolean> = {
        contreOrdinateur: true,
        simple: false,
        glouton: false,
        septiemeStricte: false,
    };
    readonly etat = signal<Etat | null>(null);
    readonly erreur = signal('');
    readonly attente = signal(false);

    cocher(cle: Cle, valeur: boolean) {
        this.options[cle] = valeur;
        journal(`Option ${cle} : ${valeur}`);
    }

    ngOnInit() {
        journal('Interface ouverte');
        this.nouvelle();
    }

    nouvelle() {
        journal('Nouvelle partie demandée');
        this.demander('', this.options);
    }

    jouer(numeroCase: number) {
        journal(`Case choisie : ${numeroCase}`);
        this.demander(`/${this.etat()!.id}/coups/${numeroCase}`);
    }

    statut() {
        const e = this.etat();
        if (!e) return 'Chargement…';
        if (e.finie)
            return e.vainqueur < 0 ? 'Partie nulle' : `Victoire du joueur ${e.vainqueur + 1}`;
        return e.tourOrdinateur ? 'L’ordinateur réfléchit…' : `Au tour du joueur ${e.joueur + 1}`;
    }

    private async demander(chemin: string, corps?: object) {
        this.attente.set(true);
        this.erreur.set('');
        try {
            const reponse = await fetch('/api/parties' + chemin, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: corps && JSON.stringify(corps),
            });
            if (!reponse.ok) throw new Error();
            const etat: Etat = await reponse.json();
            this.etat.set(etat);
            journal(`Réponse reçue : scores ${etat.scores.join('-')}, finie ${etat.finie}`);
            if (etat.tourOrdinateur) setTimeout(() => this.demander(`/${etat.id}/ordinateur`), 700);
        } catch {
            journal(`Échec de la demande ${chemin || '(nouvelle partie)'}`);
            this.erreur.set('Le serveur n’a pas répondu. Lancez une nouvelle partie.');
        }
        this.attente.set(false);
    }
}

journal('Démarrage de l’application');
bootstrapApplication(SongoComponent, { providers: [provideZonelessChangeDetection()] });
