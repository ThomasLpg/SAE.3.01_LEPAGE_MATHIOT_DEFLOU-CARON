package DiagrammeDeClasse;

import java.io.File;
import java.lang.reflect.*;
import java.util.ArrayList;

public class Fichier extends FileComposite{
    private ArrayList<Field> attributs;
    private ArrayList<Method> methodes;
    private ArrayList<Constructor<?>> constructeurs;
    private Class<?> classeMere;
    private ArrayList<Class<?>> interfaces;
    private ArrayList<Class<?>> associations;
    private double x, y;

    public Fichier(File f){
        attributs = new ArrayList<>();
        methodes = new ArrayList<>();
        constructeurs = new ArrayList<>();
        classeMere = null;
        interfaces = new ArrayList<>();
        associations = new ArrayList<>();
        this.file = f;
    }

    public void ajoutAttribut(Field[] f){
        for(Field field : f){
            attributs.add(field);
        }

    }

    public void ajoutMethode(Method[] m){
        for(Method methode : m){
            methodes.add(methode);
        }
    }

    public void ajoutConstructeur(Constructor<?>[] c){
        for(Constructor<?> constructeur : c){
            constructeurs.add(constructeur);
        }
    }

    public void ajoutInterfaces(Class<?>[] c){
        for(Class<?> interf : c){
            interfaces.add(interf);
        }
    }

    public void ajoutAssociation(Class<?> c){
            associations.add(c);
    }

    public void setClasseMere(Class<?> classeMere) {this.classeMere = classeMere;}

    @Override
    public String afficher(String s) {
        return this.file.getName();
    }

    @Override
    public String getNom(){
        String nom = this.file.getName();
        return nom.substring(0, nom.length()-6);

    }

    public ArrayList<Field> getAttributs() {
        return attributs;
    }

    public ArrayList<Method> getMethodes() {
        return methodes;
    }

    public ArrayList<Constructor<?>> getConstructeurs() {
        return constructeurs;
    }

    public Class<?> getClasseMere() {return classeMere;}

    public ArrayList<Class<?>> getInterfaces() {return interfaces;}

    public ArrayList<Class<?>> getAssociations() {return associations;}

    @Override
    public boolean equals(Object obj) {
        return ((Fichier) obj).getNom().equals(this.getNom()) && ((Fichier) obj).getAttributs().equals(this.attributs) && ((Fichier) obj).getMethodes().equals(this.methodes) && ((Fichier) obj).getConstructeurs().equals(this.constructeurs) ;
    }


    public double[] getCoordonnees(){
        return new double[]{this.x, this.y};
    }

    public void setCoordonnees(double x, double y){
        this.x = x;
        this.y = y;
    }
}
