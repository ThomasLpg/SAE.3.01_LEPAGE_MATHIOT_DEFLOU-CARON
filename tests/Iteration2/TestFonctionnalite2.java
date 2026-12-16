package Iteration2;

import DiagrammeDeClasse.Analyseur;
import DiagrammeDeClasse.Fichier;
import DiagrammeDeClasse.Repertoire;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestFonctionnalite2 {
    private Analyseur analy = new Analyseur();
    private Repertoire dir = new Repertoire(new File("out/test/SAE.3.01_LEPAGE_MATHIOT_DEFLOU-CARON/Iteration2"));
    private ArrayList<Class<?>> classes;

    @BeforeEach
    public void init(){
        classes  = new ArrayList<>() ;
        classes = analy.analyser(dir, "Iteration2", classes);
    }

    @Test
    public void testRecuperationClasseMere(){
        Fichier f = dir.get("Test1");
        Class<?> classeMere = f.getClasseMere();

        System.out.println("La classe mere de Test1 est: " + classeMere.getSimpleName());
        assertEquals("Test2",classeMere.getSimpleName());
    }

    @Test
    public void testRecuperationInterfaces(){
        Fichier f = dir.get("Test2");
        ArrayList<Class<?>> interfaces = f.getInterfaces();
        String inter = interfaces.getFirst().getSimpleName();

        System.out.println("La classe Test2  a pour interface: " + inter);
        assertEquals("Test3", inter);
    }

    @Test
    public void testRecuperationAssociations(){
        Fichier f = dir.get("Test2");
        ArrayList<Class<?>> associations = f.getAssociations();
        String asso = associations.getFirst().getSimpleName();

        System.out.println("La classe test2 a pour association: " + asso);
        assertEquals("Test4", asso);
    }
}
