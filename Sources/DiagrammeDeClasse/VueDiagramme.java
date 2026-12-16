package DiagrammeDeClasse;

import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

public class VueDiagramme extends StackPane implements Observateur {
    @Override
    public void actualiser(Sujet s) {
        Modele m = (Modele) s;
        double[] coo = m.getFichier().getCoordonnees();
        Rectangle r = new Rectangle((int) coo[0], (int) coo[1], 100, 100);
        this.getChildren().add(r);
    }
}
