package Iteration1;

import DiagrammeDeClasse.Analyseur;
import DiagrammeDeClasse.Fichier;
import DiagrammeDeClasse.Repertoire;
import Iteration1.SousPackage.Test3;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.lang.reflect.*;
import java.util.ArrayList;

public class TestFonctionnalite2 {
    private Analyseur analy = new Analyseur();
    private Repertoire dir = new Repertoire(new File("out/test/SAE.3.01_LEPAGE_MATHIOT_DEFLOU-CARON/Iteration1"));
    private ArrayList<Class<?>> classes;

    @BeforeEach
    public void init(){
        classes  = new ArrayList<>() ;
        classes = analy.analyser(dir, "Iteration1", classes);
    }

    @Test
    public void testChargementPackage() {
        assertTrue(classes.contains(Test3.class));
    }

    @Test
    public void testRecuperationAttribut(){
        Fichier f = dir.get("Test4");
        ArrayList<Field> attributs = f.getAttributs();
        String attr = attributs.getFirst().getName();

        System.out.println("Attribut dans class 4 : " + attr);
        assertEquals("attributTest", attr);
    }


    @Test
    public void testRecuperationMethode() {
        Fichier f = dir.get("Test4");
        ArrayList<Method> methodes = f.getMethodes();
        String meth = methodes.getFirst().getName();

        System.out.println("Méthode dans class 4 : " + meth);
        assertEquals("testMethode", meth);
    }

    @Test
    public void testRecupererConstructeur(){
        Fichier f = dir.get("Test4");
        ArrayList<Constructor<?>> constructeurs = f.getConstructeurs();
        String cons = constructeurs.getFirst().getDeclaringClass().getSimpleName();

        System.out.println("Constructeur dans class 4 : " + cons);
        assertEquals("Test4", cons);
    }
}