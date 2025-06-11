package fr.tours.univ.etu.principalapplication.View;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.ResourceBundle;

/**
 * ViewPrincipalApp class representing the root view of out <i>Principal Application</i><br>
 * Inside this view, you will find all thing you need to display others views related to the company.
 *
 * @author SUPER CODEUR
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ViewPrincipalApp implements Initializable {

    /**
     * An instance of ControllerPrincipal.<br>
     * */
    private ControllerPrincipal controllerPrincipal;
    private Stage stage;

    /**
     * All buttons and others components related to our <i>ViewPrincipal</i>.
     * */
    @FXML private MenuButton versionCheckInOut;
    @FXML private MenuItem checkInOut;
    @FXML private Button settingsButton;
    @FXML private Button departmentButton;
    @FXML private Button employeeButton;
    @FXML private Button company;
    @FXML private Button issues;
    @FXML private Button issuesCheckInOut;
    @FXML private Button addPointingButton;
    @FXML private Label timeLabel;
    @FXML private Label numberDepartment;
    @FXML private Label numberEmployees;
    @FXML private TitledPane statistics;
    @FXML private Button totalWorkStatistic;
    @FXML private Button dueTmeStatistic;
    @FXML private Button plusTimeStatistic;
    @FXML private MenuItem archiveDeletedDepartment;
    @FXML private MenuItem archiveDeletedEmployees;
    @FXML private MenuButton archives;
    @FXML private Button logOut;

    /**
     * Attribute for formating <code>time</code>.
     * */
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public void setControllerPrincipal(ControllerPrincipal controllerPrincipal) {
        this.controllerPrincipal = controllerPrincipal;
    }


    /**
     * Method called when user click on <i>checkInOut</i> button to<br>
     * display all employee pointing.
     * */
    @FXML
    void handleCheckInOut() {
        controllerPrincipal.takePrincipalRequest("CheckInOut");
    }


    /**
     * Method called when user click on <i>settingsButton</i> to configure settings information<br>
     * and establish connexion with <i>Pointing Application</i>.
     * */
    @FXML
    void handleSettings() {
        controllerPrincipal.takePrincipalRequest("Settings");
        System.out.println("Settings");
    }

    /**
     * Method called when user click on <i>departmentButton</i> to display department view<br>
     * and show all existed departments.
     * */
    @FXML
    void handleDepartment() {
        controllerPrincipal.takePrincipalRequest("Department");
        System.out.println("Department");
    }

    /**
     * Method called when user click on <i>employeeButton</i> to display employee view<br>
     * and show all existed employees.
     * */
    @FXML
    void handleEmployee() {
        controllerPrincipal.takePrincipalRequest("Employee");
        System.out.println("Employee");
    }

    /**
     * Method called user click on <i>company</i> button to create some initial data for our company.
     * */
    @FXML
    void handleCompany() {
        controllerPrincipal.takePrincipalRequest("Company");
        System.out.println("Company");
    }

    /**
     * Method used when used click on <i>issues</i> button to display all issues related to departments<br>
     * or employee information.
     * */
    @FXML
    void handleIssues() {
        controllerPrincipal.takePrincipalRequest("Issues");
        System.out.println("Issues");
    }

    /**
     * This action is performed when user click on <i>addPointingButton</i> to add a pointing manually.<br>
     * This allows to add some pointing related to employee who forgot to check in or out<br>
     * in previous days.
     * */
    @FXML
    void handleAddPointingButton() {
        controllerPrincipal.takePrincipalRequest("AddPointing");
        System.out.println("Add New Pointing");
    }

    /**
     * Method used when used click on <i>issuesCheckInOut</i> button to display all issues related to <br>
     * employees pointing information.
     * */
    @FXML
    void handleIssuesCheckInOut() {
        controllerPrincipal.takePrincipalRequest("IssuesCheckInOut");
        System.out.println("Issues Check In Out");
    }

    /**
     * Method called when user click on <i>dueTmeStatistic</i> to display a <code>BarChart</code> about<br>
     * employees due work time after their pointing.
     * */
    @FXML
    void handleDueTmeStatistic() {
        controllerPrincipal.takePrincipalRequest("DueTmeStatistic");
        System.out.println("Due Time Statistic");
    }

    /**
     * Method called when user click on <i>totalWorkStatistic</i> to display a <code>BarChart</code> about<br>
     * employees total work time after their pointing.
     * */
    @FXML
    void handleTotalWorkStatistic() {
        controllerPrincipal.takePrincipalRequest("TotalWorkStatistic");
        System.out.println("Total Work Statistic");
    }

    /**
     * Method called when user click on <i>plusTimeStatistic</i> to display a <code>BarChart</code> about<br>
     * employees plus work time after their pointing.
     * */
    @FXML
    void handlePlusTimeStatistic() {
        controllerPrincipal.takePrincipalRequest("PlusTimeStatistic");
        System.out.println("Plus Time Statistic");
    }

    @FXML
    void handleArchiveDeletedDepartment() {
        controllerPrincipal.takePrincipalRequest("ArchiveDeletedDepartment");
        System.out.println("Archive Deleted Department");
    }

    @FXML
    void handleArchiveDeletedEEmployees() {
        controllerPrincipal.takePrincipalRequest("ArchiveDeletedEmployees");
        System.out.println("Archive Deleted Employees");
    }

    @FXML
    void handleLogOut() {
        controllerPrincipal.takePrincipalRequest("LogOut");
        System.out.println("LogOut");
    }


    /**
     * Method used to initialize all content of our <i>ViewPrincipal</i> interface.
     * @param url : URL to find ViewPrincipal fxml file
     * @param resourceBundle : ResourceBundle
     * */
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

        fillDepartmentsAndEmployeesTotal();

        fillDepartmentsTotalLabel();
        fillEmployeesTotalLabel();
    }

    /**
     * Display authentication interface in order to identify the user of<br>
     * our <i>Principal Application</i>.
     * */
    public void showLogin() {
        PrincipalViewUtil.initConnexionPrincipalView();
    }

    /**
     * Disable all buttons when <i>Principal Application</i> is running and<br>
     * user doesn't authenticate yet. When authentication pass all buttons will be able to use.
     * @param disable : boolean
     * */
    public void disableALLButtons(boolean disable){
        versionCheckInOut.setDisable(disable);
        checkInOut.setDisable(disable);
        settingsButton.setDisable(disable);
        departmentButton.setDisable(disable);
        employeeButton.setDisable(disable);
        company.setDisable(disable);
        issues.setDisable(disable);
        addPointingButton.setDisable(disable);
        issuesCheckInOut.setDisable(disable);
        statistics.setDisable(disable);
        archives.setDisable(disable);
        logOut.setDisable(disable);

    }

    /**
     * Simulate the click of <i>checkInOut</i> button.
     * */
    public void fireFirstVersionCheckInOut() {
        checkInOut.fire();
    }

    /**
     * Method used to determine all departments and employees number in a company.
     * */
    public static void fillDepartmentsAndEmployeesTotal(){
        PrincipalViewUtil.fillDepartmentsAndEmployeesTotal();
    }

    /**
     * Show all departments number in department label.
     * */
    public void fillDepartmentsTotalLabel(){
        Platform.runLater(()->{
            if (numberDepartment != null){
                numberDepartment.setText(String.valueOf(PrincipalViewUtil.totalDepartment));
            }
        });
    }

    /**
     * Show all employee number in employee label.
     * */
    public void fillEmployeesTotalLabel(){
        Platform.runLater(()->{
            if (numberEmployees != null){
                numberEmployees.setText(String.valueOf(PrincipalViewUtil.totalEmployee));
            }
        });
    }



}
