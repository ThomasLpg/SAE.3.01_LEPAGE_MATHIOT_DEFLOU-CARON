package DiagrammeDeClasse;

import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;

import java.util.ArrayList;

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


    public ArrayList<Shape> getFleche() {
        ArrayList<Shape> composants = new ArrayList<>();
        Line line = new Line();

        line.setStartX(this.cooDepart[0]);
        line.setStartY(this.cooDepart[1]);

        line.setEndX(this.cooArrivee[0]);
        line.setEndY(this.cooArrivee[1]);

        switch (this.typeLiaison){
            case "Heritage" :
                line.setStroke(Color.BLACK);
                composants.add(line);
                //Triangle rempli
                break;
            case "Implementation" :
                line.setStroke(Color.BLACK);
                composants.add(line);
                // Trait pointillé
                line.getStrokeDashArray().addAll(5.0, 5.0) ;
                // Triangle vide
                break;

            case "Association" :
                line.setStroke(Color.BLACK);
                composants.add(line);
                // Forme en v

        }
        return composants;
    }
}
