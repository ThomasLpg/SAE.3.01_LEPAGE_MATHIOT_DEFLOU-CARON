import DiagrammeDeClasse.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.show();
        Modele modele = new Modele();

        ControleurImport controleurImport = new ControleurImport(modele);
        ControleurDir controleurDir = new ControleurDir(modele);
        ControleurDrag controleurDrag = new ControleurDrag(modele);

        double largeurEcran = Screen.getPrimary().getVisualBounds().getWidth();
        double hauteurEcran = Screen.getPrimary().getVisualBounds().getHeight();

        Button newProject = new Button("Nouveau Projet");
        Button addClass = new Button("Ajouter une classe");

        ComboBox<String> export = new ComboBox<>();
        export.setValue("Exporter");
        export.getItems().add("Image");
        export.getItems().add("PlantUML");

        HBox navigation = new HBox();

        navigation.getChildren().addAll(newProject, export, addClass);
        navigation.setPadding(new Insets(10));
        navigation.setStyle("-fx-border-color: black;-fx-border-width: 2;");
        navigation.setSpacing(largeurEcran * 0.025);


        VBox arboressence = new VBox();
        arboressence.setSpacing(hauteurEcran * 0.025);

        Button importerPackage = new Button("Importer");
        importerPackage.setOnAction(controleurImport);

        VueRepertoire vueRepertoire = new VueRepertoire();
        vueRepertoire.setOnMouseClicked(controleurDir);

        vueRepertoire.setMaxWidth(largeurEcran * 0.2);
        arboressence.getChildren().addAll(importerPackage, vueRepertoire);

        modele.enregistrerObservateur(vueRepertoire);


        // Drag
        VueDiagramme vueDiagramme = new VueDiagramme();
        vueDiagramme.setOnMouseClicked(controleurDrag);
        modele.enregistrerObservateur(vueDiagramme);

        arboressence.setStyle("-fx-border-color: black;-fx-border-width: 0 2 2 2;");
        arboressence.setPadding(new Insets(10));
        arboressence.setMinWidth(largeurEcran * 0.15);

        // Paneau general
        BorderPane ui = new BorderPane();
        ui.setTop(navigation);
        ui.setLeft(arboressence);
        ui.setCenter(vueDiagramme);

        //La fenêtre prend 80% de la taille de l'écran
        Scene scene = new Scene(ui, largeurEcran * 0.8, hauteurEcran * 0.8);
        stage.setTitle("MT²");
        stage.setScene(scene);

    }
}