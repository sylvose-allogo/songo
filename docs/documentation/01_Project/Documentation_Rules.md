---
title: "Règles de maintenance documentaire"
subtitle: "Songo — SONGO-DOC-PRJ-0004"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|---|---|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-PRJ-0004 |
| Version du document | 1.0.0 |
| Version du projet | 1.0.0 |
| Sources | Code source du projet Songo |
| Date de génération | 2026-12-29 |
| Statut | DRAFT |

**Historique des versions**

| Version | Date | Description |
|------------|------------|-------------------|
| 1.0.0 | 2026-12-29 | Première génération |

# Introduction
Ce dossier applique une organisation inspirée du document de règles fourni. Les conventions ci-dessous sont des règles internes proposées pour Songo.
# Règles obligatoires
DOC-001 attribuer un identifiant unique et une version à chaque document. DOC-002 renseigner le projet, la date, le statut et les sources. DOC-003 distinguer les faits observés des propositions. DOC-004 vérifier les liens et la correspondance entre code, exigences et tests. DOC-005 conserver les versions approuvées.
# Règles recommandées
DOC-006 revoir les documents affectés par une modification fonctionnelle. DOC-007 actualiser les diagrammes après changement de structure. DOC-008 conserver les rapports de tests avec les codes de retour. DOC-009 faire approuver les exigences déduites du code.
# Règles facultatives
DOC-010 produire des versions PDF ou HTML si un besoin de diffusion le justifie. DOC-011 ajouter des diagrammes rendus lorsque le lecteur ne dispose pas de Mermaid.
# Processus
Identifier l’archive et son empreinte, inventorier les sources, réviser les descriptions, vérifier les références, produire le manifeste et soumettre à approbation. Une nouvelle fonctionnalité affecte les exigences, la conception, les tests et le manuel. Une correction affecte le registre des anomalies et les tests de régression.
# Reproductibilité
Lancer `python 11_Scripts/generer.py` depuis la racine du dossier de documentation. Le script régénère les formats DOCX, HTML et PDF à partir du Markdown, contrôle les liens et écrit le rapport de validation et le manifeste ; il ne remplace ni la revue humaine ni les tests Maven.

# Références
Le document fourni cite ISO/IEC/IEEE 29148, 42010 et 26514, SWEBOK et Javadoc. Ces références guident la structure. Aucune certification de conformité normative n’est revendiquée.
# Conclusion
Préserver les contributions manuelles et publier seulement après revue des avertissements et approbation.
