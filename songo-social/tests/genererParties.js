/** Parité des règles JavaScript et Java. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Génération de parties.
 * Fonctionnalités détaillées :
 * - Produit 8000 parties avec leurs coups légaux pour la comparaison avec Java
 */
const m = require('../src/moteur.js');
for (let n = 0; n < 8000; n++) {
    const r = { simple: n % 2 === 1, stricte: n % 4 > 1 };
    let p = m.positionInitiale(),
        coups = [];
    const trace = [];
    while (!m.estFinie(p, r)) {
        const l = m.coupsLegaux(p, r),
            c = l[Math.floor(Math.random() * l.length)];
        trace.push(`${c}:${l}`);
        p = m.jouerCoup(p, c, r);
        trace.push(`${p.cases}/${p.scores}`);
    }
    console.log(`${r.simple}|${r.stricte}|${trace.join(';')}`);
}
