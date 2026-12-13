package DiagrammeDeClasse;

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
        return recurslisteClasse;

    }
}
