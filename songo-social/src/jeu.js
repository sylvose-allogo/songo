/** Affichage et commandes sur canvas. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Jeu sur canvas (web, Facebook, YouTube).
 * Fonctionnalités détaillées :
 * - Menu : facile, moyen, difficile ou à deux ; choix des règles et du son
 * - Plateau adapté au portrait et au paysage
 * - Sons, sauvegarde et reprise de la partie
 * - Publicité interstitielle selon la plateforme, au plus une par minute
 * - Pause et reprise selon la plateforme
 */
const toile = document.getElementById('toile'),
    ctx = toile.getContext('2d');
const journal = (message) =>
    console.info(`${new Date().toISOString()} [songo-social] jeu.js : ${message}`);
const MODES = [
    ['Facile', 2],
    ['Moyen', 4],
    ['Difficile', 6],
    ['À deux', 0],
];
let ecran = 'menu',
    position,
    profondeur = 4,
    regles = { simple: false, stricte: false },
    zones = [],
    dernier = -1,
    enPause = false,
    minuterie;

// Identifiant de placement interstitiel Facebook (vide : aucune publicité).
const PLACEMENT_FACEBOOK = '',
    CLE = 'songo',
    DELAI_PUBLICITE = 60000;
let son = true,
    sonPlateforme = true,
    audio,
    sauvegarde = null,
    dernierePublicite = 0;

function jouerSon(frequences) {
    journal('Son');
    if (!son || !sonPlateforme || enPause) return;
    audio ||= new (window.AudioContext || window.webkitAudioContext)();
    audio.resume();
    frequences.forEach((f, i) => {
        const o = audio.createOscillator(),
            v = audio.createGain(),
            t = audio.currentTime + i * 0.09;
        o.type = 'triangle';
        o.frequency.value = f;
        v.gain.setValueAtTime(0.2, t);
        v.gain.exponentialRampToValueAtTime(0.001, t + 0.12);
        o.connect(v).connect(audio.destination);
        o.start(t);
        o.stop(t + 0.12);
    });
}
async function charger() {
    journal('Chargement de la sauvegarde');
    try {
        const d = window.ytgame?.IN_PLAYABLES_ENV
            ? await ytgame.game.loadData()
            : window.FBInstant
              ? (await FBInstant.player.getDataAsync([CLE]))[CLE]
              : localStorage.getItem(CLE);
        const s = d ? JSON.parse(d) : null;
        if (s) {
            son = s.son;
            regles = s.regles;
            sauvegarde = s.partie;
        }
    } catch (e) {
        console.warn('Sauvegarde illisible', e);
    }
}
async function sauver() {
    journal('Sauvegarde');
    const d = JSON.stringify({ son, regles, partie: sauvegarde });
    try {
        if (window.ytgame?.IN_PLAYABLES_ENV) await ytgame.game.saveData(d);
        else if (window.FBInstant) await FBInstant.player.setDataAsync({ [CLE]: d });
        else localStorage.setItem(CLE, d);
    } catch (e) {
        console.warn('Sauvegarde impossible', e);
    }
}
async function publicite() {
    journal('Publicité demandée');
    if (Date.now() - dernierePublicite < DELAI_PUBLICITE) return;
    dernierePublicite = Date.now();
    try {
        if (window.ytgame?.IN_PLAYABLES_ENV) await ytgame.ads.requestInterstitialAd();
        else if (window.FBInstant && PLACEMENT_FACEBOOK) {
            const annonce = await FBInstant.getInterstitialAdAsync(PLACEMENT_FACEBOOK);
            await annonce.loadAsync();
            await annonce.showAsync();
        }
    } catch (e) {
        console.warn('Publicité indisponible', e);
    }
}
function quitter() {
    journal('Retour au menu');
    clearTimeout(minuterie);
    ecran = 'menu';
    if (estFinie(position, regles)) publicite();
}
function reprendre() {
    journal('Reprise de la partie');
    ({ position, profondeur, regles, dernier } = sauvegarde);
    ecran = 'partie';
    tourOrdinateur();
}

function boite(x, y, l, h, couleur, rayon = 12) {
    ctx.fillStyle = couleur;
    ctx.beginPath();
    ctx.roundRect(x, y, l, h, rayon);
    ctx.fill();
}
function texte(t, x, y, taille, couleur = '#f6ead2') {
    ctx.fillStyle = couleur;
    ctx.font = `700 ${taille}px Georgia, serif`;
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(t, x, y);
}
function bouton(t, x, y, l, h, action) {
    boite(x, y, l, h, '#a84b22');
    texte(t, x + l / 2, y + h / 2, Math.min(h * 0.45, l / 9));
    zones.push({ x, y, l, h, action });
}
function dessiner() {
    const L = innerWidth,
        H = innerHeight,
        u = Math.min(L, H),
        d = devicePixelRatio || 1;
    toile.width = L * d;
    toile.height = H * d;
    ctx.setTransform(d, 0, 0, d, 0, 0);
    boite(0, 0, L, H, '#14392f', 0);
    zones = [];
    if (ecran === 'menu') {
        const l = Math.min(L * 0.8, 360),
            h = Math.min(H / 13, 52),
            x = (L - l) / 2;
        texte('Songo', L / 2, H * 0.1, u * 0.12);
        const choix = [
            ...(sauvegarde ? [['Reprendre la partie', reprendre]] : []),
            [
                regles.simple ? 'Règles : initiation' : 'Règles : songo',
                () => {
                    regles = { ...regles, simple: !regles.simple };
                    sauver();
                },
            ],
            [
                regles.stricte ? '7e case : stricte' : '7e case : normale',
                () => {
                    regles = { ...regles, stricte: !regles.stricte };
                    sauver();
                },
            ],
            [
                son ? 'Son : activé' : 'Son : coupé',
                () => {
                    son = !son;
                    sauver();
                },
            ],
            ...MODES.map(([nom, p]) => [nom, () => commencer(p)]),
        ];
        choix.forEach(([nom, action], i) => bouton(nom, x, H * 0.2 + i * (h + 8), l, h, action));
        return;
    }
    const debout = H > L,
        fini = estFinie(position, regles);
    const coups = fini || estOrdinateur() ? [] : coupsLegaux(position, regles);
    const pas = debout ? Math.min(L / 2.4, (H * 0.7) / 7) : Math.min(L / 7.4, (H * 0.6) / 2);
    const x0 = (L - pas * (debout ? 2 : 7)) / 2,
        y0 = (H - pas * (debout ? 7 : 2)) / 2;
    boite(x0 - 6, y0 - 6, pas * (debout ? 2 : 7) + 12, pas * (debout ? 7 : 2) + 12, '#4a2a16', 24);
    for (let c = 0; c < 14; c++) {
        const rang = c % 7,
            haut = c >= 7;
        const col = debout ? (haut ? 0 : 1) : haut ? 6 - rang : rang;
        const lig = debout ? (haut ? rang : 6 - rang) : haut ? 0 : 1;
        const x = x0 + col * pas,
            y = y0 + lig * pas,
            cx = x + pas / 2,
            cy = y + pas / 2,
            r = pas * 0.44;
        const jouable = coups.includes(c);
        ctx.beginPath();
        ctx.arc(cx, cy, r, 0, 7);
        ctx.fillStyle = c === dernier ? '#6b4a2b' : '#2b170b';
        ctx.fill();
        ctx.lineWidth = 3;
        ctx.strokeStyle = jouable ? '#f2c14e' : '#6e4526';
        ctx.stroke();
        const g = position.cases[c];
        for (let i = 0; i < Math.min(g, 24); i++) {
            const a = i * 2.4,
                e = r * 0.75 * Math.sqrt((i + 0.5) / 24);
            ctx.beginPath();
            ctx.arc(cx + e * Math.cos(a), cy + e * Math.sin(a), pas * 0.055, 0, 7);
            ctx.fillStyle = '#b9c6a0';
            ctx.fill();
        }
        texte(g, cx, cy, pas * 0.3, '#fff');
        if (jouable) zones.push({ x, y, l: pas, h: pas, action: () => appliquer(c) });
    }
    const noms = ['Joueur 1', profondeur ? 'Ordinateur' : 'Joueur 2'];
    const scores = fini ? scoresFinaux(position) : position.scores;
    texte(`${noms[1]} : ${scores[1]}`, L / 2, y0 / 2, u * 0.055);
    const g = fini ? vainqueur(position) : -1;
    const etat = fini
        ? g < 0
            ? 'Partie nulle'
            : `${noms[g]} gagne`
        : `Au tour : ${noms[position.joueur]}`;
    const bas = y0 + pas * (debout ? 7 : 2),
        reste = H - bas;
    texte(`${noms[0]} : ${scores[0]}`, L / 2, bas + reste * 0.22, u * 0.055);
    texte(etat, L / 2, bas + reste * 0.48, u * 0.045, '#f2c14e');
    bouton('Menu', L / 2 - 60, bas + reste * 0.65, 120, Math.min(reste * 0.3, 44), quitter);
}
const estOrdinateur = () => profondeur > 0 && position.joueur === 1;
function commencer(p) {
    journal('Nouvelle partie');
    profondeur = p;
    position = positionInitiale();
    dernier = -1;
    ecran = 'partie';
    memoriser();
}
function memoriser() {
    sauvegarde = estFinie(position, regles) ? null : { position, profondeur, regles, dernier };
    sauver();
}
function tourOrdinateur() {
    clearTimeout(minuterie);
    if (enPause || ecran !== 'partie' || !estOrdinateur() || estFinie(position, regles)) return;
    minuterie = setTimeout(() => {
        appliquer(choisirCoup(position, profondeur, regles));
        dessiner();
    }, 800);
}
function appliquer(c) {
    journal(`Coup joué : case ${c}`);
    position = jouerCoup(position, c, regles);
    dernier = c;
    jouerSon(
        estFinie(position, regles) ? [523, 659, 784] : position.sansCapture ? [220] : [330, 494],
    );
    memoriser();
    tourOrdinateur();
}
toile.addEventListener('pointerdown', (e) => {
    const z = zones.find(
        (z) =>
            e.clientX >= z.x &&
            e.clientX <= z.x + z.l &&
            e.clientY >= z.y &&
            e.clientY <= z.y + z.h,
    );
    if (z && !enPause) {
        z.action();
        dessiner();
    }
});
addEventListener('resize', dessiner);

async function demarrer() {
    journal('Démarrage du jeu');
    const yt = window.ytgame,
        fb = window.FBInstant;
    if (fb) {
        await fb.initializeAsync();
        fb.setLoadingProgress(100);
        await fb.startGameAsync();
    }
    await charger();
    dessiner();
    if (yt?.IN_PLAYABLES_ENV) {
        yt.game.firstFrameReady();
        sonPlateforme = yt.system.isAudioEnabled();
        yt.system.onAudioEnabledChange((actif) => {
            sonPlateforme = actif;
        });
        yt.system.onPause(() => {
            enPause = true;
            clearTimeout(minuterie);
        });
        yt.system.onResume(() => {
            enPause = false;
            tourOrdinateur();
        });
        yt.game.gameReady();
    }
}
demarrer();
