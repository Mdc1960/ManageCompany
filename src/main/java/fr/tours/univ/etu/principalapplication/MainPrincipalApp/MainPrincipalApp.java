package fr.tours.univ.etu.principalapplication.MainPrincipalApp;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

public class MainPrincipalApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        ControllerPrincipal controllerPrincipal = ControllerPrincipal.getInstance();

        controllerPrincipal.initAndShowSettingsView(primaryStage);

        primaryStage.setOnCloseRequest(e -> {

            if (!controllerPrincipal.isConnexionOpen()){
                controllerPrincipal.closeConnexion();
            }


            e.consume();
            Platform.exit();
        });


    }

    public static void main(String[] args) {
        launch(args);
    }
}
