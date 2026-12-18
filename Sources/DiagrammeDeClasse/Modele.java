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
    private ArrayList<Fichier> fichiersDiagramme;
    // fichierClique;

    public Modele() throws Exception {
        this.observateurs = new ArrayList<>();
        this.analy = new Analyseur();
        this.fichiersDiagramme = new ArrayList<>();
    }

    public boolean aFichier(){
        return this.fichierCourant != null;
    }

    public void ajouterVueFichier(double x, double y){
        this.fichierCourant.setCoordonnees(x, y);
        this.fichiersDiagramme.add(this.fichierCourant);
        this.notifierObservateur();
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

    @Override
    public void notifierObservateur() {
        for(Observateur observateur : observateurs){
            observateur.actualiser(this);
        }
    }
}
