package DiagrammeDeClasse;

import java.io.File;

public abstract class FileComposite {
    protected File file;
    public abstract String afficher(String s);
    public String getNom(){
        return this.file.getName();
    }
    public String toString(){
        return this.getNom();
    }
}
