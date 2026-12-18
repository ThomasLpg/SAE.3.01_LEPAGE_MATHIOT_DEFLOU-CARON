package DiagrammeDeClasse;

import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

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


        vb.getChildren().addAll(sp, separateur1, attributs, separateur2, methodes);
        vb.setBackground(Background.fill(Color.BEIGE));
        vb.setBorder(Border.stroke(Color.BLACK));

        // On récupère la largeur de la VBox : le -1 veut dire qu'on ne fais pas attention à la hauteur
        double largeur = vb.prefWidth(-1);
        separateur1.setEndX(largeur);
        separateur2.setEndX(largeur);


        vb.setUserData(f);
        vb.setLayoutX(coo[0]);
        vb.setLayoutY(coo[1]);
        this.getChildren().add(vb);
    }
}
