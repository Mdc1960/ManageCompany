package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TitledPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewPrincipalApp implements Initializable {

    private Stage stage;
    @FXML
    private Button checkInOut;

    @FXML
    private Button settingsButton;
    @FXML
    private Button departementButton;

    @FXML
    private Button employeButton;

    @FXML
    void handleCheckInOut() {

        System.out.println("Check In Out");

    }

    @FXML
    void handleSettings() {
        stage  = new Stage();
        ControllerPrincipal controllerPrincipal = ControllerPrincipal.getInstance();

        controllerPrincipal.initAndShowSettingsView(stage);

        PrincipalUtil.addIcon(stage,PrincipalUtil.ICON_IMAGE_PATH);
    }
    @FXML
    void handleDepartement() {
        System.out.println("Departement");
    }

    @FXML
    void handleEmploye() {
        System.out.println("Employe");

    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing ViewPrincipalApp");
    }
}
