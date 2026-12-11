import java.io.File;
import java.util.ArrayList;

public class Repertoire extends FileComposite {
    private ArrayList<FileComposite> arbo = new ArrayList<>();

    public Repertoire(File dir){
        this.file = dir;
        File[] liste = dir.listFiles();
        if(liste!=null){
            for (File item : liste){
                if (item.isFile()){
                    if (item.getName().endsWith(".java"))
                        arbo.add(new Fichier(item));
                } else if (item.isDirectory()){
                    arbo.add(new Repertoire(item));
                }
            }
        }

    }

    @Override
    public String afficher(String s) {
        String ch = this.file.getName() + "\n";
        for (FileComposite f : this.arbo){
            if (f instanceof Repertoire){
                ch += s + f.afficher(s + "\t");
            } else {
                ch += s + f.afficher(s) + "\n";
            }
        }
        return ch;
    }

    public ArrayList<FileComposite> getArbo() {
        return arbo;
    }
}
