import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestFonctionnalite1 {





    @Test
    public void testLectureRepertoireSimple(){
        // Initialisation
        File chemin = new File("Sources");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher();

        // Vérification
        assertEquals("Sources\n\tFichier.java\n\tFileComposite.java\n\tMain.java" +
                "\n\tRepertoire.java\n", res);
    }

    @Test
    public void testLectureRepertoireRecursive(){
        // Initialisation
        File chemin = new File("Documents");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher();

        // Vérification
        assertEquals("Documents\n\tIteration1\n\t" +
                "Iteration2\n\t" +
                "Iteration3\n\t" +
                "Iteration4\n\t" +
                "Iteration5\n\t" +
                "Iteration6\n", res);
    }

}
