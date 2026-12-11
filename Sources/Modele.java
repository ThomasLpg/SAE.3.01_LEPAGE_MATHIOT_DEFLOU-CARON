import java.io.File;
import java.util.ArrayList;

public class Modele implements Sujet{
    private ArrayList<Observateur> observateurs;
    private ArrayList<Fichier> listeClasse;
    FileComposite repertoire;

    public Modele(FileComposite arbo) throws Exception {
        observateurs = new ArrayList<>();
        listeClasse = new ArrayList<>();
        if (arbo!= null) this.repertoire = arbo;
        else throw new Exception("Repertoire inéxistant");
    }

    //Finir à l'itération 6
    public void ajouterClass(){
        listeClasse.add(new Fichier());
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
