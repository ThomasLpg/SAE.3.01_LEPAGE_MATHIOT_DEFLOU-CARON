package DiagrammeDeClasse;

import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;

public class VueRepertoire extends TreeView<FileComposite> implements Observateur{
    @Override
    public void actualiser(Sujet s) {
        FileComposite item = null;
        if (s instanceof Modele && ((Modele) s).getRepertoire() != null){
            item = ((Modele)s).getRepertoire();
        }

        TreeItem<FileComposite> noeud =  construireNoeud(item);
        this.setRoot(noeud);

        //Affichage terminal : itération 1
        String arbo = ((Modele)s).getArborescence();
        System.out.println(arbo);

    }

    public TreeItem<FileComposite> construireNoeud(FileComposite item){
        TreeItem<FileComposite> noeud = new TreeItem<>(item);

        if(item instanceof Repertoire){
            for(FileComposite enfant : ((Repertoire) item).getArbo()){
                noeud.getChildren().add(construireNoeud(enfant));
            }
        }
        return noeud;
    }
}
