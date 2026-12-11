import java.io.File;
import java.lang.reflect.*;
import java.util.ArrayList;

public class Fichier extends FileComposite{
    private ArrayList<Field> attributs;
    private ArrayList<Method> methodes;
    private ArrayList<Constructor<?>> constructeurs;

    public Fichier(File f){
        attributs = new ArrayList<>();
        methodes = new ArrayList<>();
        constructeurs = new ArrayList<>();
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

    @Override
    public String afficher(String s) {
        return this.file.getName();
    }

    public String getNom(){
        String nom = this.file.getName();
        // Permet de retirer le .java à la fin du nom
        return nom.substring(0, nom.length()-5);

    }

    public String getType(){
        // On récupère le fichier class du fichier .java actuel
        Class<?> c = this.file.getClass();
        if (c.isInterface()){
            return "I";
        }
        return "C";
    }
}
