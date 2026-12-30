---
title: "Guide d’installation"
subtitle: "Songo — SONGO-DOC-USR-0001"
lang: fr-CA
toc-title: Table des matières
---

| Métadonnée | Valeur |
|-------------------|---------------------------------------------|
| Projet | Songo (Servicegiciel Inc) |
| Identifiant | SONGO-DOC-USR-0001 |
| Catégorie | USR |
| Version du document | 1.0.0 |
| Version du projet | 1.0.0 |
| Sources | Code source du projet Songo |
| Date de génération | 2026-12-29 |
| Auteur | Sylvose Allogo (rédaction assistée par IA, à réviser) |
| Statut | DRAFT |
| Révision source | UNKNOWN |
| Confidentialité | INTERNAL (proposée) |


**Historique des versions**

| Version | Date | Description |
|------------|------------|-------------------|
| 1.0.0 | 2026-12-29 | Première génération |


**Approbations**

| Rôle | Nom | Date |
|------------|------------|------------|
| Réviseur | À désigner | — |
| Approbateur | À désigner | — |


**Abréviations**

| Terme | Sens |
|------------|--------------------------|
| API | Interface de programmation |
| ADR | Décision d’architecture |
| JDK | Java Development Kit |
| REQ | Exigence |
| UC | Cas d’utilisation |
| DES | Élément de conception |


**Liste des figures**

Aucun.

**Liste des tableaux**

- Tableau TAB-0021 : Dépannage

# 1. Introduction


Ce document fait partie de la documentation du projet Songo. Il est classé dans la catégorie USR.

# 2. Objectifs


Installer et lancer Songo.

# 3. Périmètre


Poste Windows, Linux ou macOS.

# 4. Références


Règles de génération de la documentation d’un projet en génie logiciel (document fourni) ; PIMBOOK.md (complément) ; ReadMe.md et sources du projet 1.0.0.

# 5. Définitions


Case : un des 14 trous du plateau. Semis : distribution des graines. Prise : graines capturées. Grenier : case de 14 graines ou plus.

# 6. Prérequis


JDK 25 ou plus (version finale), Maven 3.9, accès Internet au premier build. Pour songo-social : sh dans le PATH et zip ou 7z.

# 7. Installation


Depuis le dossier du projet :

```
mvn clean install
```

# 8. Lancement


Console :

```
java -jar songo-jeu/target/songo-exec.jar
```

Swing :

```
java -jar songo-jeu/target/songo-exec.jar --interface=graphique
```

Web, puis ouvrir http://127.0.0.1:8080/ :

```
java -jar songo-web/target/songo-web.jar
```

Jeu pour les réseaux sociaux : `mvn install` construit les distributions (ou lancer `sh songo-social/construire.sh`) ; ouvrir ensuite `songo-social/dist/web/index.html`.

Mini jeu TikTok : la construction assemble le projet dans `songo-social/dist/cocos` ; suivre ensuite suivre la section « Mini jeu TikTok » de `songo-social/ReadMe.md` (Cocos Creator 3.8).

`mvn clean` supprime aussi `.angular`, `node`, `node_modules` et `dist` (sauf `songo-social/dist/cocos`) ; le build suivant les retélécharge ou les reconstruit.

# 9. Dépannage


**Tableau TAB-0021 : Dépannage**

| Symptôme | Solution |
|-----------------------------------|---------------------------------------------|
| Accents mal affichés (Windows) | CHCP 65001 puis java -Dstdout.encoding=UTF-8 -jar … |
| MessageSourceProperties introuvable | Utiliser un JDK final |
| Sortie du build à conserver | mvn clean install -l construction.log |
| Port 8080 occupé | Libérer le port avant de lancer songo-web |


# 10. Compléments

Ouvrir un terminal dans le dossier contenant pom.xml. Exécuter mvn -v pour identifier le JDK utilisé, puis, après le build, vérifier le code de retour et les journaux dans logs/.

Les deux interfaces web sont aussi accessibles directement : http://127.0.0.1:8080/angular/ et http://127.0.0.1:8080/react/.

Si le navigateur ne répond pas, vérifier que le serveur est démarré et consulter son journal. En cas d’échec de construction, lire le journal du module concerné.


# 11. Contraintes et hypothèses


Analyse statique de l’archive Songo-v1.zip. Ce qui n’a pas pu être vérifié est noté NOT_VERIFIED, À désigner ou UNKNOWN.

# 12. Conclusions


Après installation, --test permet de vérifier les règles.

# Annexes


Traçabilité : ../07_Traceability/Traceability_Matrix.md. Glossaire : section « Définitions ».
