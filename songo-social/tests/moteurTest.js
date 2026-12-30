/** Conservation des 70 graines. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0. Lancer : node tests/moteurTest.js
 *
 * Essai du moteur.
 * Fonctionnalités détaillées :
 * - Joue 2000 parties et contrôle la conservation des 70 graines
 */
const m = require('../src/moteur.js');
let erreurs = 0;
for (let n = 0; n < 2000; n++) {
    const r = { simple: n % 2 === 1, stricte: n % 4 > 1 };
    let p = m.positionInitiale();
    while (!m.estFinie(p, r)) {
        const coups = m.coupsLegaux(p, r);
        p = m.jouerCoup(p, coups[Math.floor(Math.random() * coups.length)], r);
        if ([...p.cases, ...p.scores].reduce((a, b) => a + b) !== 70) erreurs++;
    }
}
console.log('erreurs', erreurs);
process.exit(erreurs ? 1 : 0);
