package Iteration1;

import DiagrammeDeClasse.FileComposite;
import DiagrammeDeClasse.Repertoire;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestFonctionnalite1 {

    @Test
    public void testLectureRepertoireSimple(){
        // Initialisation
        File chemin = new File("out/test/SAE.3.01_LEPAGE_MATHIOT_DEFLOU-CARON/Iteration1/SousPackage/");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher("\t");

        // Vérification
        assertEquals("SousPackage\n\tTest3\n\tTest4\n", res);
    }

    @Test
    public void testLectureRepertoireRecursive(){
        // Initialisation
        File chemin = new File("out/test/SAE.3.01_LEPAGE_MATHIOT_DEFLOU-CARON/Iteration1/");
        FileComposite dossier = new Repertoire(chemin);

        // On récupère le résultat
        String res = dossier.afficher("\t");

        // Vérification
        assertEquals("Iteration1\n\tSousPackage\n\t\t" +
                "Test3\n\t\t" +
                "Test4\n\t" +
                "Test1\n\t" +
                "Test2\n\t" +
                "TestFonctionnalite1\n\t" +
                "TestFonctionnalite2\n", res);
    }

}
