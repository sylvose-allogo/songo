# PIMBOOK - Règles de génération de la documentation

| Métadonnée | Valeur |
|---|---|
| Identifiant | PIMBOOK-DOC-RULES |
| Version du référentiel | 1.0.0 |
| Statut | PROPOSED - à approuver |
| Projet | PIMBOOK |
| Domaine | Génie logiciel, documentation et traçabilité |
| Environnement cible | Java, Maven, IntelliJ IDEA, Git, Windows 11 |
| Responsable / approbateur | À désigner |

> **Portée** : ce texte constitue une politique interne proposée, et non une déclaration de conformité ISO. Toute conformité normative nécessite une évaluation distincte des exigences applicables.

## 1. Objet, portée et vocabulaire

Le présent référentiel gouverne la création, l'extraction, la rédaction, la génération, la vérification, la publication et la maintenance de la documentation du projet PIMBOOK. Il s'applique aux contenus fonctionnels, architecturaux, techniques, API, tests, exploitation et utilisateurs, qu'ils soient rédigés manuellement ou produits automatiquement.

**MANDATORY** signifie que l'absence de conformité bloque la publication contrôlée. **RECOMMENDED** signifie que la dérogation doit être justifiée. **OPTIONAL** signifie que la règle est activée selon le contexte. Les exceptions aux règles obligatoires nécessitent une dérogation documentée et approuvée, jamais une suppression silencieuse du contrôle.

Les éléments marqués `À renseigner`, `UNKNOWN` ou `NOT_VERIFIED` ne doivent jamais être transformés automatiquement en faits supposés.

## 2. Sources et normes de référence

- ISO/IEC/IEEE 12207:2026 : processus du cycle de vie logiciel.
- ISO/IEC/IEEE 29148:2018 : ingénierie et documentation des exigences.
- ISO/IEC/IEEE 42010:2022 : description de l'architecture.
- ISO/IEC/IEEE 26514:2022 : informations destinées aux utilisateurs.
- SWEBOK v4 : corps de connaissances du génie logiciel.
- Documentation Oracle Javadoc : commentaires et génération d'API Java.
- Apache Maven : conventions de projet et de construction.

**Règle d'interprétation** : la présente nomenclature, les seuils et les dossiers ci-dessous sont des choix de gouvernance PIMBOOK, et non des prescriptions textuelles attribuées à ces normes.

## 3. Catalogue normatif des règles

| ID | Niveau | Règle | Critère de contrôle |
|---|---|---|---|
| DOC-001 | MANDATORY | Identifiant documentaire unique et stable | Aucun doublon dans le manifeste |
| DOC-002 | MANDATORY | Catégorie documentaire déclarée | Catégorie issue du catalogue autorisé |
| DOC-003 | MANDATORY | Version documentaire explicite | Version non vide et valide |
| DOC-004 | MANDATORY | Métadonnées de provenance | Projet, sources, révision, date, statut renseignés |
| DOC-005 | MANDATORY | Plan structuré selon un modèle | Sections requises présentes |
| DOC-006 | MANDATORY | Table des matières pour documents longs | Liens ou champs de table vérifiés |
| DOC-007 | MANDATORY | Figures identifiées et légendées | Référence, titre et source disponibles |
| DOC-008 | MANDATORY | Tableaux identifiés et titrés | Identifiants uniques et titres présents |
| DOC-009 | MANDATORY | Références croisées valides | Aucun renvoi interne cassé |
| DOC-010 | MANDATORY | Exigences documentées | Exigences sourcées et statutées |
| DOC-011 | MANDATORY | Architecture documentée si applicable | Vues, décisions et limites indiquées |
| DOC-012 | MANDATORY | Conception technique documentée | Composants et interfaces vérifiables |
| DOC-013 | RECOMMENDED | API et code documentés | Contrats publics et exceptions décrits |
| DOC-014 | MANDATORY | Tests et preuves documentés | Cas, exécutions et résultats reliés |
| DOC-015 | MANDATORY | Traçabilité bidirectionnelle | Liens source-cible contrôlés |
| DOC-016 | MANDATORY | Cohérence interdocuments | Versions et identifiants concordants |
| DOC-017 | MANDATORY | Génération reproductible | Entrées et configuration enregistrées |
| DOC-018 | MANDATORY | Validation avant publication | Rapport de contrôle avec statut |
| DOC-019 | MANDATORY | Historisation des versions publiées | Révision et artefacts archivés |
| DOC-020 | MANDATORY | Maintenance à chaque changement pertinent | Analyse d'impact documentée |

## 4. Catégories et livrables

| Code | Catégorie | Livrables de référence |
|---|---|---|
| PRJ | Projet | Présentation, périmètre, gouvernance, README |
| REQ | Exigences | Exigences fonctionnelles/non fonctionnelles, règles métier |
| ARC | Architecture | Vues, composants, déploiement, décisions (ADR) |
| DES | Conception | Modèles détaillés, interfaces, données |
| TEC | Technique | Dépendances, configuration, compilation, API |
| TST | Tests | Stratégie, cas, résultats, anomalies |
| TRC | Traçabilité | Matrice et liens entre artefacts |
| USR | Utilisateur | Installation, utilisation, dépannage |
| OPS | Exploitation | Déploiement, sauvegarde, maintenance, reprise |
| REL | Livraison | Notes de version, inventaire et manifeste |

Un document non applicable doit porter `NOT_APPLICABLE` et une justification. Un document manquant n'est pas équivalent à un document non applicable.

## 5. Arborescence documentaire de référence

```text
PIMBOOK/
|-- pom.xml
|-- README.md
|-- docs/
|   |-- 01_Project/
|   |-- 02_Requirements/
|   |-- 03_Architecture/
|   |-- 04_Design/
|   |-- 05_Technical/
|   |-- 06_Testing/
|   |-- 07_Traceability/
|   |-- 08_User/
|   |-- 09_Diagrams/
|   |-- 10_Generated/
|   |   |-- DOCX/
|   |   |-- PDF/
|   |   `-- HTML/
|   `-- manifests/
|-- scripts/
|   `-- documentation/
|-- src/
|   |-- main/java/
|   `-- test/java/
`-- target/
```

`docs/` contient les sources éditoriales et les publications contrôlées. `target/` est réservé aux sorties de construction éphémères Maven. Les sorties de test et les journaux sont séparés des documents approuvés. Cette arborescence est proposée ; elle ne décrit pas nécessairement la structure actuelle de PIMBOOK.

## 6. Identifiants, noms et versions

- Document : `PIMBOOK-DOC-<CATEGORY>-<NUMBER>` (ex. `PIMBOOK-DOC-TEC-0001`).
- Exigence : `REQ-FUNC-0001` ou `REQ-NFUNC-0001`.
- Figure : `FIG-0001` ; tableau : `TAB-0001` ; test : `TEST-UNIT-0001`.
- Nom de fichier : `<Project>_<Category>_<Subject>_v<Major.Minor.Patch>.<ext>`.
- Une fois attribué, un identifiant ne doit pas être réutilisé, même après suppression de son artefact.
- La version documentaire et la version applicative sont distinctes ; leur correspondance est enregistrée dans les métadonnées.
- Toute rupture majeure de structure ou de signification entraîne une révision majeure de la documentation ; les autres changements sont qualifiés selon la politique de versionnement du projet.

## 7. Métadonnées minimales

Chaque document contrôlé doit inclure :

```yaml
document_id: PIMBOOK-DOC-TEC-0001
title: Specification technique
category: TEC
document_version: 1.0.0
project: PIMBOOK
project_version: UNKNOWN
status: DRAFT
owner: A_RENSEIGNER
reviewer: A_RENSEIGNER
source_revision: UNKNOWN
generated_at: UNKNOWN
sources: []
classification: INTERNAL
```

Les valeurs ci-dessus sont un **gabarit**, pas des données vérifiées. États autorisés : `DRAFT`, `IN_REVIEW`, `APPROVED`, `PUBLISHED`, `SUPERSEDED`, `ARCHIVED`. Toute transition vers `APPROVED` et `PUBLISHED` nécessite une preuve de validation.

## 8. Modèles et composition

Chaque document contient au minimum : page de garde ou en-tête d'identification, historique des versions, objectif, périmètre, références, contenu spécialisé, limites/hypothèses et statut d'approbation. Pour les documents longs, ajouter sommaire, liste des figures, liste des tableaux, glossaire et annexes. Les titres utilisent des styles sémantiques, non une simple mise en gras.

**Exigences** : source, formulation sans ambiguïté, priorité, justification, critère d'acceptation, statut et liens de traçabilité.

**Architecture** : parties prenantes, préoccupations, vues, correspondances entre vues, décisions et raisons de ces décisions.

**Technique** : environnement, versions, dépendances, packages, interfaces, contrats, erreurs, configuration, procédure de compilation et limites connues.

**Tests** : objectif, préconditions, données, étapes, attendu, observé, statut, date, version, environnement et référence au rapport d'exécution.

**Utilisateur** : public cible, prérequis, procédures testables, captures si utiles, dépannage et limitations.

## 9. Extraction et fiabilité des sources

Ordre de priorité recommandé : (1) exigences approuvées, (2) modèles approuvés, (3) code et configuration à une révision Git identifiée, (4) tests exécutés, (5) documentation manuelle approuvée. En cas de divergence, **ne pas choisir silencieusement** : enregistrer le conflit et bloquer les affirmations concernées jusqu'à résolution.

Les éléments extraits doivent conserver le chemin ou l'identifiant source, la révision, la méthode d'extraction et le statut de vérification. Une classe Java présente dans le code ne prouve pas qu'une exigence métier est satisfaite. Une réussite de compilation ne prouve pas la réussite fonctionnelle.

## 10. Documentation du code Java et Maven

- Documenter les API publiques, paramètres, retours, préconditions, exceptions et comportements non évidents.
- Générer Javadoc à partir des sources réelles, sans inventer de signatures.
- Décrire `pom.xml`, plugins, profils, dépendances et versions observées.
- Enregistrer le JDK et la version Maven utilisés pour chaque génération.
- Distinguer le code de production (`src/main/java`) des tests (`src/test/java`).
- Ne jamais publier les secrets présents dans les paramètres d'environnement ou fichiers locaux.

Exemples de commandes de contrôle, à exécuter à la racine du projet :

```cmd
mvn validate
mvn test
mvn javadoc:javadoc
```

La dernière commande suppose que l'objectif Javadoc est disponible et correctement résolu dans l'environnement. L'existence de l'outil ne garantit pas la complétude des commentaires.

## 11. Diagrammes et figures

Chaque figure doit fournir : `figure_id`, titre, légende, type, origine, identifiant du modèle/élément, révision, date d'extraction et texte alternatif lorsque pertinent. Les diagrammes Enterprise Architect sont exportés à partir du modèle identifié ; les diagrammes absents ou non exportables sont signalés. Les figures sont lisibles, numérotées, citées dans le corps du document et référencées dans la liste des figures. Les légendes ne doivent pas attribuer à un modèle des faits non vérifiés.

## 12. Matrice de traçabilité

Colonnes minimales : `Requirement_ID`, `Source_ID`, `Design_ID`, `Implementation_Reference`, `Test_ID`, `Document_ID`, `Status`, `Evidence`, `Last_Checked_Revision`. La matrice doit permettre les parcours dans les deux sens : exigence vers implémentation/test et test ou composant vers exigence. Les références orphelines, doublons et relations rompues sont des anomalies documentaires. Les exigences sans test sont signalées, avec justification si la vérification est non automatisée.

## 13. Politique de modification et génération incrémentale

1. Inventorier les changements de sources et de modèles depuis la révision de référence.
2. Calculer les documents affectés par les dépendances explicites.
3. Régénérer uniquement les sections dérivées concernées.
4. Préserver les sections éditoriales manuelles et les documents approuvés.
5. Produire un rapport des modifications, conflits et sections non vérifiées.
6. Exiger une nouvelle revue avant remplacement d'une publication approuvée.

Une génération complète reste possible sur demande ou lorsque les dépendances ne permettent pas une analyse d'impact fiable. Les fichiers édités manuellement ne sont jamais écrasés sans sauvegarde et stratégie de fusion explicite.

## 14. Pipeline de génération documentaire

| Étape | Nom | Sortie/contrôle attendu |
|---|---|---|
| DOC_STEP_01 | Initialisation | Identifiant d'exécution, configuration |
| DOC_STEP_02 | Lecture de configuration | Paramètres validés |
| DOC_STEP_03 | Inventaire | Sources, chemins et empreintes |
| DOC_STEP_04 | Exigences | Exigences sourcées |
| DOC_STEP_05 | Modèles | Modèles identifiés et statuts |
| DOC_STEP_06 | Packages | Inventaire Java |
| DOC_STEP_07 | Classes | Types et relations extraits |
| DOC_STEP_08 | Membres | Méthodes, attributs, contrats |
| DOC_STEP_09 | Dépendances | Maven et bibliothèques |
| DOC_STEP_10 | Tests | Inventaire et preuves disponibles |
| DOC_STEP_11 | Traçabilité | Matrice vérifiée |
| DOC_STEP_12 | Diagrammes | Images, légendes, provenance |
| DOC_STEP_13 | Fonctionnel | Documents REQ |
| DOC_STEP_14 | Technique | Documents ARC/DES/TEC |
| DOC_STEP_15 | Tests | Documents TST |
| DOC_STEP_16 | Sommaires | Titres, figures, tableaux |
| DOC_STEP_17 | Références | Renvois résolus |
| DOC_STEP_18 | Validation | Rapport qualité |
| DOC_STEP_19 | Rapports | Manifeste, anomalies, journaux |
| DOC_STEP_20 | Publication | Artefacts approuvés, archivage |

Chaque étape doit produire `SUCCESS`, `WARNING`, `FAILED`, `SKIPPED` ou `NOT_APPLICABLE`, un code de retour et un journal. Une étape bloquante échouée interdit la publication. `SKIPPED` doit être justifié et n'est pas synonyme de réussite.

## 15. Automatisation Batch/CMD Windows

- Privilégier des scripts `.cmd`/`.bat` sans dépendance PowerShell.
- Utiliser les commandes CMD en majuscules et les identifiants internes en Pascal_Snake_Case lorsque le code est généré pour PIMBOOK.
- Encadrer les chemins entre guillemets, gérer espaces, `&`, `!`, `%` et autres caractères spéciaux avec une stratégie d'expansion testée.
- Ne pas activer aveuglément l'expansion retardée dans les boucles manipulant des chemins contenant `!`.
- Capturer immédiatement les codes de retour des programmes externes, les propager et journaliser la commande concernée.
- Écrire d'abord dans une zone temporaire isolée, vérifier les sorties puis publier par remplacement contrôlé.
- Ne jamais effacer une publication précédente avant la réussite de la nouvelle génération.
- Exiger une option explicite pour toute suppression destructive et conserver une sauvegarde récupérable.
- Éviter d'exposer des secrets dans les arguments de commande ou les journaux.

## 16. Formats et contrôles de présentation

- **Markdown** : titres hiérarchisés, liens valides, encodage UTF-8, blocs de code avec langage.
- **DOCX** : styles de titre, tables des matières actualisées, en-têtes/pieds, pagination, légendes et renvois contrôlés.
- **PDF** : texte lisible, pages non tronquées, liens et sommaire vérifiés, version identifiée.
- **HTML/Javadoc** : navigation et liens fonctionnels, génération à partir de la révision de code indiquée.
- **Images** : résolution suffisante, source indiquée, description alternative si nécessaire.

Toute conversion de format est suivie d'une vérification du document rendu, et pas uniquement de la réussite technique de la conversion.

## 17. Validation et seuils de publication

Contrôles bloquants : identifiants en double ; métadonnées obligatoires absentes ; sources non identifiées pour des affirmations factuelles ; références internes cassées ; sections requises manquantes ; secrets détectés ; incohérences de version non résolues ; documents ou figures illisibles ; rapport de validation absent ; échec d'une étape obligatoire.

Contrôles avec avertissement possible : couverture Javadoc incomplète, documentation optionnelle absente, style mineur non conforme, exigence sans test automatisé mais avec justification de vérification alternative.

La validation produit un rapport horodaté avec le nombre de contrôles exécutés, réussis, échoués, non applicables, les anomalies, les chemins d'artefacts et le statut final. **Aucun résultat de test ou de contrôle ne doit être fabriqué.**

## 18. Manifeste de génération et preuves

Exemple de schéma de manifeste :

```yaml
run_id: PIMBOOK_DOC_<YYYY-MM-DD_HH-MM-SS>
project: PIMBOOK
project_version: UNKNOWN
source_revision: UNKNOWN
rules_version: 1.0.0
started_at: UNKNOWN
finished_at: UNKNOWN
generator_version: UNKNOWN
status: NOT_RUN
input_files: []
outputs: []
checks:
  passed: 0
  failed: 0
  warnings: 0
log_path: UNKNOWN
```

`NOT_RUN` indique un modèle non exécuté. Les nombres ci-dessus sont des valeurs de schéma initiales, non des résultats de PIMBOOK. Un manifeste réel doit être rempli à partir des mesures et fichiers observés.

## 19. Sécurité, confidentialité et droits

Exclure les mots de passe, clés, jetons, données personnelles non nécessaires et chemins privés sensibles. Contrôler les droits de reproduction des figures et textes tiers. Restreindre la diffusion des documents classifiés. Les contenus générés par IA doivent être identifiés lorsque la politique du projet l'exige, revus et confrontés aux sources ; ne jamais les présenter comme des preuves d'exécution ou des faits observés sans validation.

## 20. Gouvernance, approbation et archivage

Rôles à attribuer : propriétaire documentaire, contributeur, réviseur technique, approbateur et responsable de publication. Le créateur ne s'auto-approuve pas lorsque la séparation des rôles est requise. Chaque publication conserve : version documentaire, version du projet, révision Git, manifeste, rapport de contrôle, approbation et empreintes des artefacts. Les versions précédentes restent consultables selon la politique de rétention du projet.

Une demande de changement indique le motif, les documents affectés, les risques, les contrôles à rejouer et la décision d'approbation. Les exceptions sont enregistrées avec identifiant, justification, responsable et date de révision.

## 21. Critères d'acceptation de la livraison documentaire

- [ ] Sources et révisions identifiées.
- [ ] Inventaire documentaire complet ou non-applicabilités justifiées.
- [ ] Métadonnées et versions cohérentes.
- [ ] Tables des matières, figures et renvois vérifiés.
- [ ] Exigences et tests reliés aux preuves disponibles.
- [ ] Documentation technique conforme au code observé.
- [ ] Aucun secret ni contenu confidentiel non autorisé.
- [ ] Formats livrés ouverts et contrôlés visuellement.
- [ ] Journaux, manifeste et rapport qualité conservés.
- [ ] Approbation enregistrée avant publication.
- [ ] Ancienne publication préservée en cas d'échec.

## 22. Références officielles

1. ISO/IEC/IEEE 12207:2026 : https://www.iso.org/fr/standard/90219.html
2. ISO/IEC/IEEE 29148:2018 : https://www.iso.org/fr/standard/72089.html
3. ISO/IEC/IEEE 42010:2022 : https://www.iso.org/obp/ui
4. ISO/IEC/IEEE 26514:2022 : https://www.iso.org/obp/ui/en/
5. IEEE Computer Society, SWEBOK v4 : https://www.computer.org/education/bodies-of-knowledge/software-engineering/topics
6. Oracle Javadoc : https://docs.oracle.com/en/java/javase/21/docs/specs/javadoc/doc-comment-spec.html
7. Apache Maven, structure standard : https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html

## 23. Historique du référentiel

| Version | État | Description |
|---|---|---|
| 1.0.0 | PROPOSED | Première rédaction du référentiel documentaire PIMBOOK ; non encore approuvée ni appliquée au dépôt réel |
