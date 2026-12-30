/** Règles du Songo, portées de songo-jeu (Java). Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Moteur JavaScript, porté du moteur Java.
 * Fonctionnalités détaillées :
 * - Position initiale, coups légaux, semis, captures et fin de partie
 * - Variante initiation et 7e case stricte
 * - Scores finaux et vainqueur
 * - Ordinateur negamax avec élagage alpha-bêta
 */
const COTE = 7,
    TOTAL = 14,
    VICTOIRE = 40,
    LIMITE = 200;
const positionInitiale = () => ({
    cases: Array(TOTAL).fill(5),
    scores: [0, 0],
    joueur: 0,
    sansCapture: 0,
});
const grainesDe = (p, q) => p.cases.slice(q * COTE, (q + 1) * COTE).reduce((a, b) => a + b, 0);
const estFaible = (p, c) => c % COTE === COTE - 1 && p.cases[c] <= 2;
function transmises(p, c) {
    const g = p.cases[c];
    return g >= TOTAL
        ? COTE + g - (TOTAL - 1)
        : Math.max(0, Math.min(COTE, g - (COTE - 1 - (c % COTE))));
}
function coupsLegaux(p, r) {
    let coups = [...Array(COTE).keys()]
        .map((i) => i + p.joueur * COTE)
        .filter((c) => p.cases[c] > 0);
    if (grainesDe(p, 1 - p.joueur) === 0) {
        const exige = Math.max(
            1,
            Math.min(Math.max(0, ...coups.map((c) => transmises(p, c))), COTE),
        );
        coups = coups.filter((c) => transmises(p, c) >= exige);
    }
    if (!r.simple && coups.length > 1) coups = coups.filter((c) => !estFaible(p, c));
    if (r.stricte && coups.length > 1) {
        const moi = p.joueur;
        coups = coups.filter(
            (c) =>
                c % COTE !== COTE - 1 ||
                p.cases[c] >= 8 ||
                jouerCoup(p, c, { simple: r.simple }).scores[moi] > p.scores[moi],
        );
    }
    return coups;
}
function jouerCoup(p, origine, r) {
    const moi = p.joueur,
        autre = 1 - moi,
        cases = [...p.cases],
        scores = [...p.scores];
    let graines = cases[origine],
        derniere = origine,
        grenier = false;
    cases[origine] = 0;
    if (!r.simple && estFaible(p, origine)) {
        scores[autre] += graines;
        return { cases, scores, joueur: autre, sansCapture: 0 };
    }
    if (r.simple) {
        while (graines > 0) {
            derniere = (derniere + 1) % TOTAL;
            if (derniere !== origine) {
                cases[derniere]++;
                graines--;
            }
        }
    } else {
        const tour = Math.min(graines, TOTAL - 1);
        for (let i = 0; i < tour; i++) cases[(derniere = (derniere + 1) % TOTAL)]++;
        for (let i = 0; i < graines - tour; i++) cases[(derniere = autre * COTE + (i % COTE))]++;
        grenier = graines > tour;
    }
    const premiere = autre * COTE;
    let prise = 0;
    if (derniere === premiere) {
        if (grenier) {
            cases[derniere]--;
            prise = 1;
        }
    } else if (Math.floor(derniere / COTE) === autre) {
        const apres = [...cases];
        for (let c = derniere; c >= premiere && apres[c] >= 2 && apres[c] <= 4; c--) {
            prise += apres[c];
            apres[c] = 0;
        }
        if (apres.slice(premiere, premiere + COTE).some((g) => g > 0))
            cases.splice(0, TOTAL, ...apres);
        else prise = 0;
    }
    scores[moi] += prise;
    return { cases, scores, joueur: autre, sansCapture: prise ? 0 : p.sansCapture + 1 };
}
const estFinie = (p, r) =>
    Math.max(...p.scores) >= VICTOIRE ||
    p.sansCapture >= LIMITE ||
    grainesDe(p, 0) + grainesDe(p, 1) < 10 ||
    coupsLegaux(p, r).length === 0;
const scoresFinaux = (p) =>
    Math.max(...p.scores) >= VICTOIRE ? p.scores : p.scores.map((s, q) => s + grainesDe(p, q));
function vainqueur(p) {
    const [a, b] = scoresFinaux(p);
    return a >= VICTOIRE && a > b ? 0 : b >= VICTOIRE && b > a ? 1 : -1;
}
function evaluer(p, reste, alpha, beta, r) {
    if (estFinie(p, r)) {
        const g = vainqueur(p);
        return g < 0 ? 0 : g === p.joueur ? 1000 : -1000;
    }
    if (reste === 0) return p.scores[p.joueur] - p.scores[1 - p.joueur];
    for (const c of coupsLegaux(p, r)) {
        alpha = Math.max(alpha, -evaluer(jouerCoup(p, c, r), reste - 1, -beta, -alpha, r));
        if (alpha >= beta) break;
    }
    return alpha;
}
function choisirCoup(p, profondeur, r) {
    let meilleur = -1,
        maximum = -10000;
    for (const c of coupsLegaux(p, r)) {
        const v = -evaluer(jouerCoup(p, c, r), profondeur - 1, -10000, -maximum, r);
        if (v > maximum) {
            maximum = v;
            meilleur = c;
        }
    }
    return meilleur;
}
if (typeof module !== 'undefined')
    module.exports = {
        positionInitiale,
        coupsLegaux,
        jouerCoup,
        estFinie,
        scoresFinaux,
        vainqueur,
        choisirCoup,
    };
