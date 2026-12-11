import java.io.File;
import java.util.ArrayList;

public class Fichier extends FileComposite{
    private String nom;
    private ArrayList<Attribut> attributs;
    private ArrayList<Methode> methodes;
    private ArrayList<Constructeur> constructeurs;

    public Fichier(File f){
        this.file = f;
    }

    public Fichier(){
        this.attributs = new ArrayList<>();
        this.methodes = new ArrayList<>();
        this.constructeurs = new ArrayList<>();
    }

    public void setNom(String n){
        this.nom = n;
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
