import java.io.File;

public class Fichier extends FileComposite{

    public Fichier(File f){
        this.file = f;
    }
    @Override
    public void afficher() {
        System.out.println("\t" + file.getName());
    }
}
