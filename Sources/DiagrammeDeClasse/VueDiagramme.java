package DiagrammeDeClasse;

import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class VueDiagramme extends StackPane implements Observateur {
    @Override
    public void actualiser(Sujet s) {
        Modele m = (Modele) s;
        Fichier f = m.getFichier();
        double[] coo = f.getCoordonnees();

        VBox vb = new VBox();
        Text nomFichier = new Text(f.getNom());
        vb.getChildren().add(nomFichier);
        vb.setBackground(Background.fill(Color.BEIGE));
        vb.setBorder(Border.stroke(Color.BLACK));
        vb.setLayoutX(coo[0]);
        vb.setLayoutY(coo[1]);
        this.getChildren().add(vb);
    }
}
