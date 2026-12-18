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
    // strategieDisplay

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

    public String attributsFormatDiagramme(){
        String affichage = "";
        for (Field at : this.attributs){
            affichage += Modifier.toString(at.getModifiers()) + " ";
            affichage += at.getType().getSimpleName() + " ";
            affichage += at.getName() + "\n";
        }
        return affichage;
    }
    public String methodesFormatDiagramme(){
        String affichage = "";
        for (Method mt : this.methodes){
            affichage += Modifier.toString(mt.getModifiers()) + " ";
            affichage += mt.getReturnType().getSimpleName() + " ";
            affichage += mt.getName() + "(";
            Parameter[] p = mt.getParameters();
            for (int i = 0 ; i < p.length ; i++){
                affichage += p[i].getType().getSimpleName();
                if (i < p.length-1){
                    affichage += ", ";
                }
            }
            affichage += ")\n";

        }
        return affichage;
    }
    public String constructeursFormatDiagramme(){
        String affichage = "";

        for (Constructor c : this.constructeurs){
            affichage += Modifier.toString(c.getModifiers()) + " ";
            affichage += this.getNom() + "(";
            Parameter[] p = c.getParameters();
            for (int i = 0 ; i < p.length ; i++){
                affichage += p[i].getType().getSimpleName();
                if (i < p.length-1){
                } else {
                    affichage += ", ";
                }
            }
            affichage += ")\n";
        }

        return affichage;
    }
}
