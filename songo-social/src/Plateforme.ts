/**
 * Accès à TikTok : sauvegarde et publicité. Hors TikTok (aperçu Cocos),
 * la sauvegarde passe par sys.localStorage et la publicité est absente.
 * Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Accès à TikTok.
 * Fonctionnalités détaillées :
 * - Lit et écrit la sauvegarde
 * - Publicité récompensée et interstitielle (au plus une par minute)
 * - Fonctionne hors TikTok avec sys.localStorage, sans publicité
 */
import { sys } from 'cc';

// Identifiants des emplacements du portail développeur (vide : publicité désactivée).
export const Publicites = { Recompensee: '', Interstitielle: '' };

const Cle_Sauvegarde = 'songo';
const Delai_Interstitielle = 60000;
let Derniere_Interstitielle = 0;

const journal = (message: string) =>
    console.info(`${new Date().toISOString()} [songo-social] Plateforme.ts : ${message}`);
const Jeu_TikTok = (): any => (globalThis as any).TTMinis?.game;

export function Lire_Sauvegarde(): any {
    journal('Lecture de la sauvegarde');
    try {
        const Jeu = Jeu_TikTok();
        const Texte = Jeu
            ? Jeu.getStorageSync(Cle_Sauvegarde)
            : sys.localStorage.getItem(Cle_Sauvegarde);
        return Texte ? JSON.parse(Texte) : null;
    } catch (Erreur) {
        console.warn('Sauvegarde illisible', Erreur);
        return null;
    }
}

export function Ecrire_Sauvegarde(Donnees: object): void {
    journal('Écriture de la sauvegarde');
    try {
        const Jeu = Jeu_TikTok(),
            Texte = JSON.stringify(Donnees);
        if (Jeu) Jeu.setStorageSync(Cle_Sauvegarde, Texte);
        else sys.localStorage.setItem(Cle_Sauvegarde, Texte);
    } catch (Erreur) {
        console.warn('Sauvegarde impossible', Erreur);
    }
}

export function Recompense_Disponible(): boolean {
    return !!Publicites.Recompensee && typeof Jeu_TikTok()?.createRewardedVideoAd === 'function';
}

/** Affiche une annonce ; chaque instance ne sert qu'une fois. Résout true si elle a été vue en entier. */
function Montrer_Annonce(Annonce: any): Promise<boolean> {
    journal('Affichage d’une annonce');
    return new Promise((Resoudre) => {
        const Terminer = (Vue_En_Entier: boolean) => {
            Annonce.offClose(Fermeture);
            Annonce.offError(Echec);
            Resoudre(Vue_En_Entier);
        };
        const Fermeture = (Resultat: any) => Terminer(!!Resultat?.isEnded);
        const Echec = (Erreur: any) => {
            console.warn('Publicité indisponible', Erreur);
            Terminer(false);
        };
        Annonce.onClose(Fermeture);
        Annonce.onError(Echec);
        Annonce.show().catch(Echec);
    });
}

export async function Publicite_Recompensee(): Promise<boolean> {
    journal('Publicité récompensée demandée');
    if (!Recompense_Disponible()) return false;
    try {
        return await Montrer_Annonce(
            Jeu_TikTok().createRewardedVideoAd({ adUnitId: Publicites.Recompensee }),
        );
    } catch (Erreur) {
        console.warn('Publicité indisponible', Erreur);
        return false;
    }
}

/** Au plus une annonce interstitielle par minute. */
export async function Publicite_Interstitielle(): Promise<void> {
    journal('Publicité interstitielle demandée');
    const Jeu = Jeu_TikTok();
    if (
        !Publicites.Interstitielle ||
        typeof Jeu?.createInterstitialAd !== 'function' ||
        Date.now() - Derniere_Interstitielle < Delai_Interstitielle
    )
        return;
    Derniere_Interstitielle = Date.now();
    try {
        await Montrer_Annonce(Jeu.createInterstitialAd({ adUnitId: Publicites.Interstitielle }));
    } catch (Erreur) {
        console.warn('Publicité indisponible', Erreur);
    }
}
