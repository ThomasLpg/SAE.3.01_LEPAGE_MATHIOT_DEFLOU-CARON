import java.io.File;

public class Fichier extends FileComposite{



    public Fichier(File f){
        this.file = f;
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
