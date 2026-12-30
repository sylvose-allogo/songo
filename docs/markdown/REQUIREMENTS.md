# Exigences

| Identification | |
|---|---|
| Organisation | Servicegiciel Inc |
| Projet | Songo |
| Fichier | `docs/REQUIREMENTS.md` |
| Auteur | Sylvose Allogo |
| E-mail | sylvose.allogo@yahoo.com |
| Date | 2026-12-29 |
| Version | 1.0.0 |
| Statut | Brouillon, à relire |

Exigences **reconstituées à partir du code, des tests et des ReadMe** de la version 1.0.0. Elles décrivent le comportement observé et restent à approuver.

## Acteurs

| Acteur | Usage |
|---|---|
| Joueur en console ou Swing | Joue à deux ou contre l'ordinateur |
| Joueur web | Joue dans le navigateur (Angular ou React) |
| Développeur | Construit, teste et étend le projet |

## Exigences fonctionnelles

| ID | Exigence |
|---|---|
| REQ-FUNC-0001 | Plateau de 14 cases (7 par joueur), 5 graines par case ; les 70 graines sont conservées (plateau + captures). |
| REQ-FUNC-0002 | Semis une graine par case ; à 14 graines ou plus, un tour sans la case d'origine puis le surplus chez l'adversaire (variante songo). |
| REQ-FUNC-0003 | Prise si la dernière graine tombe chez l'adversaire dans une case de 2 à 4 graines, avec chaîne vers les cases précédentes. |
| REQ-FUNC-0004 | La première case adverse n'est pas prise seule ; en fin de grand tour, une graine y est prise. |
| REQ-FUNC-0005 | Grand chelem : aucune prise si elle viderait tout le camp adverse. |
| REQ-FUNC-0006 | 7e case avec 1 ou 2 graines interdite sauf contrainte ; les graines vont alors à l'adversaire. |
| REQ-FUNC-0007 | Solidarité : si le camp adverse est vide, lui donner au moins 7 graines, sinon le maximum possible. |
| REQ-FUNC-0008 | Fin de partie : objectif atteint, moins de 10 graines, aucun coup permis ou limite de coups sans capture. |
| REQ-FUNC-0009 | Scores finaux et vainqueur ; partie nulle si personne n'atteint l'objectif avec l'avantage. |
| REQ-FUNC-0010 | Variante simple : ni grenier ni interdit de la 7e case. |
| REQ-FUNC-0011 | Option 7e case stricte : au moins 8 graines, capture ou contrainte. |
| REQ-FUNC-0012 | Ordinateur alpha-bêta (negamax), profondeur 1 à 10. |
| REQ-FUNC-0013 | Ordinateur glouton : meilleur gain immédiat. |
| REQ-FUNC-0014 | Joueur console : coups permis proposés, nouvelle demande si saisie invalide, q pour quitter. |
| REQ-FUNC-0015 | Interface Swing : seules les cases permises sont cliquables ; fermer la fenêtre abandonne. |
| REQ-FUNC-0016 | Options en ligne de commande avec valeurs par défaut et bornes ; option inconnue refusée. |
| REQ-FUNC-0017 | Option invalide : message, aide et code de retour 1. |
| REQ-FUNC-0018 | --aide affiche toutes les options. |
| REQ-FUNC-0019 | --test vérifie les règles puis quitte. |
| REQ-FUNC-0020 | Boucle de partie : joueur qui commence au choix, annonce du résultat ou de l'abandon. |
| REQ-FUNC-0021 | API : créer une partie avec ses quatre réglages. |
| REQ-FUNC-0022 | API : jouer un coup humain ; refus (409) d'un coup non permis. |
| REQ-FUNC-0023 | API : faire jouer l'ordinateur à son tour seulement. |
| REQ-FUNC-0024 | API : partie inconnue → 404. |
| REQ-FUNC-0025 | Au plus 500 parties en mémoire ; la moins récemment utilisée est retirée. |
| REQ-FUNC-0026 | Interfaces web Angular et React servies sous /angular/ et /react/. |
| REQ-FUNC-0027 | Un journal horodaté par lancement, dans logs/. |
| REQ-FUNC-0028 | Un journal des messages de test par module testé (songo-jeu, songo-web). |

| REQ-FUNC-0029 | Jeu dans le navigateur, à deux ou contre l'ordinateur, sans serveur (`songo-social`). |
| REQ-FUNC-0030 | Paquets pour Facebook Instant Games et YouTube Playables. |
| REQ-FUNC-0031 | `songo-social` : effets sonores pouvant être coupés. |
| REQ-FUNC-0032 | `songo-social` : sauvegarde et reprise de la partie et des réglages. |
| REQ-FUNC-0033 | `songo-social` : publicité interstitielle entre deux parties (Facebook, YouTube). |
| REQ-FUNC-0034 | `songo-social` : règle stricte de la 7e case au choix. |
| REQ-FUNC-0035 | Mini jeu TikTok natif : son, sauvegarde, publicité, 7e case toujours stricte. |

## Exigences non fonctionnelles

| ID | Exigence |
|---|---|
| REQ-NFUNC-0001 | Java 25, Spring Boot 4.2.1, construction Maven multi-module. |
| REQ-NFUNC-0002 | Les paquets modele, regles, joueur, jeu et vue ne dépendent pas de Spring. |
| REQ-NFUNC-0003 | Le serveur n'écoute que sur 127.0.0.1:8080, sans authentification. |
| REQ-NFUNC-0004 | Aucune persistance : les parties web sont perdues à l'arrêt. |
| REQ-NFUNC-0005 | Comportement du moteur et de l'ordinateur stable (empreintes de référence). |
| REQ-NFUNC-0006 | Les coups concurrents sur une même partie web sont sérialisés. |
| REQ-NFUNC-0007 | Score de mutation d'au moins 80 %. |
| REQ-NFUNC-0008 | Web : cases avec libellé accessible et état annoncé (role=status). |

## Hors périmètre

Jeu en ligne entre machines, comptes, classements, sauvegarde des parties, apprentissage automatique.

## Sources

Code Java, TypeScript et JSX, `pom.xml`, `ReadMe.md`. Référence des règles citée par le projet : Club Awalé (non relue pour ce document). Voir [TRACEABILITY.md](TRACEABILITY.md).
