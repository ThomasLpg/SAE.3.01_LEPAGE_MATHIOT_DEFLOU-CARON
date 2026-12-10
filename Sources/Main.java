import java.io.File;

public class Main{
    public static void main(String[] args){
        File chemin = new File("Sources");
        FileComposite dossier = new Repertoire(chemin);
        dossier.afficher("\t");
    }
}