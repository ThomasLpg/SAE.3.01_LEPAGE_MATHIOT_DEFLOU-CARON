package DiagrammeDeClasse;

import javafx.event.EventHandler;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseEvent;

public class ControleurDir implements EventHandler<MouseEvent> {
    private Modele mod;

    public ControleurDir(Modele m){
        this.mod = m;
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        if(mouseEvent.getSource() instanceof TreeView<?> treeView){
            TreeItem<FileComposite> itemSelect = (TreeItem<FileComposite>) treeView.getSelectionModel().getSelectedItem();

            if (itemSelect != null) {
                if(itemSelect.getValue() instanceof Fichier){
                    mod.setFichierCourant((Fichier) itemSelect.getValue());

                }
                if(itemSelect.getValue() instanceof Repertoire){
                    mod.setFichierCourant(null);
                }
                System.out.println(mod.getFichierCourant());
            }

        }
    }
}
