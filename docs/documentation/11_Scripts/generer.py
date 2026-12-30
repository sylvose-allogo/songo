#!/usr/bin/env python3
# ==============================================================================
# generer.py - Génération et contrôle de la documentation Songo
#
# Auteur : Sylvose Allogo (Servicegiciel Inc)
# Date : 2026-12-29
# Version : 1.0.0
#
# Fonctionnalités :
#   - produit DOCX, HTML et PDF dans 10_Generated à partir des fichiers Markdown ;
#   - vérifie les liens (Markdown, chemins cités, HTML, DOCX, PDF) ;
#   - écrit manifests/validation_report.md et manifests/manifest.yaml.
#
# Usage : python 11_Scripts/generer.py [--controle-seul] [-h]
# Options :
#   --controle-seul  vérifie les liens sans régénérer les formats
#   -h, --help       affiche l'aide
#
# Prérequis : Python 3, python-docx, pypdf, pandoc, LibreOffice (avec Python UNO).
# ==============================================================================
#
# Génération de la documentation.
# Fonctionnalités détaillées :
# - Produit DOCX, HTML et PDF à partir du Markdown
# - Contrôle les liens
# - Écrit le rapport de validation et le manifeste ; option --controle-seul
import argparse
import hashlib
import re
import subprocess
import sys
import zipfile
from pathlib import Path

import docx
from docx.oxml import parse_xml
from docx.oxml.ns import nsdecls, qn
from pypdf import PdfReader

RACINE = Path(__file__).resolve().parent.parent
VERSION = "1.0.0"
DATE_GENERATION = "2026-12-29"
MODELE_DOCX = RACINE / "11_Scripts" / "modele.docx"
DOSSIER_SORTIE = RACINE / "10_Generated"
MACRO_PDF = """
import sys, time, uno, subprocess
from pathlib import Path
from com.sun.star.beans import PropertyValue
def propriete(nom, valeur):
    return PropertyValue(Name=nom, Value=valeur)
serveur = subprocess.Popen(["soffice", "--headless", "--norestore",
    "--accept=pipe,name=songo_doc;urp;"], stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
local = uno.getComponentContext()
resolveur = local.ServiceManager.createInstanceWithContext("com.sun.star.bridge.UnoUrlResolver", local)
for essai in range(60):
    try:
        contexte = resolveur.resolve("uno:pipe,name=songo_doc;urp;StarOffice.ComponentContext")
        break
    except Exception:
        time.sleep(0.5)
bureau = contexte.ServiceManager.createInstanceWithContext("com.sun.star.frame.Desktop", contexte)
for fichier in sorted(Path(sys.argv[1]).glob("*.docx")):
    document = bureau.loadComponentFromURL(fichier.resolve().as_uri(), "_blank", 0, (propriete("Hidden", True),))
    for index in range(document.DocumentIndexes.Count):
        document.DocumentIndexes.getByIndex(index).update()
    cible = Path(sys.argv[2]) / (fichier.stem + ".pdf")
    document.storeToURL(cible.resolve().as_uri(), (propriete("FilterName", "writer_pdf_Export"),))
    document.close(True)
try:
    bureau.terminate()
except Exception:
    pass
serveur.wait(timeout=60)
"""


def habillerTableaux(chemin):
    """Ajoute les bordures des tableaux et corrige le schéma produit par pandoc."""
    document = docx.Document(chemin)
    for tableau in document.tables:
        for rang, ligne in enumerate(tableau.rows):
            for cellule in ligne.cells:
                bords = "".join(
                    f'<w:{cote} w:val="single" w:sz="4" w:color="888888"/>'
                    for cote in ("top", "left", "bottom", "right")
                )
                proprietes = cellule._tc.get_or_add_tcPr()
                proprietes.append(parse_xml(f'<w:tcBorders {nsdecls("w")}>{bords}</w:tcBorders>'))
                if rang == 0:
                    proprietes.append(parse_xml(f'<w:shd {nsdecls("w")} w:val="clear" w:fill="DCE6F2"/>'))
    corps = document.element.body
    for style in corps.xpath(".//w:pPr/w:pStyle"):
        style.getparent().insert(0, style)
    for alignement in corps.xpath(".//w:tblPr/w:jc"):
        alignement.getparent().remove(alignement)
    reglages = document.settings.element
    ordre = (
        "zoom",
        "proofState",
        "stylePaneFormatFilter",
        "defaultTabStop",
        "autoHyphenation",
        "characterSpacingControl",
        "compat",
    )
    conserves = {element.tag: element for element in reglages}
    for element in list(reglages):
        reglages.remove(element)
    reglages.extend(conserves[qn(f"w:{nom}")] for nom in ordre if qn(f"w:{nom}") in conserves)
    for numero in document.part.numbering_part.element.xpath(".//w:nsid"):
        numero.set(qn("w:val"), numero.get(qn("w:val")).zfill(8))
    document.save(chemin)


def genererFormats(documents):
    dossierDocx, dossierHtml, dossierPdf = (DOSSIER_SORTIE / nom for nom in ("DOCX", "HTML", "PDF"))
    for dossier in (dossierDocx, dossierHtml, dossierPdf):
        dossier.mkdir(parents=True, exist_ok=True)
    for source in documents:
        commun = [
            "pandoc",
            str(source),
            "-f",
            "markdown-smart",
            "--toc",
            "--toc-depth=1",
            f"--resource-path={source.parent}",
        ]
        cibleDocx = dossierDocx / f"{source.stem}.docx"
        subprocess.run(commun + [f"--reference-doc={MODELE_DOCX}", "-o", str(cibleDocx)], check=True)
        habillerTableaux(cibleDocx)
        subprocess.run(
            commun + ["--standalone", "--embed-resources", "-o", str(dossierHtml / f"{source.stem}.html")],
            check=True,
        )
    subprocess.run(["/usr/bin/python3", "-c", MACRO_PDF, str(dossierDocx), str(dossierPdf)], check=True)


def controlerLiens(documents):
    """Retourne le nombre de liens contrôlés et la liste des erreurs."""
    nombre, erreurs = 0, []
    for source in documents + [RACINE / "README.md"]:
        texte = source.read_text(encoding="utf-8")
        cibles = re.findall(r"\]\((?!https?:)([^)#]+)\)", texte)
        cibles += re.findall(r"(?<![\](\w/])(\.\./0\d_[\w/]+\.\w+)", texte)
        for cible in cibles:
            nombre += 1
            if not (source.parent / cible).exists():
                erreurs.append(f"{source.name} : lien rompu {cible}")
    for source in documents:
        chemins = {e: DOSSIER_SORTIE / e.upper() / f"{source.stem}.{e}" for e in ("docx", "html", "pdf")}
        absents = [c.name for c in chemins.values() if not c.is_file()]
        if absents:
            erreurs.append(f"Formats manquants : {absents}")
            continue
        html = chemins["html"].read_text(encoding="utf-8")
        ancres = set(re.findall(r'\sid="([^"]+)"', html))
        for cible in re.findall(r'<a\s[^>]*?href="([^"]+)"', html):
            nombre += 1
            if not cible.startswith("http") and cible[1:] not in ancres:
                erreurs.append(f"{chemins['html'].name} : lien rompu {cible}")
        with zipfile.ZipFile(chemins["docx"]) as archive:
            xml = archive.read("word/document.xml").decode("utf-8")
        signets = set(re.findall(r'<w:bookmarkStart [^>]*w:name="([^"]+)"', xml))
        for cible in re.findall(r'<w:hyperlink [^>]*w:anchor="([^"]+)"', xml):
            nombre += 1
            if cible not in signets:
                erreurs.append(f"{chemins['docx'].name} : signet absent {cible}")
        lecteur = PdfReader(chemins["pdf"])
        nommees = lecteur.named_destinations
        for page in lecteur.pages:
            for reference in page.get("/Annots", []):
                annotation = reference.get_object()
                if annotation.get("/Subtype") != "/Link":
                    continue
                nombre += 1
                action = annotation.get("/A", {})
                destination = annotation.get("/Dest", action.get("/D"))
                if action.get("/S") == "/URI":
                    if not str(action.get("/URI")).startswith("http"):
                        erreurs.append(f"{chemins['pdf'].name} : lien externe {action.get('/URI')}")
                elif destination is None or (isinstance(destination, str) and destination not in nommees):
                    erreurs.append(f"{chemins['pdf'].name} : destination absente {destination}")
    return nombre, erreurs


def ecrireRapports(documents, nombre, erreurs):
    statut = "ÉCHEC" if erreurs else "RÉUSSI AVEC RÉSERVES"
    dossier = RACINE / "manifests"
    dossier.mkdir(exist_ok=True)
    (dossier / "validation_report.md").write_text(
        f"# Rapport de validation\n\nDate : {DATE_GENERATION}. Statut : {statut}.\n\n"
        f"Contrôles : {nombre} liens, présence des formats ({len(documents)} documents), {len(erreurs)} erreur(s).\n\n"
        + "".join(f"- {erreur}\n" for erreur in erreurs)
        + "\nRéserves : approbateurs à désigner, révision Git UNKNOWN, build et tests non relancés.\n",
        encoding="utf-8",
    )
    empreintes = "".join(
        f"  - path: {f.relative_to(RACINE).as_posix()}\n    sha256: {hashlib.sha256(f.read_bytes()).hexdigest()}\n"
        for f in sorted(RACINE.rglob("*"))
        if f.is_file() and f.name != "manifest.yaml"
    )
    (dossier / "manifest.yaml").write_text(
        f"project: Songo\nproject_version: 1.0.0\ndocumentation_version: {VERSION}\n"
        f"status: DRAFT\nerrors: {len(erreurs)}\noutputs:\n{empreintes}",
        encoding="utf-8",
    )
    return statut


def principal():
    analyseur = argparse.ArgumentParser(description="Génère et contrôle la documentation Songo.")
    analyseur.add_argument("--controle-seul", action="store_true", help="ne régénère pas les formats")
    choix = analyseur.parse_args()
    documents = sorted(RACINE.glob("0*/*.md"))
    if not choix.controle_seul:
        genererFormats(documents)
    nombre, erreurs = controlerLiens(documents)
    statut = ecrireRapports(documents, nombre, erreurs)
    print(f"{statut} : {len(documents)} documents, {nombre} liens, {len(erreurs)} erreur(s).")
    for erreur in erreurs:
        print(" -", erreur)
    return 1 if erreurs else 0


if __name__ == "__main__":
    sys.exit(principal())
