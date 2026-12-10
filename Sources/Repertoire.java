import java.io.File;
import java.util.ArrayList;

public class Repertoire extends FileComposite {

    private ArrayList<FileComposite> arbo = new ArrayList<>();

    public Repertoire(File dir){
        this.file = dir;
        File[] liste = dir.listFiles();
        for (File item : liste){
            if (item.isFile()){
                if (item.getName().endsWith(".java")) arbo.add(new Fichier(item));
            } else if (item.isDirectory()){
                arbo.add(new Repertoire(item));
            }
        }
    }

    @Override
    public String afficher() {
        String ch = this.file.getName() + "\n";
        for (FileComposite f : this.arbo){
            ch += "\t" + f.afficher();
        }
        return ch;
    }
}
