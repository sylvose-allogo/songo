/** Résout « cc » vers la simulation et les imports sans extension. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Résolution des modules pour les essais.
 * Fonctionnalités détaillées :
 * - Redirige « cc » vers la simulation et résout les imports sans extension
 */
export async function resolve(Cible, Contexte, Suivant) {
    if (Cible === 'cc')
        return { url: new URL('./cc-simule.mjs', import.meta.url).href, shortCircuit: true };
    if (Cible === './Plateforme') return Suivant('./Plateforme.ts', Contexte);
    return Suivant(Cible, Contexte);
}
export async function load(Url, Contexte, Suivant) {
    const Partage = Url.endsWith('/assets/scripts/moteur.js');
    return Suivant(Url, Partage ? { ...Contexte, format: 'module' } : Contexte);
}
