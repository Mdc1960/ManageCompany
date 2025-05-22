package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class ViewPrincipalApp implements Initializable {

    private ControllerPrincipal controllerPrincipal;
    private Stage stage;

    @FXML private MenuButton versionCheckInOut;
    @FXML private MenuItem firstVersion;
    @FXML private MenuItem secondVersion;
    @FXML private Button settingsButton;
    @FXML private Button departmentButton;
    @FXML private Button employeeButton;
    @FXML private Button company;
    @FXML private Button issues;
    @FXML private Button issuesCheckInOut;
    @FXML private Button addPointingButton;
    @FXML private Label timeLabel;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }


    @FXML
    void handleFirstVersion() {
        controllerPrincipal.takePrincipalRequest("CheckInOut First Version");
    }

    @FXML
    void handleSecondVersion() {
        controllerPrincipal.takePrincipalRequest("CheckInOut Second Version");
    }


    @FXML
    void handleSettings() {
        controllerPrincipal.takePrincipalRequest("Settings");
        System.out.println("Settings");
    }

    @FXML
    void handleDepartment() {
        controllerPrincipal.takePrincipalRequest("Department");
        System.out.println("Department");
    }

    @FXML
    void handleEmployee() {
        controllerPrincipal.takePrincipalRequest("Employee");
        System.out.println("Employee");
    }

    @FXML
    void handleCompany() {
        controllerPrincipal.takePrincipalRequest("Company");
        System.out.println("Company");
    }

    @FXML
    void handleIssues() {
        controllerPrincipal.takePrincipalRequest("Issues");
        System.out.println("Issues");
    }

    @FXML
    void handleAddPointingButton() {
        controllerPrincipal.takePrincipalRequest("AddPointing");
        System.out.println("Add New Pointing");
    }

    @FXML
    void handleIssuesCheckInOut() {
        controllerPrincipal.takePrincipalRequest("IssuesCheckInOut");
        System.out.println("Issues Check In Out");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initializing ViewPrincipalApp");

        /* Initialization of the time  */
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                timeLabel.setText(LocalDateTime.now().format(formatter));
            }
        };
        timer.start();
        disableALLButtons(true);
    }

    public void showLogin() {
        PrincipalUtil.initConnexionPrincipalView();
    }

    public void disableALLButtons(boolean disable){
        versionCheckInOut.setDisable(disable);
        firstVersion.setDisable(disable);
        secondVersion.setDisable(disable);
        settingsButton.setDisable(disable);
        departmentButton.setDisable(disable);
        employeeButton.setDisable(disable);
        company.setDisable(disable);
        issues.setDisable(disable);
        addPointingButton.setDisable(disable);
        issuesCheckInOut.setDisable(disable);

    }

    public void fireFirstVersionCheckInOut() {
        firstVersion.fire();
    }

}
