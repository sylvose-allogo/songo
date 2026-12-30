/**
 * Essais du jeu TikTok avec un moteur Cocos et un SDK simulés.
 * Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 * Lancer (Node 22.18 ou plus) : node tests/tiktokTest.mjs
 * Le projet Cocos est assemblé dans un dossier temporaire, puis essayé tel que Cocos le reçoit.
 *
 * Essais du jeu TikTok simulé.
 * Fonctionnalités détaillées :
 * - Assemblage, publicités, son, sauvegarde, pause, reprise et parties complètes
 */
import assert from 'node:assert/strict';
import { register } from 'node:module';
import { execFileSync } from 'node:child_process';
import { mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';

register('./crochets.mjs', import.meta.url);

const Projet = mkdtempSync(join(tmpdir(), 'songo-cocos-'));
process.on('exit', () => rmSync(Projet, { recursive: true, force: true }));
const Preparer = () =>
    execFileSync(
        process.execPath,
        [fileURLToPath(new URL('../src/preparer.js', import.meta.url)), `--sortie=${Projet}`],
        { stdio: 'pipe' },
    );
const Script = (Nom) => pathToFileURL(join(Projet, 'assets', 'scripts', Nom)).href;
Preparer();

// Un nouvel assemblage conserve la configuration modifiée par Cocos.
writeFileSync(join(Projet, 'package.json'), '{ "uuid": "cocos" }');
Preparer();
assert.equal(readFileSync(join(Projet, 'package.json'), 'utf8'), '{ "uuid": "cocos" }');
for (const Nom of ['semis', 'prise', 'fin']) {
    assert.equal(
        readFileSync(join(Projet, 'assets', 'resources', 'sons', `${Nom}.wav`)).toString(
            'ascii',
            0,
            4,
        ),
        'RIFF',
    );
}

const Stockage = new Map(),
    Annonces = [];
let Annonce_Complete = true;
function Creer_Annonce(Type) {
    let Fermer;
    return {
        onClose(a) {
            Fermer = a;
        },
        offClose() {},
        onError() {},
        offError() {},
        show() {
            Annonces.push(Type);
            queueMicrotask(() => Fermer({ isEnded: Annonce_Complete }));
            return Promise.resolve();
        },
    };
}
globalThis.TTMinis = {
    game: {
        getStorageSync: (k) => Stockage.get(k),
        setStorageSync: (k, v) => Stockage.set(k, v),
        createRewardedVideoAd: () => Creer_Annonce('recompensee'),
        createInterstitialAd: () => Creer_Annonce('interstitielle'),
    },
};

const Cocos = await import('cc');
const { Publicites } = await import(Script('Plateforme.ts'));
const { SongoJeu } = await import(Script('SongoJeu.ts'));
const Attendre = () => new Promise((r) => setTimeout(r, 5));

const Parcourir = (n) => [n, ...n.children.flatMap(Parcourir)];
const Textes = (n) =>
    Parcourir(n).flatMap((e) =>
        e.components.filter((c) => c.string !== undefined).map((c) => c.string),
    );
function Toucher(Jeu, Titre) {
    const Bouton = Parcourir(Jeu.node).find(
        (n) => n.events && n.children.some((e) => e.components.some((c) => c.string === Titre)),
    );
    assert.ok(Bouton, `bouton absent : ${Titre}`);
    Bouton.events.emettre('touche');
}
const Cases_Jouables = (Jeu) =>
    Parcourir(Jeu.node).filter((n) => n.components.some((c) => c.strokeColor) && n.children.length);

// Sans identifiant d'emplacement : aucune publicité, pas de bouton Conseil.
let Jeu = new Cocos.Node().addComponent(SongoJeu);
assert.ok(Textes(Jeu.node).includes('7e case : règle stricte'));
Toucher(Jeu, 'Moyen');
assert.ok(!Textes(Jeu.node).includes('Conseil (pub)'));

// Publicité récompensée interrompue puis complète.
Publicites.Recompensee = 'r';
Publicites.Interstitielle = 'i';
Toucher(Jeu, 'Menu');
Toucher(Jeu, 'Moyen');
Annonce_Complete = false;
Toucher(Jeu, 'Conseil (pub)');
await Attendre();
assert.equal(Jeu.Coup_Conseille, -1);
Annonce_Complete = true;
Toucher(Jeu, 'Conseil (pub)');
await Attendre();
assert.ok(Jeu.Coup_Conseille >= 0);

// Coup humain, son, sauvegarde, réponse de l'ordinateur, pause.
Jeu.Appliquer(Jeu.Coup_Conseille);
assert.equal(Jeu.Lecteur.joues.length, 1);
assert.ok(JSON.parse(Stockage.get('songo')).partie);
Cocos.game.emettre('cache');
assert.equal(Jeu.taches.length, 0);
Cocos.game.emettre('affiche');
assert.equal(Jeu.taches.length, 1);
Jeu.executer();
assert.equal(Jeu.Position_Courante.joueur, 0);

// Reprise après redémarrage et son coupé conservé.
const Enregistre = JSON.stringify(Jeu.Position_Courante);
Jeu = new Cocos.Node().addComponent(SongoJeu);
Toucher(Jeu, 'Son : activé');
Toucher(Jeu, 'Reprendre la partie');
assert.equal(JSON.stringify(Jeu.Position_Courante), Enregistre);
assert.equal(JSON.parse(Stockage.get('songo')).son, false);

// Parties complètes : 70 graines, règle stricte, publicité interstitielle au retour au menu.
const { coupsLegaux } = await import(Script('moteur.js'));
for (let n = 0; n < 200; n++) {
    Jeu.Sur_Menu = true;
    Jeu.Commencer(0);
    while (Jeu.Partie_En_Cours()) {
        const p = Jeu.Position_Courante,
            Coups = coupsLegaux(p, { simple: false, stricte: true });
        const Coup = Coups[Math.floor(Math.random() * Coups.length)];
        if (Coup % 7 === 6 && p.cases[Coup] < 8 && Coups.length > 1) {
            Jeu.Appliquer(Coup);
            assert.ok(
                Jeu.Position_Courante.scores[p.joueur] > p.scores[p.joueur],
                '7e case stricte non respectée',
            );
        } else Jeu.Appliquer(Coup);
        assert.equal(
            [...Jeu.Position_Courante.cases, ...Jeu.Position_Courante.scores].reduce(
                (a, b) => a + b,
            ),
            70,
        );
    }
}
assert.equal(JSON.parse(Stockage.get('songo')).partie, null);
Jeu.Dessiner();
Toucher(Jeu, 'Menu');
await Attendre();
assert.equal(Annonces.filter((a) => a === 'interstitielle').length, 1);
assert.equal(Cases_Jouables(Jeu).length, 0);
console.log('Jeu TikTok : tous les essais réussis');
