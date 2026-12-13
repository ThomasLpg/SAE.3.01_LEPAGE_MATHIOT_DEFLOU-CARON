package DiagrammeDeClasse;

public interface Sujet {
    public void enregistrerObservateur(Observateur o );
    public void suprimerObservateur(Observateur o );
    public void notifierObservateur();

}
