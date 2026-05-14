package tp;

import java.io.*;
import static java.lang.System.*;
import java.util.Date;

/*Exercice 2 - Methode 1*/
public class Main3 {
    public static void main(String[] args) throws IOException {

        out.println("=== Exercice 2 - Methode 1 : FilenameFilter ===\n");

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
        out.println("\nliste des elements commencant par la lettre b.................................");
        for (File element : rep.listFiles(new Filtre('b'))) {
            out.print(element.getName() + "\t");
            if (element.getName().length() < 8) out.print("\t");
            if (element.isDirectory()) out.print("<REP>\t");
            out.printf("%tc", new Date(element.lastModified()));
            out.printf("\t%5d octets\n", element.length());
        }
    }
}
class Filtre implements FilenameFilter {
    private char lettre;

    public Filtre(char lettreDébut) {
        lettre = lettreDébut;
    }

    public boolean accept(File repFiltre, String nom) {
        return nom.charAt(0) == lettre;
    }
}
