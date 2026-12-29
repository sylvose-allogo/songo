package songo.outils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Named;
import javax.inject.Singleton;
import org.apache.maven.eventspy.AbstractEventSpy;
import org.apache.maven.execution.ExecutionEvent;
import org.apache.maven.execution.MavenSession;
import org.apache.maven.project.MavenProject;

/**
 * Extension Maven : copie la sortie du build dans logs/&lt;module&gt;-YYYY-MM-DD-HH-MI-SS.log,
 * un fichier par module. Le module parent reçoit aussi le début et le bilan du build.
 * Prévue pour un build séquentiel (sans -T).
 *
 * <p>Fichier : outils/journal-maven/JournalMaven.java<br>
 * Organisation : Servicegiciel Inc<br>
 * Projet : Songo<br>
 * Chemin : D:\Data\workspace\Songo<br>
 * E-mail : sylvose.allogo@yahoo.com<br>
 * Date : 2026-12-29<br>
 *
 * @author Sylvose Allogo
 * @version 1.0.0
 */
@Named
@Singleton
public class JournalMaven extends AbstractEventSpy {

    private final Map<String, Writer> journaux = new LinkedHashMap<>();
    private final List<String> construits = new ArrayList<>();
    private final StringBuilder attente = new StringBuilder();
    private final Charset console = Charset.forName(
        System.getProperty("stdout.encoding", Charset.defaultCharset().name())
    );
    private PrintStream sortie;
    private PrintStream erreurs;
    private Copie copieSortie;
    private Copie copieErreurs;
    private String parent;
    private String courant;

    @Override
    public void init(Context contexte) {
        sortie = System.out;
        erreurs = System.err;
        copieSortie = new Copie(sortie);
        copieErreurs = new Copie(erreurs);
        System.setOut(new PrintStream(copieSortie, true, console));
        System.setErr(new PrintStream(copieErreurs, true, console));
    }

    @Override
    public void onEvent(Object evenement) throws IOException {
        if (!(evenement instanceof ExecutionEvent execution)) {
            return;
        }
        switch (execution.getType()) {
            case SessionStarted -> ouvrir(execution.getSession());
            case ProjectStarted -> {
                synchronized (this) {
                    courant = execution.getProject().getArtifactId();
                    construits.add(courant);
                }
            }
            case ProjectSucceeded, ProjectFailed -> {
                System.out.flush();
                System.err.flush();
                synchronized (this) {
                    // Maven affiche l'erreur après la fermeture des journaux : la noter ici.
                    if (execution.getException() != null) {
                        ecrire("[ERROR] " + execution.getException().getMessage() + "\n");
                    }
                    courant = parent;
                }
            }
            case SessionEnded -> {
                synchronized (this) {
                    for (String module : journaux.keySet()) {
                        if (!construits.contains(module)) {
                            journaux.get(module).write("Module non construit.\n");
                            journaux.get(module).flush();
                        }
                    }
                }
            }
            default -> {}
        }
    }

    /** Crée un fichier par module du build, tous avec la même date. */
    private synchronized void ouvrir(MavenSession session) throws IOException {
        Path racine = session.getRequest().getMultiModuleProjectDirectory().toPath();
        Path dossier = Files.createDirectories(racine.resolve("logs"));
        String date = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss").format(LocalDateTime.now());
        for (MavenProject projet : session.getProjects()) {
            String module = projet.getArtifactId();
            journaux.put(module, Files.newBufferedWriter(dossier.resolve(module + "-" + date + ".log")));
        }
        parent = session.getTopLevelProject().getArtifactId();
        courant = parent;
        ecrire(attente.toString());
        attente.setLength(0);
    }

    private synchronized void ecrire(String texte) {
        Writer journal = journaux.get(courant);
        if (journal == null) {
            attente.append(texte);
            return;
        }
        try {
            // Sans les codes de couleur de la console.
            journal.write(texte.replaceAll("\u001B\\[[0-9;?]*[A-Za-z]", ""));
            journal.flush();
        } catch (IOException erreur) {
            throw new UncheckedIOException(erreur);
        }
    }

    @Override
    public void close() throws IOException {
        System.out.flush();
        System.err.flush();
        copieSortie.vider();
        copieErreurs.vider();
        System.setOut(sortie);
        System.setErr(erreurs);
        synchronized (this) {
            for (Writer journal : journaux.values()) {
                journal.close();
            }
            journaux.clear();
        }
    }

    /** Écrit sur la console et, ligne par ligne, dans le journal du module courant. */
    private final class Copie extends OutputStream {

        private final PrintStream destination;
        private final java.io.ByteArrayOutputStream ligne = new java.io.ByteArrayOutputStream();

        Copie(PrintStream destination) {
            this.destination = destination;
        }

        @Override
        public synchronized void write(int octet) {
            destination.write(octet);
            ligne.write(octet);
            if (octet == '\n') {
                vider();
            }
        }

        @Override
        public synchronized void write(byte[] octets, int debut, int longueur) {
            for (int i = debut; i < debut + longueur; i++) {
                write(octets[i]);
            }
        }

        @Override
        public void flush() {
            destination.flush();
        }

        synchronized void vider() {
            if (ligne.size() > 0) {
                ecrire(new String(ligne.toByteArray(), console).replace("\r\n", "\n"));
                ligne.reset();
            }
        }
    }
}
