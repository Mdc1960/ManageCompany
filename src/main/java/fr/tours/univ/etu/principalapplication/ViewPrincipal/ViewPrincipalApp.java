package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TitledPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewPrincipalApp implements Initializable {

    private ControllerPrincipal controllerPrincipal;

    private Stage stage;
    @FXML
    private Button checkInOut;

    @FXML
    private Button settingsButton;
    @FXML
    private Button departementButton;

    @FXML
    private Button employeButton;

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }

    @FXML
    void handleCheckInOut() {
        controllerPrincipal.takePrincipalRequest("CheckInOut");
        System.out.println("Check In Out");
    }

    @FXML
    void handleSettings() {
        controllerPrincipal.takePrincipalRequest("Settings");
        System.out.println("Settings");

    }
    @FXML
    void handleDepartement() {
        controllerPrincipal.takePrincipalRequest("Department");
        System.out.println("Departement");
    }

    @FXML
    void handleEmploye() {
        controllerPrincipal.takePrincipalRequest("Employee");
        System.out.println("Employe");

    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing ViewPrincipalApp");
    }

    public void showLogin() {
        PrincipalUtil.initConnexionPrincipalView();
    }
}
