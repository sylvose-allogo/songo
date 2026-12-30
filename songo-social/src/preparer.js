/**
 * Assemble le projet Cocos Creator du mini jeu TikTok à partir de songo-social/src.
 * Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Fonctionnalités :
 *   - copie SongoJeu.ts, Plateforme.ts et moteur.d.ts dans assets/scripts ;
 *   - génère assets/scripts/moteur.js (module ES) à partir de moteur.js ;
 *   - génère les sons semis.wav, prise.wav et fin.wav ;
 *   - crée package.json et tsconfig.json s'ils sont absents ;
 *   - conserve la scène, les fichiers .meta et les réglages créés par Cocos.
 *
 * Usage : node src/preparer.js [--sortie=DOSSIER] [--aide]
 *   --sortie=DOSSIER  dossier du projet Cocos (défaut : songo-social/dist/cocos)
 *   --aide            affiche cette aide
 *
 * Assemblage du projet Cocos Creator.
 * Fonctionnalités détaillées :
 * - Copie les scripts, génère moteur.js et les sons
 * - Crée la configuration absente sans écraser celle de Cocos
 * - Options --sortie=DOSSIER et --aide
 */
const Fs = require('fs'),
    Path = require('path');

const Sources = __dirname;
const Sortie_Defaut = Path.resolve(Sources, '..', 'dist', 'cocos');
const Usage = 'Usage : node src/preparer.js [--sortie=DOSSIER] [--aide]';
const Frequence_Echantillonnage = 22050,
    Ecart_Notes = 0.09,
    Duree_Note = 0.12,
    Volume = 0.2;
const Sons = { semis: [330, 494], prise: [523, 659], fin: [523, 659, 784] };
const Scripts_Copies = ['SongoJeu.ts', 'Plateforme.ts', 'moteur.d.ts'];
const Configuration = {
    'package.json': {
        name: 'songo-tiktok',
        version: '1.0.0',
        creator: { version: '3.8.8' },
        author: 'Sylvose Allogo <sylvose.allogo@yahoo.com>',
        description: 'Songo (Servicegiciel Inc) : mini jeu natif TikTok (Cocos Creator)',
    },
    'tsconfig.json': {
        extends: './temp/tsconfig.cocos.json',
        compilerOptions: { strict: false, allowJs: true },
    },
};

// Sans construire.sh (qui copie déjà la sortie), écrit aussi dans logs/.
const Racine = Path.resolve(Sources, '..', '..');
const Horodatage = new Date(Date.now() - new Date().getTimezoneOffset() * 60000)
    .toISOString()
    .slice(0, 19)
    .replace('T', '_')
    .replace(/:/g, '-');
function Journal(Message) {
    const Ligne = `preparer.js : ${Message}`;
    console.log(Ligne);
    if (process.env.SONGO_JOURNAL_ACTIF) return;
    const Dossier = Path.join(Racine, 'logs');
    Fs.mkdirSync(Dossier, { recursive: true });
    const Ancien = Fs.readdirSync(Dossier)
        .filter((Nom) => /^songo-social_.*\.log$/.test(Nom))
        .sort()
        .pop();
    const Maintenant = new Date(Date.now() - new Date().getTimezoneOffset() * 60000)
        .toISOString()
        .slice(0, 19)
        .replace('T', '_')
        .replace(/:/g, '-');
    Fs.appendFileSync(
        Path.join(Dossier, Ancien || `songo-social_${Horodatage}.log`),
        `${Maintenant}   ${Ligne}\n`,
    );
}

function Module_Partage() {
    const Source = Fs.readFileSync(Path.join(Sources, 'moteur.js'), 'utf8');
    const Corps = Source.replace(/^if \(typeof module[\s\S]*?;\r?\n?/m, '');
    return (
        '// FICHIER GÉNÉRÉ par src/preparer.js : modifier songo-social/src/moteur.js\n' +
        Corps +
        'export { positionInitiale, coupsLegaux, jouerCoup, estFinie, scoresFinaux, vainqueur, choisirCoup };\n'
    );
}

/** Fichier WAV mono 16 bits : notes triangulaires qui s'éteignent. */
function Fichier_Wav(Notes) {
    const Total = Math.ceil(
        (Ecart_Notes * (Notes.length - 1) + Duree_Note) * Frequence_Echantillonnage,
    );
    const Donnees = Buffer.alloc(44 + Total * 2);
    Donnees.write('RIFF', 0);
    Donnees.writeUInt32LE(36 + Total * 2, 4);
    Donnees.write('WAVEfmt ', 8);
    Donnees.writeUInt32LE(16, 16);
    Donnees.writeUInt16LE(1, 20);
    Donnees.writeUInt16LE(1, 22);
    Donnees.writeUInt32LE(Frequence_Echantillonnage, 24);
    Donnees.writeUInt32LE(Frequence_Echantillonnage * 2, 28);
    Donnees.writeUInt16LE(2, 32);
    Donnees.writeUInt16LE(16, 34);
    Donnees.write('data', 36);
    Donnees.writeUInt32LE(Total * 2, 40);
    for (let i = 0; i < Total; i++) {
        const Instant = i / Frequence_Echantillonnage;
        let Valeur = 0;
        Notes.forEach((Hertz, Rang) => {
            const t = Instant - Rang * Ecart_Notes;
            if (t < 0 || t > Duree_Note) return;
            const Triangle = 4 * Math.abs(((t * Hertz) % 1) - 0.5) - 1;
            Valeur += Triangle * Volume * Math.pow(0.005, t / Duree_Note) * Math.min(1, t / 0.005);
        });
        Donnees.writeInt16LE(Math.round(Math.max(-1, Math.min(1, Valeur)) * 32767), 44 + i * 2);
    }
    return Donnees;
}

function Ecrire(Chemin, Contenu) {
    Fs.mkdirSync(Path.dirname(Chemin), { recursive: true });
    Fs.writeFileSync(Chemin, Contenu);
    Journal(`écrit ${Chemin}`);
}

function Assembler(Sortie) {
    Journal(`assemblage vers ${Sortie}`);
    const Scripts = Path.join(Sortie, 'assets', 'scripts');
    for (const Nom of Scripts_Copies) {
        Ecrire(Path.join(Scripts, Nom), Fs.readFileSync(Path.join(Sources, Nom)));
    }
    Ecrire(Path.join(Scripts, 'moteur.js'), Module_Partage());
    for (const [Nom, Notes] of Object.entries(Sons)) {
        Ecrire(Path.join(Sortie, 'assets', 'resources', 'sons', `${Nom}.wav`), Fichier_Wav(Notes));
    }
    for (const [Nom, Contenu] of Object.entries(Configuration)) {
        const Chemin = Path.join(Sortie, Nom);
        if (!Fs.existsSync(Chemin)) Ecrire(Chemin, JSON.stringify(Contenu, null, 4) + '\n');
    }
}

function Principal(Arguments) {
    if (Arguments.includes('--aide')) {
        console.log(Usage);
        return 0;
    }
    let Sortie = Sortie_Defaut;
    for (const Argument of Arguments) {
        if (!/^--sortie=./.test(Argument)) {
            console.error(`Option inconnue : ${Argument}\n${Usage}`);
            return 1;
        }
        Sortie = Path.resolve(Argument.slice('--sortie='.length));
    }
    Assembler(Sortie);
    console.log(`Projet Cocos prêt : ${Sortie}`);
    return 0;
}

process.exitCode = Principal(process.argv.slice(2));
