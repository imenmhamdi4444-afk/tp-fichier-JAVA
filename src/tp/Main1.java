package tp;

import java.io.*;
import static java.lang.System.*;
import java.util.Date;

/* Exercice 1 - Methode 1 */
public class Main1 {
    public static void main(String[] args) throws IOException {

        out.println("=== Exercice 1 - Methode 1 : listFiles() ===\n");

        out.println("Repertoire courant : " + System.getProperty("user.dir"));

        File rep = new File(".");

        out.println("Chemin relatif : " + rep.getPath());
        out.println("Chemin absolu  : " + rep.getAbsolutePath());

        // Affichage des racines
        for (File element : File.listRoots())
            out.println("Racine : " + element);

        out.println();

        File[] elements = rep.listFiles();

        if (elements != null) {
            // Affichage des REPERTOIRES
            for (File element : elements) {
                if (element.isDirectory()) {
                    out.print(element.getName() + "\t");
                    if (element.getName().length() < 8)
                        out.print("\t");
                    out.println("<REP>");
                }
            }

            // Affichage des FICHIERS
            for (File element : elements) {
                if (element.isFile()) {
                    out.print(element.getName() + "\t");
                    if (element.getName().length() < 8)
                        out.print("\t");
                    out.printf("%tc", new Date(element.lastModified()));
                    out.printf("\t%10d octets\n", element.length());
                }
            }
        }
    }
}
