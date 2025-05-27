package fr.tours.univ.etu.principalapplication.ViewPrincipal;

import fr.tours.univ.etu.principalapplication.ControllerPrincipal.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Department.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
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
    @FXML private Label numberDepartment;
    @FXML private Label numberEmployees;
    @FXML private TitledPane statistics;
    @FXML private Button totalWorkStatistic;
    @FXML private Button dueTmeStatistic;
    @FXML private Button plusTimeStatistic;

    private static int totalDepartment = 0;
    private static int totalEmployee = 0;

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

    @FXML
    void handleDueTmeStatistic() {
        controllerPrincipal.takePrincipalRequest("DueTmeStatistic");
        System.out.println("Due Time Statistic");
    }

    @FXML
    void handleTotalWorkStatistic() {
        controllerPrincipal.takePrincipalRequest("TotalWorkStatistic");
        System.out.println("Total Work Statistic");
    }

    @FXML
    void handlePlusTimeStatistic() {
        controllerPrincipal.takePrincipalRequest("PlusTimeStatistic");
        System.out.println("Plus Time Statistic");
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

        fillDepartmentsAndEmployeesTotal();

        fillDepartmentsTotalLabel();
        fillEmployeesTotalLabel();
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
        statistics.setDisable(disable);

    }

    public void fireFirstVersionCheckInOut() {
        firstVersion.fire();
    }

    public static void fillDepartmentsAndEmployeesTotal(){
        Platform.runLater(()->{
            ArrayList<Department> listDepartment = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

            ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

            if (listDepartment != null && !listDepartment.isEmpty()){
                totalDepartment = listDepartment.size();
            }

            if (listEmployee != null && !listEmployee.isEmpty()){
                totalEmployee = listEmployee.size();
            }
        });
    }

    public void fillDepartmentsTotalLabel(){
        Platform.runLater(()->{
            if (numberDepartment != null){
                numberDepartment.setText(String.valueOf(totalDepartment));
            }
        });
    }

    public void fillEmployeesTotalLabel(){
        Platform.runLater(()->{
            if (numberEmployees != null){
                numberEmployees.setText(String.valueOf(totalEmployee));
            }
        });
    }



}
