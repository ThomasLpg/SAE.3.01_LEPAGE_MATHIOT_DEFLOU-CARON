import java.util.ArrayList;

public class Modele implements Sujet{
    private ArrayList<Observateur> observateurs;

    Repertoire repertoire;

    public Modele(Repertoire arbo) throws Exception {
        observateurs = new ArrayList<>();
        if (arbo!= null) this.repertoire = arbo;
        else throw new Exception("Repertoire inéxistant");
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
