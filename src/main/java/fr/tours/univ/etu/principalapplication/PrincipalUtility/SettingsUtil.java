package fr.tours.univ.etu.principalapplication.PrincipalUtility;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Settings.SettingsView;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class SettingsUtil {

    public static final String CANCEL = "Cancel";
    public static final String OPEN_CONNEXION = "Open Connexion";


    private static AnchorPane anchorPane;
    private static SettingsView settingsView;

    public static void initSettingsView(ControllerPrincipal controllerPrincipal) {
        try{

            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(SettingsUtil.class.getResource("/PrincipalFxml/Settings.fxml"));

            anchorPane = fxmlLoader.load();
            settingsView = (SettingsView) fxmlLoader.getController();

            settingsView.setController(controllerPrincipal);
            controllerPrincipal.setSettingsView(settingsView);

        } catch (IOException e) {
            System.err.println("Error while loading Settings.fxml : " + e.getMessage() + " : " + e.getCause());
        }
    }

    public static void showSettingsView(Stage stage) {

        Scene scene = new Scene(anchorPane);
        stage.setScene(scene);
        stage.setTitle("Settings");
        stage.setResizable(false);
        stage.show();

    }

    public static AnchorPane getAnchorPane() {
        return anchorPane;
    }
    public static SettingsView getSettingsView() {
        return settingsView;
    }
}
