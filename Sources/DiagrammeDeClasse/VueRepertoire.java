package DiagrammeDeClasse;

import javafx.scene.control.TextArea;

public class VueRepertoire extends TextArea implements Observateur{
    @Override
    public void actualiser(Sujet s) {

        String arbo = ((Modele)s).getArborescence();
        System.out.println(arbo);

    }
}
