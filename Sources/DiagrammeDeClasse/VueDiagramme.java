package DiagrammeDeClasse;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.ArrayList;

public class VueDiagramme extends Pane implements Observateur {
    @Override
    public void actualiser(Sujet s) {
        Modele m = (Modele) s;
        Fichier f = m.getFichier();
        double[] coo = f.getCoordonnees();

        VBox vb = new VBox();;
        StackPane sp = new StackPane();
        Text nomFichier = new Text(f.getNom());
        nomFichier.setFont(Font.font(20));
        sp.getChildren().add(nomFichier);
        Text attributs = new Text(f.attributsFormatDiagramme());
        attributs.setFont(Font.font(15));
        Text methodes = new Text(f.constructeursFormatDiagramme() + f.methodesFormatDiagramme());
        methodes.setFont(Font.font(15));

        Line separateur1 = new Line();
        Line separateur2 = new Line();
        separateur1.setStroke(Color.BLACK);
        separateur1.setStrokeWidth(2);

        separateur2.setStroke(Color.BLACK);
        separateur2.setStrokeWidth(2);


        vb.setUserData(f);
        ControleurSelection cs = new ControleurSelection(m);
        vb.setOnMouseClicked(cs);
        vb.setLayoutX(coo[0]);
        vb.setLayoutY(coo[1]);
        this.getChildren().add(vb);

        ArrayList<Fleche> listeFleche = m.getListeFleche();
        for(Fleche fleche : listeFleche){
            Line line = new Line();
            
            line.setStartX(fleche.getCooDepart()[0]);
            line.setStartY(fleche.getCooDepart()[1]);

            line.setEndX(fleche.getCooArrivee()[0]);
            line.setEndY(fleche.getCooArrivee()[1]);

            switch (fleche.getTypeLiaison()){
                case "Heritage" :
                    line.setStroke(Color.BLACK);
                    //Trait plein
                    //Triangle rempli
                    break;
                case "Implementation" :
                    line.setStroke(Color.BLACK);
                    // Trait pointillé
                    // Triangle vide
                    break;

                case "Association" :
                    line.setStroke(Color.BLACK);
                    // Trait plein
                    // Forme en v

            }
            this.getChildren().add(line);
        }

        vb.getChildren().addAll(sp, separateur1, attributs, separateur2, methodes);
        vb.setBackground(Background.fill(Color.BEIGE));
        vb.setBorder(Border.stroke(Color.BLACK));

        // On récupère la largeur de la VBox : le -1 veut dire qu'on ne fais pas attention à la hauteur
        double largeur = vb.prefWidth(-1);
        separateur1.setEndX(largeur);
        separateur2.setEndX(largeur);

    }
}
