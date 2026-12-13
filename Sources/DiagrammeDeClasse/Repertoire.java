package DiagrammeDeClasse;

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
                    if (item.getName().endsWith(".class"))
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
            } else if (f instanceof Fichier) {
                String ligne = f.afficher(s);
                if (ligne.endsWith(".class") ){
                    ligne = ligne.substring(0, ligne.length() - 6);
                }
                ch += s + ligne + "\n";
            }
        }
        return ch;
    }

    public ArrayList<FileComposite> getArbo() {
        return arbo;
    }

    public ArrayList<Fichier> getFichiers(){
        ArrayList<Fichier> fichiers = new ArrayList<>();
        for (FileComposite f : arbo){
            if (f instanceof Fichier){
                fichiers.add((Fichier) f);
            }
        }
        return fichiers;
    }

    public Fichier get(String nomFichier){
        Fichier res = new Fichier(new File(nomFichier));
        for (FileComposite f : this.arbo){
            if (f instanceof Fichier){
                if(f.getNom().equals(nomFichier)){
                    res = (Fichier) f;
                }
            } else if (f instanceof Repertoire) {
                Fichier fichier = ((Repertoire) f).get(nomFichier);
                if(fichier != null){
                    res = fichier;
                }
            }
        }
        return res;
    }
}
