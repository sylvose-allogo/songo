/**
 * Interface React : plateau, choix contre l’ordinateur, variante, glouton et 7e case stricte ; appelle l’API REST.
 *
 * <p>Fichier : songo-react/src/main.jsx<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 *
 * Interface React.
 * Fonctionnalités détaillées :
 * - Plateau de 14 cases et scores
 * - Options : contre l'ordinateur, variante simple, glouton, 7e case stricte
 * - Nouvelle partie, coups du joueur et réponse différée de l'ordinateur
 * - Message si le serveur ne répond pas
 * - Envoie ses actions au journal songo-react
 */
import { useEffect, useState } from 'react';
import { createRoot } from 'react-dom/client';
import './styles.css';

// Journal : envoyé à songo-web, qui écrit logs/songo-react_DATE.log.
const journal = (message) => {
    const texte = 'main.jsx : ' + message;
    console.info(texte);
    fetch('/api/journal/react', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ message: texte }),
    }).catch(() => console.warn('Journal non transmis'));
};

const appeler = async (chemin, corps) => {
    const reponse = await fetch('/api/parties' + chemin, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: corps && JSON.stringify(corps),
    });
    if (!reponse.ok) throw new Error();
    const etat = await reponse.json();
    journal(`Réponse reçue : scores ${etat.scores.join('-')}, finie ${etat.finie}`);
    return etat;
};

const OPTIONS = [
    ['contreOrdinateur', 'Contre l’ordinateur'],
    ['simple', 'Variante simple'],
    ['glouton', 'Ordinateur glouton'],
    ['septiemeStricte', '7e case stricte'],
];
const RANGEES = [
    [7, 8, 9, 10, 11, 12, 13],
    [6, 5, 4, 3, 2, 1, 0],
];

function App() {
    const [options, setOptions] = useState({
        contreOrdinateur: true,
        simple: false,
        glouton: false,
        septiemeStricte: false,
    });
    const [etat, setEtat] = useState(null);
    const [erreur, setErreur] = useState('');
    const [attente, setAttente] = useState(false);

    const demander = async (chemin, corps) => {
        setAttente(true);
        setErreur('');
        journal(chemin ? `Demande ${chemin}` : 'Nouvelle partie demandée');
        try {
            setEtat(await appeler(chemin, corps));
        } catch {
            journal('Échec de la demande');
            setErreur('Le serveur n’a pas répondu. Lancez une nouvelle partie.');
        }
        setAttente(false);
    };

    useEffect(() => {
        demander('', options);
    }, []);
    useEffect(() => {
        if (!etat?.tourOrdinateur) return;
        const minuterie = setTimeout(() => demander(`/${etat.id}/ordinateur`), 700);
        return () => clearTimeout(minuterie);
    }, [etat]);

    const statut = !etat
        ? 'Chargement…'
        : etat.finie
          ? etat.vainqueur < 0
              ? 'Partie nulle'
              : `Victoire du joueur ${etat.vainqueur + 1}`
          : etat.tourOrdinateur
            ? 'L’ordinateur réfléchit…'
            : `Au tour du joueur ${etat.joueur + 1}`;

    return (
        <main>
            <h1>Songo</h1>
            <fieldset>
                {OPTIONS.map(([cle, nom]) => (
                    <label key={cle}>
                        <input
                            type="checkbox"
                            checked={options[cle]}
                            onChange={(e) => {
                                journal(`Option ${cle} : ${e.target.checked}`);
                                setOptions({ ...options, [cle]: e.target.checked });
                            }}
                        />{' '}
                        {nom}
                    </label>
                ))}
                <button disabled={attente} onClick={() => demander('', options)}>
                    Nouvelle partie
                </button>
            </fieldset>
            <p role="status">{erreur || statut}</p>
            {etat && (
                <>
                    <p>Joueur 2 (haut) : {etat.scores[1]} graines</p>
                    <div className="plateau">
                        {RANGEES.flat().map((i) => (
                            <button
                                key={i}
                                className="case"
                                aria-label={`Joueur ${i < 7 ? 1 : 2}, case ${(i % 7) + 1}, ${etat.cases[i]} graines`}
                                disabled={
                                    attente || etat.tourOrdinateur || !etat.coupsPermis.includes(i)
                                }
                                onClick={() => demander(`/${etat.id}/coups/${i}`)}
                            >
                                {etat.cases[i]}
                            </button>
                        ))}
                    </div>
                    <p>Joueur 1 (bas) : {etat.scores[0]} graines</p>
                </>
            )}
        </main>
    );
}

journal('Démarrage de l’application');
createRoot(document.getElementById('root')).render(<App />);
