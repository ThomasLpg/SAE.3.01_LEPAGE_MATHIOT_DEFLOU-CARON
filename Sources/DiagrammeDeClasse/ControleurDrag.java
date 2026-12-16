package DiagrammeDeClasse;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

public class ControleurDrag implements EventHandler<MouseEvent> {
    private Modele mod;

    public ControleurDrag(Modele m){
        this.mod = m;
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        boolean rls = mouseEvent.isDragDetect();
        if ((rls) && (this.mod.aFichier())){
            double x = mouseEvent.getSceneX();
            double y = mouseEvent.getSceneY();
            this.mod.ajouterVueFichier(x, y);
        }
    }
}
