import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class TestFonctionnalite2 {

    @Test
    public void testRecuperationAttribut() {
        Class<?> classe = Attribut.class;
        ArrayList<Attribut> listeAttributs = new ArrayList<>();
        for (Field f : classe.getDeclaredFields()) {
            listeAttributs.add(new Attribut(f));
        }

        listeAttributs.sort(Comparator.comparing(Attribut::getNom));

        //Attribut "nom" de la classe Attribut
        assertEquals("nom", listeAttributs.get(1).getNom());
        assertEquals("String", listeAttributs.get(1).getType());
        assertEquals("private", listeAttributs.get(1).getAnnotation());

        //Attribut "type" de la classe Attribut
        assertEquals("type", listeAttributs.getLast().getNom());
        assertEquals("String", listeAttributs.getLast().getType());
        assertEquals("private", listeAttributs.getLast().getAnnotation());

        //Attribut "annotation" de la classe Attribut
        assertEquals("annotation", listeAttributs.getFirst().getNom());
        assertEquals("String", listeAttributs.getFirst().getType());
        assertEquals("private", listeAttributs.getFirst().getAnnotation());


    }

    @Test
    public void testRecuperationMethode() {
        Class<?> classe = Attribut.class;
        ArrayList<Methode> methode = new ArrayList<>();
        for (Method m : classe.getDeclaredMethods()) {
            methode.add(new Methode(m));
        }
        methode.sort(Comparator.comparing(Methode::getNom));

        assertEquals("getAnnotation", methode.getFirst().getNom());
        assertEquals("public", methode.getFirst().getAnnotation());
        assertTrue(methode.getFirst().getParametres().isEmpty());
        assertEquals("String", methode.getFirst().getTypeRetour());

        assertEquals("getNom", methode.get(1).getNom());
        assertEquals("public", methode.get(1).getAnnotation());
        assertTrue(methode.get(1).getParametres().isEmpty());
        assertEquals("String", methode.get(1).getTypeRetour());

        assertEquals("getType", methode.getLast().getNom());
        assertEquals("public", methode.getLast().getAnnotation());
        assertTrue(methode.getLast().getParametres().isEmpty());
        assertEquals("String", methode.getLast().getTypeRetour());
    }

    @Test
    public void testRecupererConstructeur(){
        Class<?> classe = Attribut.class;
        ArrayList<Constructeur> constructeur = new ArrayList<>();
        for (Constructor<?> c : classe.getDeclaredConstructors()) {
            constructeur.add(new Constructeur(c));
        }
        constructeur.sort(Comparator.comparing(Constructeur::getNom));


        assertEquals("Attribut", constructeur.getFirst().getNom());
        assertEquals("public", constructeur.getFirst().getAnnotation());
        assertEquals("Field", constructeur.getFirst().getParametres().getFirst());
    }
}