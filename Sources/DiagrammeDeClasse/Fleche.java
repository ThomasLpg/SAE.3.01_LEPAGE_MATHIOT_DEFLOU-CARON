package DiagrammeDeClasse;

public class Fleche {
    private Fichier fichierDepart;
    private Fichier fichierArrivee;
    private String typeLiaison;

    private double[] cooDepart;
    private double[] cooArrivee;

    public Fleche(Fichier d, Fichier a, String type){
        this.fichierDepart = d;
        this.fichierArrivee = a;
        this.typeLiaison = type;
    }

    public String getTypeLiaison() {
        return typeLiaison;
    }

    public double[] getCooDepart() {
        return cooDepart;
    }

    public double[] getCooArrivee() {
        return cooArrivee;
    }


    public void dessiner(){
        this.cooDepart = fichierDepart.getCoordonnees();
        this.cooArrivee = fichierArrivee.getCoordonnees();
    }


}
