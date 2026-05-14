package tp;

import java.io.*;
import static java.lang.System.*;
import java.util.Date;

/* Exercice 1 - Methode 2 */
public class Main2 {
    public static void main(String[] args) throws IOException {

        out.println("=== Exercice 1 - Methode 2 : list() ===\n");

        out.println("Repertoire courant : " + System.getProperty("user.dir"));

        File rep = new File(".");

        out.println("Chemin relatif : " + rep.getPath());
        out.println("Chemin absolu  : " + rep.getAbsolutePath());

        // Affichage des racines
        for (File racine : File.listRoots())
            out.println("Racine : " + racine);

        out.println();

        // list() retourne String[] (noms seulement)
        String[] noms = rep.list();

        if (noms != null) {
            // Affichage des REPERTOIRES
            for (String nom : noms) {
                File f = new File(rep, nom);
                if (f.isDirectory()) {
                    out.print(nom + "\t");
                    if (nom.length() < 8)
                        out.print("\t");
                    out.println("<REP>");
                }
            }

            // Affichage des FICHIERS
            for (String nom : noms) {
                File f = new File(rep, nom);
                if (f.isFile()) {
                    out.print(nom + "\t");
                    if (nom.length() < 8)
                        out.print("\t");
                    out.printf("%tc", new Date(f.lastModified()));
                    out.printf("\t%10d octets\n", f.length());
                }
            }
        }
    }
}
