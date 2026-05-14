package tp;

import java.io.*;
import static java.lang.System.*;
import java.util.Date;

/* Exercice 2 - Methode 2*/
public class Main4 {
    public static void main(String[] args) throws IOException {

        out.println("=== Exercice 2 - Methode 2 : FileFilter ===\n");

        File rep = new File(".");

        // Affichage SANS filtre
        out.println("liste de tous les elements.......................................................");
        for (File element : rep.listFiles()) {
            out.print(element.getName() + "\t");
            if (element.getName().length() < 8) out.print("\t");
            if (element.isDirectory()) out.print("<REP>\t");
            out.printf("%tc", new Date(element.lastModified()));
            out.printf("\t%5d octets\n", element.length());
        }

        // Affichage 
        out.println("\nliste des elements commencant par la lettre b (via FileFilter)................");
        for (File element : rep.listFiles(new FiltreFile('b'))) {
            out.print(element.getName() + "\t");
            if (element.getName().length() < 8) out.print("\t");
            if (element.isDirectory()) out.print("<REP>\t");
            out.printf("%tc", new Date(element.lastModified()));
            out.printf("\t%5d octets\n", element.length());
        }
    }
}

class FiltreFile implements FileFilter {
    private char lettre;

    public FiltreFile(char lettreDébut) {
        lettre = lettreDébut;
    }

    public boolean accept(File fichier) {
        return fichier.getName().charAt(0) == lettre;
    }
}
