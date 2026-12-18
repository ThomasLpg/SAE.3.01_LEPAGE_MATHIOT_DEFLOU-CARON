package DiagrammeDeClasse;

import java.io.File;
import java.util.ArrayList;

public class Modele implements Sujet{
    private String cheminPackage = "";
    private String arborescence = "";
    private Analyseur analy;
    private ArrayList<Observateur> observateurs;
    private Repertoire repertoire;
    private Fichier fichierCourant;
    private Fichier fichierSelect;
    private ArrayList<Fichier> fichiersDiagramme;
    private ArrayList<Fleche> listeFleche;

    public Modele() throws Exception {
        this.observateurs = new ArrayList<>();
        this.analy = new Analyseur();
        this.fichiersDiagramme = new ArrayList<>();
        this.listeFleche = new ArrayList<>();
    }

    public boolean aFichier(){
        return this.fichierCourant != null;
    }

    public void ajouterVueFichier(double x, double y){
        this.fichierCourant.setCoordonnees(x, y);
        this.fichiersDiagramme.add(this.fichierCourant);
        this.notifierObservateur();
        this.dessinerFleches();
    }

    public Fichier getFichier(){
        return this.fichierCourant;
    }
    public void chargerPackage() throws Exception {
        if(this.cheminPackage == null){
            throw new Exception("Package inéxistant");
        }
        // File doit être un directory ici
        repertoire = new Repertoire(new File(this.cheminPackage));

        ArrayList<Class<?>> classes = new ArrayList<>() ;

        //Le deuxieme parametre doit etre le nom du package choisit
        //En dur pour l'instant
        analy.analyser(repertoire, "DiagrammeDeClasse", classes);

        this.arborescence = repertoire.afficher("\t");

        this.notifierObservateur();
    }

    public void setFichierSelect(Fichier f){
        this.fichierSelect = f;
    }

    public Fichier getFichierSlect() {
        return this.fichierSelect;
    }


    public void setCheminPackage(String c){
        this.cheminPackage = c;
    }

    public String getArborescence() {
        return arborescence;
    }

    public Repertoire getRepertoire() {
        return repertoire;
    }

    public void setFichierCourant(Fichier f) {
        this.fichierCourant = f;
    }

    public Fichier getFichierCourant() {
        return fichierCourant;
    }

    @Override
    public void enregistrerObservateur(Observateur o) {
        this.observateurs.add(o);
    }

    @Override
    public void suprimerObservateur(Observateur o) {
        this.observateurs.remove(o);
    }

    public void ajouterFleche(Fleche f){
        this.listeFleche.add(f);
    }

    public void supprimerFleche(Fleche f){
        this.listeFleche.remove(f);
    }

    public ArrayList<Fleche> getListeFleche(){
        return this.listeFleche;
    }


    public void dessinerFleches(){
        for(Fichier f : this.fichiersDiagramme){
            Class<?> classMere = f.getClasseMere();
            Fichier fMere = null;
            if(classMere != null){
                String nomMere;
                nomMere = classMere.getSimpleName();
                for(Fichier fichier : this.fichiersDiagramme){
                    if(fichier.getNom().equals(nomMere)){
                        fMere = fichier;
                    }
                }
                if(fMere!=null){
                    Fleche flecheMere = new Fleche(f, fMere, "Heritage");
                    flecheMere.dessiner();
                    listeFleche.add(flecheMere);
                }
            }

            ArrayList<Class<?>> interfaces = f.getInterfaces();
            for(Class<?> i : interfaces){
                String nomInterface = i.getSimpleName();
                Fichier fInterface = null;
                if(!interfaces.isEmpty()){
                    for(Fichier fichier : this.fichiersDiagramme){
                        if(fichier.getNom().equals(nomInterface)){
                            fInterface = fichier;
                        }
                    }
                    if(fInterface!=null){
                        Fleche flecheInter = new Fleche(f, fInterface, "Implementation");
                        flecheInter.dessiner();
                        listeFleche.add(flecheInter);
                    }
                }
            }

            ArrayList<Class<?>> associations = f.getAssociations();
            for(Class<?> i : associations){
                String nomAssos = i.getSimpleName();
                Fichier fAssos = null;
                if(!associations.isEmpty()){
                    for(Fichier fichier : this.fichiersDiagramme){
                        if(fichier.getNom().equals(nomAssos)){
                            fAssos = fichier;
                        }
                    }
                    if(fAssos!=null){
                        Fleche flecheAssoc = new Fleche(f, fAssos, "Association");
                        flecheAssoc.dessiner();
                        listeFleche.add(flecheAssoc);
                    }
                }
            }
        }
        System.out.println(this.listeFleche.size());
        this.notifierObservateur();
    }

    @Override
    public void notifierObservateur() {
        for(Observateur observateur : observateurs){
            observateur.actualiser(this);
        }
    }
}
