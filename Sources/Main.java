import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage stage) throws Exception {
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

        Button imorterPackage = new Button("Importer");
        VBox arboressence = new VBox();
        arboressence.setStyle("-fx-border-color: black;-fx-border-width: 0 2 2 2;");
        arboressence.setPadding(new Insets(10));
        arboressence.setMinWidth(largeurEcran * 0.15);
        arboressence.getChildren().add(imorterPackage);



        BorderPane ui = new BorderPane();
        ui.setTop(navigation);
        ui.setLeft(arboressence);

        //La fenêtre prend 80% de la taille de l'écran
        Scene scene = new Scene(ui, largeurEcran * 0.8, hauteurEcran * 0.8);
                stage.setTitle("MT²");
        stage.setScene(scene);
        stage.show();
    }
}