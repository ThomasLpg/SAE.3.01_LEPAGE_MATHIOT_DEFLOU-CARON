import java.io.File;
import java.lang.reflect.*;
import java.util.ArrayList;

public class Analyseur {

    public ArrayList<Class<?>> analyser(Repertoire dir, String packg){
        ArrayList<Class<?>> listClass = null;
        for (FileComposite file : dir.getArbo()) {
            String maClasse = ((Fichier) file).getNom();
            System.out.println(maClasse);
            try {
                Class<?> classe = Class.forName(packg + "." + maClasse);
                ((Fichier) file).ajoutAttribut(classe.getDeclaredFields());
                ((Fichier) file).ajoutMethode(classe.getDeclaredMethods());
                ((Fichier) file).ajoutConstructeur(classe.getDeclaredConstructors());
                
                System.out.println("Classe trouvée : " + classe.getName());
                // Ici, tu peux utiliser classe.getDeclaredMethods(), etc.
            } catch (ClassNotFoundException e) {
                System.err.println("Classe introuvable : " + maClasse);
            }
            return listClass;
        }
        return listClass;

    }
}
