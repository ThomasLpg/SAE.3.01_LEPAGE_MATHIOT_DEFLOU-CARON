package DiagrammeDeClasse;

import javafx.event.EventHandler;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

public class ControleurSelection implements EventHandler<MouseEvent> {
    private Modele mod;

    public ControleurSelection(Modele m){
        this.mod = m;
    }

    @Override
    public void handle(MouseEvent clic){
        VBox vb = (VBox)clic.getSource();

        Fichier f = (Fichier)vb.getUserData();

        if(clic.getButton() == MouseButton.PRIMARY || clic.getButton() == MouseButton.SECONDARY){
            mod.setFichierSelect(f);
            System.out.println(mod.getFichierSlect().getNom());
        }
    }
}
