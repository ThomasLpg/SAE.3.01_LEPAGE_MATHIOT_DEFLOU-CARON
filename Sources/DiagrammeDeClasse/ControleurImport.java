package DiagrammeDeClasse;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;


public class ControleurImport implements EventHandler<ActionEvent> {
    Modele mod;

    public ControleurImport(Modele m){
        this.mod = m;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Button btn =  (Button) actionEvent.getSource();
        if(btn.getText().equals("Importer")){
            mod.setCheminPackage("out/production/SAE.3.01_LEPAGE_MATHIOT_DEFLOU-CARON/DiagrammeDeClasse");
            try {
                this.mod.chargerPackage();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
