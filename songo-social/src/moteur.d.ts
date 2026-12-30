/** Types du moteur partagé. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Types du moteur partagé.
 * Fonctionnalités détaillées :
 * - Déclare Position, Choix_Regles et les fonctions de moteur.js
 */
export interface Position {
    cases: number[];
    scores: number[];
    joueur: number;
    sansCapture: number;
}
export interface Choix_Regles {
    simple: boolean;
    stricte: boolean;
}
export function positionInitiale(): Position;
export function coupsLegaux(p: Position, r: Choix_Regles): number[];
export function jouerCoup(p: Position, origine: number, r: Choix_Regles): Position;
export function estFinie(p: Position, r: Choix_Regles): boolean;
export function scoresFinaux(p: Position): number[];
export function vainqueur(p: Position): number;
export function choisirCoup(p: Position, profondeur: number, r: Choix_Regles): number;
