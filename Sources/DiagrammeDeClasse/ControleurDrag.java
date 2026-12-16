package DiagrammeDeClasse;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseDragEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class ControleurDrag implements EventHandler<MouseEvent> {
    private Modele mod;

    public ControleurDrag(Modele m){
        this.mod = m;
    }

    @Override
    public void handle(MouseEvent clic) {

        if (clic.getSource() instanceof Pane){
            if ((this.mod.aFichier())){
                double x = clic.getSceneX();
                double y = clic.getSceneY();
                this.mod.ajouterVueFichier(x, y);
                this.mod.setFichierCourant(null);
            }
        }
    }
}
