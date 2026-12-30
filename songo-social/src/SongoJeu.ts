/**
 * Songo pour TikTok (Cocos Creator 3.8) : affichage et commandes, en portrait.
 * Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Fonctionnalités : contre l'ordinateur (facile, moyen, difficile) ou à deux,
 * règle stricte de la 7e case toujours active, son, sauvegarde automatique,
 * conseil contre une publicité récompensée, publicité interstitielle.
 * Le composant s'ajoute seul au nœud Canvas de la scène de démarrage.
 *
 * Composant Cocos du mini jeu TikTok.
 * Fonctionnalités détaillées :
 * - Menu : facile, moyen, difficile ou à deux
 * - Règle stricte de la 7e case toujours active
 * - Son, sauvegarde automatique et reprise
 * - Conseil contre une publicité récompensée ; publicité interstitielle
 * - Pause en arrière-plan
 */
import {
    _decorator,
    AudioClip,
    AudioSource,
    Color,
    Component,
    director,
    Director,
    game,
    Game,
    Graphics,
    Label,
    Layers,
    Node,
    resources,
    UITransform,
    view,
} from 'cc';
import {
    choisirCoup,
    coupsLegaux,
    estFinie,
    jouerCoup,
    positionInitiale,
    scoresFinaux,
    vainqueur,
} from './moteur.js';
import type { Choix_Regles, Position } from './moteur';
import {
    Ecrire_Sauvegarde,
    Lire_Sauvegarde,
    Publicite_Interstitielle,
    Publicite_Recompensee,
    Recompense_Disponible,
} from './Plateforme';

const journal = (message: string) =>
    console.info(`${new Date().toISOString()} [songo-social] SongoJeu.ts : ${message}`);
const Regles_Strictes: Choix_Regles = { simple: false, stricte: true };
const Modes: [string, number][] = [
    ['Facile', 2],
    ['Moyen', 4],
    ['Difficile', 6],
    ['À deux', 0],
];
const Profondeur_Conseil = 4,
    Delai_Ordinateur = 0.8,
    Total_Graines = 70;

const Teinte = (Code: string) => new Color().fromHEX(Code);

export class SongoJeu extends Component {
    private Position_Courante: Position | null = null;
    private Profondeur = 4;
    private Dernier_Coup = -1;
    private Coup_Conseille = -1;
    private Sur_Menu = true;
    private Son_Actif = true;
    private En_Pause = false;
    private Annonce_En_Cours = false;
    private Sons: Record<string, AudioClip> = {};
    private Lecteur: AudioSource;
    private Fond: Node;

    onLoad(): void {
        journal('Chargement du composant');
        this.Lecteur = this.node.addComponent(AudioSource);
        for (const Nom of ['semis', 'prise', 'fin']) {
            resources.load(`sons/${Nom}`, AudioClip, (Erreur: Error | null, Son: AudioClip) => {
                if (Erreur) console.warn('Son absent', Nom, Erreur);
                else this.Sons[Nom] = Son;
            });
        }
        this.Charger();
        game.on(Game.EVENT_HIDE, this.Suspendre, this);
        game.on(Game.EVENT_SHOW, this.Relancer, this);
        view.on('canvas-resize', this.Dessiner, this);
        this.Dessiner();
    }

    onDestroy(): void {
        journal('Destruction du composant');
        game.off(Game.EVENT_HIDE, this.Suspendre, this);
        game.off(Game.EVENT_SHOW, this.Relancer, this);
        view.off('canvas-resize', this.Dessiner, this);
    }

    // ----- Sauvegarde -------------------------------------------------------

    private Charger(): void {
        journal('Chargement de la sauvegarde');
        const Donnees = Lire_Sauvegarde();
        if (!Donnees) return;
        this.Son_Actif = Donnees.son !== false;
        const Partie = Donnees.partie,
            Etat = Partie?.position;
        const Valide =
            Array.isArray(Etat?.cases) &&
            Etat.cases.length === 14 &&
            Array.isArray(Etat.scores) &&
            [...Etat.cases, ...Etat.scores].reduce((a: number, b: number) => a + b, 0) ===
                Total_Graines;
        if (!Valide) return;
        this.Position_Courante = Etat;
        this.Profondeur = Partie.profondeur;
        this.Dernier_Coup = Partie.dernier;
    }

    private Sauver(): void {
        journal('Sauvegarde');
        const Etat = this.Position_Courante;
        const Partie =
            Etat && !estFinie(Etat, Regles_Strictes)
                ? { position: Etat, profondeur: this.Profondeur, dernier: this.Dernier_Coup }
                : null;
        Ecrire_Sauvegarde({ son: this.Son_Actif, partie: Partie });
    }

    // ----- Déroulement ------------------------------------------------------

    private Tour_Ordinateur_Attendu(): boolean {
        return this.Profondeur > 0 && this.Position_Courante?.joueur === 1;
    }

    private Partie_En_Cours(): boolean {
        return !!this.Position_Courante && !estFinie(this.Position_Courante, Regles_Strictes);
    }

    private Commencer(Profondeur: number): void {
        journal('Nouvelle partie');
        this.Profondeur = Profondeur;
        this.Position_Courante = positionInitiale();
        this.Dernier_Coup = this.Coup_Conseille = -1;
        this.Sur_Menu = false;
        this.Sauver();
    }

    private Reprendre(): void {
        journal('Reprise de la partie');
        this.Sur_Menu = false;
        this.Programmer_Ordinateur();
    }

    private Quitter(): void {
        journal('Retour au menu');
        this.unschedule(this.Jouer_Ordinateur);
        this.Sur_Menu = true;
        this.Coup_Conseille = -1;
        if (!this.Partie_En_Cours()) this.Annoncer(Publicite_Interstitielle());
    }

    private Programmer_Ordinateur(): void {
        this.unschedule(this.Jouer_Ordinateur);
        if (
            this.En_Pause ||
            this.Annonce_En_Cours ||
            this.Sur_Menu ||
            !this.Partie_En_Cours() ||
            !this.Tour_Ordinateur_Attendu()
        )
            return;
        this.scheduleOnce(this.Jouer_Ordinateur, Delai_Ordinateur);
    }

    private Jouer_Ordinateur(): void {
        journal("Tour de l'ordinateur");
        this.Appliquer(choisirCoup(this.Position_Courante, this.Profondeur, Regles_Strictes));
        this.Dessiner();
    }

    private Appliquer(Coup: number): void {
        journal(`Coup joué : case ${Coup}`);
        this.Position_Courante = jouerCoup(this.Position_Courante, Coup, Regles_Strictes);
        this.Dernier_Coup = Coup;
        this.Coup_Conseille = -1;
        this.Jouer_Son(
            !this.Partie_En_Cours()
                ? 'fin'
                : this.Position_Courante.sansCapture
                  ? 'semis'
                  : 'prise',
        );
        this.Sauver();
        this.Programmer_Ordinateur();
    }

    private Jouer_Son(Nom: string): void {
        if (this.Son_Actif && !this.En_Pause && this.Sons[Nom])
            this.Lecteur.playOneShot(this.Sons[Nom], 1);
    }

    // ----- Publicité et arrière-plan ---------------------------------------

    /** Bloque les commandes et l'ordinateur pendant une annonce. */
    private async Annoncer<T>(Annonce: Promise<T>): Promise<T> {
        this.Annonce_En_Cours = true;
        try {
            return await Annonce;
        } finally {
            this.Annonce_En_Cours = false;
            this.Programmer_Ordinateur();
        }
    }

    private async Demander_Conseil(): Promise<void> {
        journal('Conseil demandé');
        const Etat = this.Position_Courante;
        const Vue_En_Entier = await this.Annoncer(Publicite_Recompensee());
        if (!Vue_En_Entier || Etat !== this.Position_Courante || !this.isValid) return;
        this.Coup_Conseille = choisirCoup(Etat, Profondeur_Conseil, Regles_Strictes);
        this.Dessiner();
    }

    private Suspendre(): void {
        journal('Mise en pause');
        this.En_Pause = true;
        this.unschedule(this.Jouer_Ordinateur);
        this.Sauver();
    }

    private Relancer(): void {
        journal('Reprise après pause');
        this.En_Pause = false;
        this.Programmer_Ordinateur();
        this.Dessiner();
    }

    // ----- Affichage --------------------------------------------------------

    private Noeud(Parent: Node, X: number, Y: number, Largeur: number, Hauteur: number): Node {
        const Element = new Node();
        Element.layer = Layers.Enum.UI_2D;
        Element.addComponent(UITransform).setContentSize(Largeur, Hauteur);
        Element.setPosition(X, Y);
        Parent.addChild(Element);
        return Element;
    }

    private Boite(
        X: number,
        Y: number,
        Largeur: number,
        Hauteur: number,
        Couleur: string,
        Rayon: number,
    ): Node {
        const Element = this.Noeud(this.Fond, X, Y, Largeur, Hauteur);
        const Trace = Element.addComponent(Graphics);
        Trace.fillColor = Teinte(Couleur);
        Trace.roundRect(-Largeur / 2, -Hauteur / 2, Largeur, Hauteur, Rayon);
        Trace.fill();
        return Element;
    }

    private Texte(
        Parent: Node,
        Contenu: string,
        X: number,
        Y: number,
        Taille: number,
        Couleur = '#f6ead2',
    ): void {
        const Etiquette = this.Noeud(Parent, X, Y, 0, 0).addComponent(Label);
        Etiquette.string = Contenu;
        Etiquette.fontSize = Taille;
        Etiquette.lineHeight = Taille * 1.2;
        Etiquette.color = Teinte(Couleur);
    }

    private Toucher(Element: Node, Action: () => void): void {
        Element.on(Node.EventType.TOUCH_END, () => {
            if (this.En_Pause || this.Annonce_En_Cours) return;
            Action();
            this.Dessiner();
        });
    }

    private Bouton(
        Titre: string,
        Y: number,
        Largeur: number,
        Hauteur: number,
        Action: () => void,
        X = 0,
    ): void {
        const Element = this.Boite(X, Y, Largeur, Hauteur, '#a84b22', Hauteur / 4);
        this.Texte(Element, Titre, 0, 0, Math.min(Hauteur * 0.42, Largeur / 10));
        this.Toucher(Element, Action);
    }

    private Dessiner(): void {
        this.Fond?.destroy();
        const { width: L, height: H } = view.getVisibleSize();
        this.Fond = this.Noeud(this.node, 0, 0, L, H);
        this.Boite(0, 0, L, H, '#14392f', 0);
        if (this.Sur_Menu) this.Dessiner_Menu(L, H);
        else this.Dessiner_Partie(L, H);
    }

    private Dessiner_Menu(L: number, H: number): void {
        const Largeur = L * 0.75,
            Hauteur = H * 0.065;
        this.Texte(this.Fond, 'Songo', 0, H * 0.34, L * 0.16);
        this.Texte(this.Fond, '7e case : règle stricte', 0, H * 0.27, L * 0.042, '#f2c14e');
        const Entrees: [string, () => void][] = [
            ...(this.Partie_En_Cours()
                ? [['Reprendre la partie', () => this.Reprendre()] as [string, () => void]]
                : []),
            ...Modes.map(
                ([Nom, Profondeur]) =>
                    [Nom, () => this.Commencer(Profondeur)] as [string, () => void],
            ),
            [
                this.Son_Actif ? 'Son : activé' : 'Son : coupé',
                () => {
                    this.Son_Actif = !this.Son_Actif;
                    this.Sauver();
                },
            ],
        ];
        Entrees.forEach(([Titre, Action], Rang) =>
            this.Bouton(Titre, H * 0.18 - Rang * Hauteur * 1.2, Largeur, Hauteur, Action),
        );
    }

    private Dessiner_Partie(L: number, H: number): void {
        const Etat = this.Position_Courante,
            Finie = !this.Partie_En_Cours();
        const Jouables =
            Finie || this.Tour_Ordinateur_Attendu() ? [] : coupsLegaux(Etat, Regles_Strictes);
        const Pas = Math.min(L / 2.4, (H * 0.62) / 7);
        this.Boite(0, 0, Pas * 2 + 16, Pas * 7 + 16, '#4a2a16', 24);
        for (let Case = 0; Case < 14; Case++) {
            const Rang = Case % 7,
                Camp_Haut = Case >= 7;
            const X = (Camp_Haut ? -0.5 : 0.5) * Pas;
            const Y = (Camp_Haut ? 3 - Rang : Rang - 3) * Pas;
            this.Dessiner_Case(Case, X, Y, Pas, Jouables.includes(Case));
        }
        const Noms = ['Joueur 1', this.Profondeur ? 'Ordinateur' : 'Joueur 2'];
        const Scores = Finie ? scoresFinaux(Etat) : Etat.scores;
        const Gagnant = Finie ? vainqueur(Etat) : -1;
        const Message = Finie
            ? Gagnant < 0
                ? 'Partie nulle'
                : `${Noms[Gagnant]} gagne`
            : `Au tour : ${Noms[Etat.joueur]}`;
        const Taille = L * 0.05,
            Bord = Pas * 3.5;
        this.Texte(this.Fond, `${Noms[1]} : ${Scores[1]}`, 0, Bord + H * 0.035, Taille);
        this.Texte(this.Fond, `${Noms[0]} : ${Scores[0]}`, 0, -Bord - H * 0.03, Taille);
        this.Texte(this.Fond, Message, 0, -Bord - H * 0.07, Taille * 0.9, '#f2c14e');
        const Y_Boutons = -H / 2 + H * 0.05,
            Conseil = Jouables.length > 0 && Recompense_Disponible();
        this.Bouton(
            'Menu',
            Y_Boutons,
            L * 0.35,
            H * 0.055,
            () => this.Quitter(),
            Conseil ? -L * 0.24 : 0,
        );
        if (Conseil) {
            this.Bouton(
                'Conseil (pub)',
                Y_Boutons,
                L * 0.42,
                H * 0.055,
                () => this.Demander_Conseil(),
                L * 0.2,
            );
        }
    }

    private Dessiner_Case(Case: number, X: number, Y: number, Pas: number, Jouable: boolean): void {
        const Element = this.Noeud(this.Fond, X, Y, Pas, Pas),
            Rayon = Pas * 0.44;
        const Trace = Element.addComponent(Graphics);
        Trace.fillColor = Teinte(Case === this.Dernier_Coup ? '#6b4a2b' : '#2b170b');
        Trace.circle(0, 0, Rayon);
        Trace.fill();
        Trace.lineWidth = Case === this.Coup_Conseille ? 9 : 4;
        Trace.strokeColor = Teinte(
            Case === this.Coup_Conseille ? '#4fd8ff' : Jouable ? '#f2c14e' : '#6e4526',
        );
        Trace.circle(0, 0, Rayon);
        Trace.stroke();
        const Graines = this.Position_Courante.cases[Case];
        Trace.fillColor = Teinte('#b9c6a0');
        for (let i = 0; i < Math.min(Graines, 24); i++) {
            const Angle = i * 2.4,
                Ecart = Rayon * 0.75 * Math.sqrt((i + 0.5) / 24);
            Trace.circle(Ecart * Math.cos(Angle), Ecart * Math.sin(Angle), Pas * 0.055);
        }
        Trace.fill();
        this.Texte(Element, `${Graines}`, 0, 0, Pas * 0.3, '#ffffff');
        if (Jouable) this.Toucher(Element, () => this.Appliquer(Case));
    }
}

_decorator.ccclass('SongoJeu')(SongoJeu);

director.on(Director.EVENT_AFTER_SCENE_LAUNCH, () => {
    const Toile = director.getScene()?.getChildByName('Canvas');
    if (Toile && !Toile.getComponent(SongoJeu)) Toile.addComponent(SongoJeu);
});
