# Conception détaillée

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/DESIGN.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

## Modèle

`Position` : `cases[14]`, `scores[2]`, `joueur` (0 ou 1), `coupsSansCapture`. Les tableaux sont copiés à l'entrée et à la sortie. Cases 0 à 6 : joueur 1 ; 7 à 13 : joueur 2 ; affichage de 1 à 7.

```mermaid
classDiagram
    class Regles {<<interface>>}
    class ReglesAbstraites {<<abstract>>}
    class FiltreCoups {<<interface>>}
    class Joueur {<<interface>>}
    class Vue {<<interface>>}
    class SaisieParClic {<<interface>>}
    Regles <|.. ReglesAbstraites
    ReglesAbstraites <|-- ReglesSongo
    ReglesAbstraites <|-- ReglesSimplifiees
    ReglesAbstraites o-- FiltreCoups
    ReglesAbstraites --> RegleCapture
    FiltreCoups <|.. FiltreSolidarite
    FiltreCoups <|.. FiltreSeptiemeCase
    FiltreCoups <|.. FiltreSeptiemeStricte
    Joueur <|.. JoueurHumain
    Joueur <|.. JoueurGraphique
    Joueur <|.. JoueurOrdinateur
    Joueur <|.. JoueurGlouton
    Vue <|.. VueConsole
    Vue <|.. VueGraphique
    SaisieParClic <|.. PanneauSongo
    Partie --> Regles
    Partie --> Joueur
    Partie --> Vue
```

*FIG-0003 : principales classes.*

## Contrats

| Interface | Opérations |
|---|---|
| `Regles` | `coupsLegaux`, `jouerCoup`, `estFinie`, `scoresFinaux`, `vainqueur` (-1 : nulle) |
| `Joueur` | `choisir(Position)` : case légale ou `ABANDON` (-1) |
| `Vue` | `afficher`, `demander`, `message` |
| `FiltreCoups` | `filtrer(Position, coups)` |
| `SaisieParClic` | `attendreClic(permises)` : -1 si fermeture |

`jouerCoup` ne valide pas la légalité : l'appelant doit choisir parmi `coupsLegaux`.

## Algorithmes

**Coups permis** : cases non vides du camp au trait, puis filtres dans l'ordre : solidarité, 7e case (songo seulement), 7e case stricte (option).

**Application d'un coup** (`ReglesAbstraites.jouerCoup`, patron de méthode) :

1. Vider la case d'origine.
2. Si `cedeLesGraines` (7e case de 1 ou 2 graines) : créditer l'adversaire et terminer le tour.
3. Semer (`semer`, propre à la variante).
4. Capturer (`RegleCapture`) et mettre à jour le compteur sans capture.
5. Retourner une nouvelle `Position`.

**Ordinateur** : negamax avec élagage alpha-bêta. Feuille : différence des captures. Fin de partie : +1000, -1000 ou 0. À valeur égale, le premier coup est gardé.

**Glouton** : maximise l'écart de score gagné sur un seul coup.

## Déroulement web

```mermaid
sequenceDiagram
    participant C as Client web
    participant A as Controleur
    participant S as ServiceParties
    participant R as Regles
    C->>A: POST /api/parties
    A->>S: creer(demande)
    S-->>C: Etat
    C->>A: POST /api/parties/{id}/coups/{case}
    A->>S: jouer(id, case)
    S->>R: coupsLegaux puis jouerCoup
    S-->>C: Etat (ou 404, 409)
    opt tourOrdinateur
        C->>A: POST /api/parties/{id}/ordinateur (après 700 ms)
        A->>S: jouerOrdinateur(id)
        S-->>C: Etat
    end
```

*FIG-0004 : un tour de jeu sur le web.*

## Données et erreurs

- `Demande` et `Etat` sont des `record` ; voir le [Swagger](../swagger/openapi.yaml).
- `NoSuchElementException` → 404 ; `IllegalStateException` → 409, sans corps.
- Les interfaces web affichent le même message pour toute erreur : « Le serveur n'a pas répondu ».
- Option invalide : `IllegalArgumentException`, aide affichée, code 1.

## Points de conception à revoir

Voir les anomalies ANO-01 à ANO-05 dans [TEST_PLAN.md](TEST_PLAN.md).

## Jeu pour les réseaux sociaux

`moteur.js` représente la position par un objet (`cases`, `scores`, `joueur`, `sansCapture`) que `jouerCoup` ne modifie pas. `jeu.js` redessine le canvas après chaque action, l'ordinateur jouant après 800 ms. Pause et reprise sont gérées pour YouTube. Les sons sont produits par Web Audio. La sauvegarde (JSON) passe par le SDK YouTube, les données du joueur Facebook ou `localStorage`. La publicité utilise les SDK des plateformes.

## Mini jeu TikTok

`SongoJeu` dessine le menu et le plateau avec `Graphics` et `Label`. `Plateforme` isole `TTMinis.game` (stockage et publicités). La règle stricte est une constante. L'ordinateur et les commandes sont suspendus pendant une publicité ou en arrière-plan.
