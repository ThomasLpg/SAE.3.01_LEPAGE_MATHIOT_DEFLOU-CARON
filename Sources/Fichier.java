import java.io.File;

public class Fichier extends FileComposite{

    public Fichier(File f){
        this.file = f;
    }
    @Override
    public String afficher() {
        return file.getName() + "\n";
    }
}
