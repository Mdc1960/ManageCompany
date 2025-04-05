package fr.tours.univ.etu.principalapplication.MainPrincipalApp;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainPrincipalApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        ControllerPrincipal controllerPrincipal = ControllerPrincipal.getInstance();

        controllerPrincipal.initAndShowSettingsView();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
