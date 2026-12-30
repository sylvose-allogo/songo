import com.songo.ga.modele.Position;
import com.songo.ga.regles.*;
/**
 * Parité des règles JavaScript et Java. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * <p><b>Fonctionnalités détaillées</b> — Parité Java et JavaScript.
 * <ul>
 *   <li>Rejoue les parties et compare coups légaux, cases et scores</li>
 * </ul>
 */
import java.io.*;
import java.util.*;
import java.util.stream.*;

public class Parite {

    public static void main(String[] a) throws IOException {
        var in = new BufferedReader(new InputStreamReader(System.in));
        int parties = 0,
            ecarts = 0;
        for (String ligne; (ligne = in.readLine()) != null; parties++) {
            String[] x = ligne.split("\\|");
            Regles r = FabriqueRegles.creer(
                Boolean.parseBoolean(x[0]),
                Boolean.parseBoolean(x[1]),
                40,
                200
            );
            Position p = Position.initiale(0);
            String[] t = x[2].split(";");
            for (int i = 0; i < t.length; i += 2) {
                String[] c = t[i].split(":");
                String legaux = r
                    .coupsLegaux(p)
                    .stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
                boolean ok = !r.estFinie(p) && legaux.equals(c[1]);
                p = r.jouerCoup(p, Integer.parseInt(c[0]));
                String etat = join(p.cases()) + "/" + join(p.scores());
                if (!ok || !etat.equals(t[i + 1])) {
                    if (ecarts < 3) System.out.println(
                        x[0] +
                            " " +
                            x[1] +
                            " coup " +
                            i / 2 +
                            " joue " +
                            c[0] +
                            " legaux java " +
                            legaux +
                            " js " +
                            c[1] +
                            " java " +
                            etat +
                            " js " +
                            t[i + 1] +
                            " ok " +
                            ok
                    );
                    ecarts++;
                    break;
                }
            }
            if (!r.estFinie(p)) ecarts++;
        }
        System.out.println(parties + " parties, ecarts " + ecarts);
    }

    static String join(int[] v) {
        return Arrays.stream(v).mapToObj(String::valueOf).collect(Collectors.joining(","));
    }
}
