import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;


public class ControleurAjoutClasse implements EventHandler<ActionEvent> {
    Modele mod;

    public ControleurAjoutClasse(Modele m){
        this.mod = m;
    }
    @Override
    public void handle(ActionEvent actionEvent) {
        Button btn = (Button) actionEvent.getSource();
        if(btn.getText().equals("Ajouter une classe")){
            System.out.println("Ajout d'une classe vide");
        }
    }
}
