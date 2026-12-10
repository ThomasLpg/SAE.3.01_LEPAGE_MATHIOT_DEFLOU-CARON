import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestFonctionnalite1 {





    @Test
    public void testLectureRepertoireSimple(){
        // Initialisation
        File chemin = new File("tests/Iteration1/SousPackage/");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher("\t");

        // Vérification
        assertEquals("SousPackage\n\tTest3.java\n\tTest4.java\n", res);
    }

    @Test
    public void testLectureRepertoireRecursive(){
        // Initialisation
        File chemin = new File("tests/Iteration1/");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher("\t");

        // Vérification
        assertEquals("Iteration1\n\tSousPackage\n\t\t" +
                "Test3.java\n\t\t" +
                "Test4.java\n\t" +
                "Test1.java\n\t" +
                "Test2.java\n", res);
    }

}
