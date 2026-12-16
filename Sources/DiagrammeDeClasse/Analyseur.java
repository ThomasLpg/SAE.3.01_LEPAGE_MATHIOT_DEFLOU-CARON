package DiagrammeDeClasse;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class Analyseur {

    public ArrayList<Class<?>> analyser(Repertoire dir, String packg, ArrayList<Class<?>> recurslisteClasse){
        String prefixePackage;
        if (packg == null) prefixePackage = "";
        else prefixePackage = packg;

        for (FileComposite file : dir.getArbo()) {
            if(file instanceof Fichier){
                String maClasse = ((Fichier) file).getNom();
                String nomComplet;
                if (prefixePackage.isEmpty()) nomComplet = maClasse;
                else nomComplet = prefixePackage + "." + maClasse;
                //System.out.println(maClasse);
                try {
                    Class<?> classe = Class.forName(nomComplet);
                    ((Fichier) file).ajoutAttribut(classe.getDeclaredFields());
                    ((Fichier) file).ajoutMethode(classe.getDeclaredMethods());
                    ((Fichier) file).ajoutConstructeur(classe.getDeclaredConstructors());

                    Class<?> classeMere = classe.getSuperclass();
                    if (classeMere != null) {
                        ((Fichier) file).setClasseMere(classeMere);
                    }

                    Class<?>[] interfaces = classe.getInterfaces();
                    ((Fichier) file).ajoutInterfaces(interfaces);

                    recurslisteClasse.add(classe);

                    //System.out.println("Classe trouvée : " + classe.getName());
                } catch (ClassNotFoundException e) {
                    System.err.println("Classe introuvable : " + nomComplet);
                }
            }
            else if(file instanceof Repertoire){
                String nomDossier = ((Repertoire) file).getNom();
                String sousPackage;
                if(prefixePackage.isEmpty()) sousPackage = nomDossier;
                else sousPackage = prefixePackage + "." + nomDossier;

                //System.out.println("Package : " + sousPackage);

                analyser((Repertoire) file , sousPackage, recurslisteClasse);
            }

        }
        analyserAssociation(dir, recurslisteClasse);
        return recurslisteClasse;
    }

    public void analyserAssociation(Repertoire dir, ArrayList<Class<?>> listeClass) {

        for (FileComposite file : dir.getArbo()) {

            if (file instanceof Fichier) {
                for (Field f : ((Fichier) file).getAttributs()) {
                    Class<?> type = f.getType();
                    if (listeClass.contains(type)) {
                        ((Fichier) file).ajoutAssociation(type);
                    }
                }
            } else if (file instanceof Repertoire) {
                analyserAssociation((Repertoire) file, listeClass);
            }
        }
    }
}
