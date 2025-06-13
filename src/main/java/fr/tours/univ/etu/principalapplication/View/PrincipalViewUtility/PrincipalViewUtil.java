package fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility;

import fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController.ControllerAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.Controller.AllDeletedEmployeeController.ControllerAllDeletedEmployee;
import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager.FileManager;
import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
import fr.tours.univ.etu.principalapplication.Model.Issues.ModelIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.Model.Company.Company;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Durations.EmployeeWorkDuration;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;
import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView.ViewAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.View.AllDeletedEmployeeView.ViewAllDeletedEmployee;
import fr.tours.univ.etu.principalapplication.View.EmployeeDetailView.ViewEmployeeDetail;
import fr.tours.univ.etu.principalapplication.View.HireInfoView.ViewPaymentSlip;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalApp;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Control;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

/**
 * PrincipalUtil utility class for Principal Application.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class PrincipalViewUtil {

    /**
     * Path to find Icon for our Principal Application.
     * */
    public static final String ICON_IMAGE_PATH = "/Images/iconPolytech.jpg";

    /**
     * Path to find Icon for our Principal Application.
     * */
    public static final String ARCHIVES_ICON_IMAGE_PATH = "/Images/archive.png";

    /**
     * Path to find Icon for log out button.
     * */
    public static final String LOG_OUT_ICON_IMAGE_PATH = "/Images/logout.png";

    /**
     * Path to find Icon for payment slip button.
     * */
    public static final String PAYMENT_SLIP_ICON_IMAGE_PATH = "/Images/payment.png";

    /**
     * Path to find Icon for our <i>HireInfo</i> button.
     * */
    public static final String HIRE_ICON_IMAGE_PATH = "/Images/hire.png";

    /**
     * Path to find Icon for our Issues view.
     * */
    public static final String ICON_IMAGE_PATH_FOR_ISSUES = "/Images/issues.png";

    /**
     * Path to find Icon for our alert warning.
     * */
    public static final String ICON_IMAGE_PATH_FOR_ALERT_WARNING = "/Images/alertWarning.png";

    /**
     * Path to find Icon for our alert confirmation.
     * */
    public static final String ICON_IMAGE_PATH_FOR_ALERT_CONF = "/Images/alertConf.png";

    /**
     * Path to find Icon for our alert information.
     * */
    public static final String ICON_IMAGE_PATH_FOR_ALERT_INFO = "/Images/alertInfo.png";

    /**
     * Path to find Icon for our Principal Application.
     * */
    public static final String POLY_COMPANY_IMAGE_PATHS = "/Images/POLYCOMPANY.png";

    /**
     * Path to find Icon for our add button.
     * */
    public static final String ADD_IMAGE_PATHS = "/Images/Add.jpeg";

    /**
     * Path to find Icon for our close button.
     * */
    public static final String CLOSE_IMAGE_PATHS = "/Images/Close.jpeg";

    /**
     * Path to find Icon for our export button.
     * */
    public static final String EXPORT_IMAGE_PATHS = "/Images/export.png";

    /**
     * Path to find Icon for our import button.
     * */
    public static final String IMPORT_IMAGE_PATHS = "/Images/import.png";

    /**
     * Path to find Icon for our reset button.
     * */
    public static final String RESET_IMAGE_PATHS = "/Images/reset.png";

    /**
     * Path to find Icon for our add button.
     * */
    public static final String PLUS_IMAGE_PATHS = "/Images/plus.png";

    /**
     * Path to find Icon for our delete button.
     * */
    public static final String DELETE_IMAGE_PATHS = "/Images/delete.png";

    /**
     * Path to find Icon for our update button.
     * */
    public static final String UPDATE_IMAGE_PATHS = "/Images/update.png";


    /**
     * Path to find Icon for our show pointing button.
     * */
    public static final String SHOW_IMAGE_PATHS = "/Images/show.png";

    /**
     * Path to find Icon for our employee detail button.
     * */
    public static final String DETAIL_IMAGE_PATHS = "/Images/info.png";


    /**
     * Path to find Icon for our settle button.
     * */
    public static final String SETTLE_IMAGE_PATHS = "/Images/settle.png";

    /**
     * Path to find Icon for our next button.
     * */
    public static final String NEXT_IMAGE_PATHS = "/Images/next.png";

    /**
     * Path to find Icon for our back button.
     * */
    public static final String BACK_IMAGE_PATHS = "/Images/back.png";

    /**
     * Path to find Icon for our lock button.
     * */
    public static final String LOCK_IMAGE_PATHS = "/Images/lock.png";


    /**
     * Path to find Icon for our search button.
     * */
    public static final String SEARCH_IMAGE_PATHS = "/Images/search.png";

    /**
     * Path to find Icon for our save button.
     * */
    public static final String SAVE_IMAGE_PATHS = "/Images/save.png";

    /**
     * Pattern for export file name.
     * */
    public static final String EXPORT_FILE_NAME_STRING_PATTERN = "[a-zA-Z]+";



    /**
     * Formating the date with the pattern <code>dd-MM-yyyy</code> in <code>Locale.ENGLISH</code>.<br>
     * This format is used when we receive Employee pointing to Pointing Application.
     * */
    public static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH);

    /**
     * Formating time with the pattern <code>HH:mm</code> in <code>Locale.ENGLISH</code>.<br>
     * This format is used when we receive Employee pointing to Pointing Application.
     * */
    public static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH);

    /**
     * A static final <i>String</i> representing Settings <br>
     * request. (<code>SETTING</code>)
     * */
    public static final String SETTING = "Settings";

    /**
     * A static final <i>String</i> representing Employee <br>
     * request. (<code>EMPLOYEE</code>)
     * */
    public static final String EMPLOYEE = "Employee";

    /**
     * A static final <i>String</i> representing Department <br>
     * request. (<code>DEPARTMENT</code>)
     * */
    public static final String DEPARTMENT = "Department";

    /**
     * A static final <i>String</i> representing CheckInOut <br>
     * request. (<code>CHECK_IN_OUT</code>)
     * */
    public static final String CHECK_IN_OUT = "CheckInOut";


    /**
     * A static final <i>String</i> representing Company <br>
     * request. (<code>COMPANY</code>)
     * */
    public static final String COMPANY = "Company";

    /**
     * A static final <i>String</i> representing Issues <br>
     * request. (<code>ISSUES</code>)
     * */
    public static final String ISSUES = "Issues";

    /**
     * A static final <i>String</i> representing AddPointing <br>
     * request. (<code>MANUAL_ADD_POINTING</code>)
     * */
    public static final String MANUAL_ADD_POINTING = "AddPointing";

    /**
     * A static final <i>String</i> representing Issues CheckInOut <br>
     * request. (<code>ISSUES_CHECK_IN_OUT</code>)
     * */
    public static final String ISSUES_CHECK_IN_OUT = "IssuesCheckInOut";

    /**
     * A static final <i>String</i> representing Due Time Statistic <br>
     * request. (<code>DUE_TIME_STATISTIC</code>)
     * */
    public static final String DUE_TIME_STATISTIC = "DueTmeStatistic";

    /**
     * A static final <i>String</i> representing Plus Time Statistic <br>
     * request. (<code>PLUS_TIME_STATISTIC</code>)
     * */
    public static final String PLUS_TIME_STATISTIC = "PlusTimeStatistic";

    /**
     * A static final <i>String</i> representing Total Work Time Statistic <br>
     * request. (<code>TOTAL_WORK_TIME_STATISTIC</code>)
     * */
    public static final String TOTAL_WORK_TIME_STATISTIC = "TotalWorkStatistic";

    /**
     * A static final <i>String</i> representing all deleted department <br>
     * request. (<code>ARCHIVE_DELETED_DEPARTMENT</code>)
     * */
    public static final String ARCHIVE_DELETED_DEPARTMENT = "ArchiveDeletedDepartment";

    /**
     * A static final <i>String</i> representing all deleted employee <br>
     * request. (<code>ARCHIVE_DELETED_EMPLOYEE</code>)
     * */
    public static final String ARCHIVE_DELETED_EMPLOYEE = "ArchiveDeletedEmployees";

    /**
     * A static final <i>String</i> representing LogOut <br>
     * request. (<code>LOG_OUT</code>)
     * */
    public static final String LOG_OUT = "LogOut";

    /**
     * A static final <i>String</i> representing Export <br>
     * request. (<code>CHECK_IN_OUT_EXPORT</code>)
     * */
    public static final String CHECK_IN_OUT_EXPORT = "Export";

    /**
     * A static final <i>String</i> representing Reset <br>
     * request. (<code>CHECK_IN_OUT_RESET</code>)
     * */
    public static final String CHECK_IN_OUT_RESET = "Reset";

    /**
     * A static final <i>String</i> representing Import <br>
     * request. (<code>CHECK_IN_OUT_IMPORT</code>)
     * */
    public static final String CHECK_IN_OUT_IMPORT = "Import";

    /**
     * A static final <i>String</i> representing Filter <br>
     * request. (<code>FILTER_BUTTON</code>)
     * */
    public static final String FILTER_BUTTON = "Filter Button";

    /**
     * A static final <i>String</i> representing Day Pointing <br>
     * request. (<code>DAY_POINTING</code>)
     * */
    public static final String DAY_POINTING = "Day Pointing";

    /**
     * A static final <i>String</i> representing Settle <br>
     * request. (<code>SETTLE_ISSUE</code>)
     * */
    public static final String SETTLE_ISSUE = "Settle";

    /**
     * A static final <i>String</i> representing Reset <br>
     * request. (<code>RESET_ISSUE</code>)
     * */
    public static final String RESET_ISSUE = "Reset";

    /**
     * A static final <i>String</i> representing Delete <br>
     * request. (<code>DELETE_ISSUE</code>)
     * */
    public static final String DELETE_ISSUE = "Delete";

    /**
     * A static final <i>String</i> representing Cancel <br>
     * request. (<code>CANCEL_ISSUE</code>)
     * */
    public static final String CANCEL_ISSUE = "Cancel";

    /**
     * A static final <i>String</i> representing Add Employee Button <br>
     * request. (<code>ADD_EMPLOYEE_BUTTON</code>)
     * */
    public static final String ADD_EMPLOYEE_BUTTON = "Add Employee Button";

    /**
     * A static final <i>String</i> representing Delete Employee Button <br>
     * request. (<code>DELETE_EMPLOYEE_BUTTON</code>)
     * */
    public static final String DELETE_EMPLOYEE_BUTTON = "Delete Employee Button";

    /**
     * A static final <i>String</i> representing Update Employee Button <br>
     * request. (<code>UPDATE_EMPLOYEE_BUTTON</code>)
     * */
    public static final String UPDATE_EMPLOYEE_BUTTON = "Update Employee Button";

    /**
     * A static final <i>String</i> representing Show Pointing Button <br>
     * request. (<code>SHOW_POINTING_BUTTON</code>)
     * */
    public static final String SHOW_POINTING_BUTTON = "Show Pointing Button";

    /**
     * A static final <i>String</i> representing Employee Detail Button <br>
     * request. (<code>EMPLOYEE_DETAIL_BUTTON</code>)
     * */
    public static final String EMPLOYEE_DETAIL_BUTTON = "Employee Detail Button";

    /**
     * A static final <i>String</i> representing Hire Info <br>
     * request. (<code>HIRE_INFORMATION</code>)
     * */
    public static final String HIRE_INFORMATION = "Hire Info";

    /**
     * A static final <i>String</i> representing Save <br>
     * request. (<code>SAVE_HIRE_INFORMATION</code>)
     * */
    public static final String SAVE_HIRE_INFORMATION = "Save";

    /**
     * A static final <i>String</i> representing Close <br>
     * request. (<code>CLOSE_HIRE_INFORMATION</code>)
     * */
    public static final String CLOSE_HIRE_INFORMATION = "Close";

    /**
     * A static final <i>String</i> representing Male <br>
     * request. (<code>MALE_HIRE_INFORMATION</code>)
     * */
    public static final String MALE_HIRE_INFORMATION = "Male";

    /**
     * A static final <i>String</i> representing Female <br>
     * request. (<code>FEMALE_HIRE_INFORMATION</code>)
     * */
    public static final String FEMALE_HIRE_INFORMATION = "Female";

    /**
     * A static final <i>String</i> representing Payment Slip <br>
     * request. (<code>HIRE_INFORMATION_FOR_PAYMENT_SLIP</code>)
     * */
    public static final String HIRE_INFORMATION_FOR_PAYMENT_SLIP = "Payment Slip";

    /**
     * A static final <i>String</i> representing Close Payment Slip <br>
     * request. (<code>CLOSE_PAYMENT_SLIP</code>)
     * */
    public static final String CLOSE_PAYMENT_SLIP = "Close Payment Slip";

    /**
     * A static final <i>String</i> representing Export Payment Slip <br>
     * request. (<code>EXPORT_PAYMENT_SLIP</code>)
     * */
    public static final String EXPORT_PAYMENT_SLIP = "Export Payment Slip";

    /**
     * A static final <i>String</i> representing Save Payment Slip <br>
     * request. (<code>SAVE_PAYMENT_SLIP</code>)
     * */
    public static final String SAVE_PAYMENT_SLIP = "Save Payment Slip";

    /**
     * A static final <i>String</i> representing Delete<br>
     * request. (<code>DELETE_CHECK_IN_OUT_ISSUE</code>)
     * */
    public static final String DELETE_CHECK_IN_OUT_ISSUE = "Delete";

    /**
     * A static final <i>String</i> representing Reset<br>
     * request. (<code>RESET_CHECK_IN_OUT_ISSUE</code>)
     * */
    public static final String RESET_CHECK_IN_OUT_ISSUE = "Reset";

    /**
     * A static final <i>String</i> representing Close<br>
     * request. (<code>CLOSE_CHECK_IN_OUT_ISSUE</code>)
     * */
    public static final String CLOSE_CHECK_IN_OUT_ISSUE = "Close";

    /**
     * A static final <i>String</i> representing Delete Pointing <br>
     * request. (<code>DELETE_POINTING</code>)
     * */
    public static final String DELETE_POINTING = "Delete Pointing";

    /**
     * A static final <i>String</i> representing Save <br>
     * request. (<code>SAVE_EXPORT_DATA</code>)
     * */
    public static final String SAVE_EXPORT_DATA = "Save";

    /**
     * A static final <i>String</i> representing Cancel <br>
     * request. (<code>CANCEL_EXPORT_DATA</code>)
     * */
    public static final String CANCEL_EXPORT_DATA = "Cancel";

    /**
     * A static final <i>String</i> representing Import <br>
     * request. (<code>IMPORT_DATA</code>)
     * */
    public static final String IMPORT_DATA = "Import";

    /**
     * A static final <i>String</i> representing Cancel Import <br>
     * request. (<code>CANCEL_IMPORT_DATA</code>)
     * */
    public static final String CANCEL_IMPORT_DATA = "Cancel Import";

    /**
     * A static final <i>String</i> representing Internal Export <br>
     * request. (<code>INTERNAL_EXPORT_DATA</code>)
     * */
    public static final String INTERNAL_EXPORT_DATA = "Internal Export";

    /**
     * A static final <i>String</i> representing External Export <br>
     * request. (<code>EXTERNAL_EXPORT_DATA</code>)
     * */
    public static final String EXTERNAL_EXPORT_DATA = "External Export";

    /**
     * A static final <i>String</i> representing .ser <br>
     * request. (<code>SER_FORMAT_DATA</code>)
     * */
    public static final String SER_FORMAT_DATA = ".ser";

    /**
     * A static final <i>String</i> representing .csv <br>
     * request. (<code>CSV_FORMAT_DATA</code>)
     * */
    public static final String CSV_FORMAT_DATA = ".csv";

    /**
     * A static final <i>String</i> representing Next <br>
     * request. (<code>ITERATOR_NEXT</code>)
     * */
    public static final String ITERATOR_NEXT = "Next";

    /**
     * A static final <i>String</i> representing Back <br>
     * request. (<code>ITERATOR_BACK</code>)
     * */
    public static final String ITERATOR_BACK = "Back";

    /**
     * A static final <i>integer</i> representing zero <br>
     * digit. (<code>ZERO</code>)
     * */
    public static final int ZERO = 0;

    /**
     * A static final <i>integer</i> representing one <br>
     * digit. (<code>ONE</code>)
     * */
    public static final int ONE = 1;

    /**
     * A static final <i>integer</i> representing two <br>
     * digit. (<code>TWO</code>)
     * */
    public static final int TWO = 2;

    /**
     * A static final <i>String</i> representing DI <br>
     * department name. (<code>DI_DEPARTMENT</code>)
     * */
    public static final String DI_DEPARTMENT = "DI";

    /**
     * A static final <i>String</i> representing DMS <br>
     * department name. (<code>DMS_DEPARTMENT</code>)
     * */
    public static final String DMS_DEPARTMENT = "DMS";

    /**
     * A static final <i>String</i> representing DAE <br>
     * department name. (<code>DAE_DEPARTMENT</code>)
     * */
    public static final String DAE_DEPARTMENT = "DAE";

    /**
     * A static final <i>String</i> representing Close Button <br>
     * request. (<code>CLOSE_POINTING</code>)
     * */
    public static final String CLOSE_POINTING = "Close Button";

    /**
     * A static final <i>String</i> representing Add Button <br>
     * request. (<code>ADD_POINTING</code>)
     * */
    public static final String ADD_POINTING = "Add Button";

    /**
     * A static final <i>integer</i> representing ImageView for buttons width (<code>buttonImageWidth</code>)
     * */
    private static final int buttonImageWidth = 25;

    /**
     * A static final <i>integer</i> representing ImageView for buttons height (<code>buttonImageHeight</code>)
     * */
    private static final int buttonImageHeight = 20;

    /**
     * Stage to show employee detail.
     * */
    public static Stage detailStage;


    /**
     * Principal Application root layout.
     * */
    public static BorderPane borderPane;

    /**
     * An instance of ViewPrincipalApp.
     * */
    private static ViewPrincipalApp viewPrincipalApp;

    /**
     * AnchorPane for Principal authentication.
     * */
    private static AnchorPane anchorPane;

    /**
     * AnchorPane for employee detail.
     * */
    private static AnchorPane detailAnchorPane;

    private static BorderPane salarySlipBorderPane;

    /**
     * An instance of EmployeeDetailController.
     * */
    private static ViewEmployeeDetail employeeDetailView;

    private static ViewPaymentSlip paymentSlipView;
    public static final Stage paymentSlipStage = new Stage();


    private static AnchorPane rootDeletedEmployee ;
    private static ViewAllDeletedEmployee viewAllDeletedEmployee;
    public static final Stage stageDeletedEmployee = new Stage();

    private static AnchorPane rootDeletedDepartment;
    private static ViewAllDeletedDepartment viewAllDeletedDepartment;
    public static final Stage stageDeletedDepartment = new Stage();

    /**
     * An instance of Company.
     * */
    public static final Company company = new Company("PolyCompany");

    /**
     * Total department.
     * */
    public static int totalDepartment = 0;

    /**
     * Total employee.
     * */
    public static int totalEmployee = 0;

    /**
     * HashMap to carry barChart data.
     * */
    private static final HashMap<String,EmployeeWorkDuration> employeeWorkDurationMap = new HashMap<>();

    /**
     * Method used to initialize Principal Application view.
     * @param controllerPrincipal : ControllerPrincipal
     * */
    public static void initPrincipalView(ControllerPrincipal controllerPrincipal) {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/Principal.fxml"));
            borderPane = (BorderPane) loader.load();
            viewPrincipalApp = loader.getController();

            viewPrincipalApp.setControllerPrincipal(controllerPrincipal);

            controllerPrincipal.setViewPrincipal(viewPrincipalApp);

            viewPrincipalApp.showLogin();

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to show Principal Application.
     * @param stage : Stage
     * */
    public static void showPrincipalView(Stage stage) {

        Scene scene = new Scene(borderPane);
        stage.setScene(scene);
        stage.setTitle("Principal Application");

        stage.show();

    }

    /**
     * Method used to initialize authentication view.
     * */
    public static void initConnexionPrincipalView() {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(PrincipalViewUtil.class.getResource("/ViewPrincipalFxml/Authentication.fxml"));
            anchorPane = (AnchorPane) loader.load();


            borderPane.setCenter(anchorPane);

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to initialize EmployeeDetail view.
     * */
    public static void initEmployeeDetailView() {
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(PrincipalViewUtil.class.getResource("/ViewPrincipalFxml/EmployeeDetail.fxml"));
            detailAnchorPane = (AnchorPane) loader.load();

            employeeDetailView = loader.getController();

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to display EmployeeDetail.
     * @param stage : Stage
     * */
    public static void showEmployeeDetailView(Stage stage){
        detailStage = stage;
        Scene scene = new Scene(detailAnchorPane);
        detailStage.setScene(scene);
        detailStage.setTitle("Employee Detail");
        detailStage.initStyle(StageStyle.UNDECORATED);
        detailStage.show();
    }

    /**
     * Method used to initialize employee PaymentSlip view.
     * */
    public static void initSalarySlipView(){
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(PrincipalViewUtil.class.getResource("/ViewPrincipalFxml/PaymentSlip.fxml"));
            salarySlipBorderPane = (BorderPane) loader.load();

            paymentSlipView = loader.getController();

            ControllerHireInfo controllerHireInfo = ControllerHireInfo.getInstance();
            controllerHireInfo.setViewPaymentSlip(paymentSlipView);
            paymentSlipView.setControllerHireInfo(controllerHireInfo);

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to display employee PaymentSlip.
     * */
    public static void showSalarySlipView(){
        paymentSlipStage.close();
        Scene scene = new Scene(salarySlipBorderPane);
        paymentSlipStage.setScene(scene);
        paymentSlipStage.setTitle("Employee Payment Slip");
        PrincipalViewUtil.addIcon(paymentSlipStage, PrincipalViewUtil.ICON_IMAGE_PATH);
        paymentSlipStage.show();

    }

    /**
     * Method used to fill EmployeeDetail with a specific employee information.
     * @param employee : Employee
     * */
    public static void fillTextsField(Employee employee) {

        employeeDetailView.fillTextsFieldAndLabels(employee);

        LocalDate startDate;
        LocalDate endDate;

        ArrayList<CheckInOutModel> listAllPointing = new ArrayList<>();

        EmployeeWorkDuration employeeWorkDuration = new EmployeeWorkDuration(employee);

        ArrayList<CheckInOutModel> listCheckInOut = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (listCheckInOut != null && !listCheckInOut.isEmpty()) {
            for (CheckInOutModel checkInOutFirstModel : listCheckInOut) {
                if (employee.getID().equals(checkInOutFirstModel.getEmployeeId())){
                    listAllPointing.add(checkInOutFirstModel);
                }
            }
        }

        if (!listAllPointing.isEmpty()) {
            startDate = LocalDate.parse(listAllPointing.getFirst().getDayPointing(),dateFormatter);
            endDate = LocalDate.parse(listAllPointing.getLast().getDayPointing(),dateFormatter);

            employeeWorkDuration.setStartDate(startDate);
            employeeWorkDuration.setEndDate(endDate);

            employeeWorkDuration.determineTotalDays();
            employeeWorkDuration.determineExpectedWorkDuration();

            employeeWorkDuration.setActualWorkDuration(getPointingTime(listAllPointing));

            employeeDetailView.fillTimeBalance(employeeWorkDuration);

        }

    }



    /**
     * Determine data in order to show barChart graph.
     * */
    private static void barChartData(){

        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        ArrayList<CheckInOutModel> listPointing = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (listEmployee != null && !listEmployee.isEmpty()) {
            if (listPointing != null && !listPointing.isEmpty()) {
                for (Employee employee : listEmployee) {
                    EmployeeWorkDuration employeeWorkDuration = new EmployeeWorkDuration(employee);
                    ArrayList<CheckInOutModel> listAllPointingByEmployee = new ArrayList<>();
                    for (CheckInOutModel checkInOutFirstModel : listPointing) {
                        if (employee.getID().equals(checkInOutFirstModel.getEmployeeId())){
                            listAllPointingByEmployee.add(checkInOutFirstModel);
                        }
                    }

                    if (!listAllPointingByEmployee.isEmpty()) {
                        LocalDate startDate = LocalDate.parse(listAllPointingByEmployee.getFirst().getDayPointing(),dateFormatter);
                        LocalDate endDate = LocalDate.parse(listAllPointingByEmployee.getLast().getDayPointing(),dateFormatter);

                        employeeWorkDuration.setStartDate(startDate);
                        employeeWorkDuration.setEndDate(endDate);

                        employeeWorkDuration.determineTotalDays();
                        employeeWorkDuration.determineExpectedWorkDuration();

                        employeeWorkDuration.setActualWorkDuration(getPointingTime(listAllPointingByEmployee));

                        String employeeUUIDName = employee.getID() + "\n\t\t\t\t" + employee.getName() + " " + employee.getSurname();

                        employeeWorkDurationMap.put(employeeUUIDName, employeeWorkDuration);
                    }
                }
            }
        }

    }

    /**
     * Determine employees total work time.
     * @return {@code modelStatistics} : ModelStatistic
     * */
    public static ModelStatistic getTotalWorkForBarChart(){

        ModelStatistic modelStatistics = new ModelStatistic();

        barChartData();

        employeeWorkDurationMap.forEach((name,duration)->{
            modelStatistics.add(name,duration.getActualWorkDuration()/60);
        });

        return modelStatistics;
    }

    /**
     * Determine employees due and plus work time.
     * @return {@code modelStatistics} : ArrayList
     * */
    public static ArrayList<ModelStatistic> getDueAndPlusTimeForBarChart(){

        ModelStatistic dueTimeStatistics = new ModelStatistic();
        ModelStatistic plusTimeStatistics = new ModelStatistic();

        barChartData();

        employeeWorkDurationMap.forEach((name,duration)->{
            if (duration.getExpectedWorkDuration() > duration.getActualWorkDuration()){
                long min = duration.getActualWorkDuration() - duration.getExpectedWorkDuration();
                dueTimeStatistics.add(name,min/60);
                plusTimeStatistics.add(name, PrincipalViewUtil.ZERO);
            }else{
                long max = duration.getActualWorkDuration() - duration.getExpectedWorkDuration();
                plusTimeStatistics.add(name,max/60);
                dueTimeStatistics.add(name, PrincipalViewUtil.ZERO);
            }

        });

        ArrayList<ModelStatistic> modelStatistics = new ArrayList<>();

        modelStatistics.add(dueTimeStatistics);
        modelStatistics.add(plusTimeStatistics);

        return modelStatistics;
    }

    /**
     * Method used to calculate employee work duration using its check in/out data.
     * @param listCheckInOut : ArrayList
     * */
    private static long getPointingTime(ArrayList<CheckInOutModel> listCheckInOut) {

        long sum = ZERO;
        if (listCheckInOut.size() >= TWO){
            int index;
            for (index = ZERO; index < listCheckInOut.size(); index += TWO){

                if (index + ONE < listCheckInOut.size()){

                    if (!listCheckInOut.get(index).getCheckIn().contains("-") &&
                            !listCheckInOut.get(index+ONE).getCheckOut().contains("-")){
                        LocalTime inTime = LocalTime.parse(listCheckInOut.get(index).getCheckIn().replace(" ",""), timeFormatter);
                        LocalTime outTime = LocalTime.parse(listCheckInOut.get(index+ONE).getCheckOut().replace(" ",""), timeFormatter);

                        sum += (Duration.between(outTime,inTime).toMinutes() > ZERO) ?
                                Duration.between(outTime,inTime).toMinutes() : Duration.between(inTime,outTime).toMinutes();

                    }

                }
            }

        }
        return sum;
    }

    /**
     * Method used to close EmployeeDetail view.
     * */
    public static void closeDetail() {
        detailStage.close();
    }

    /**
     * Set a BorderPane in Principal Application borderPane center.
     * @param centerBorderPane : BorderPane
     * */
    public static void setCenterBorderPane(BorderPane centerBorderPane){
        borderPane.setCenter(centerBorderPane);
    }

    /**
     * Set a HBox in Principal Application borderPane center.
     * @param hBox : HBox
     * */
    public static void setCenterHBox(HBox hBox){
        borderPane.setCenter(hBox);
    }

    /**
     * Set a VBox in Principal Application borderPane center.
     * @param vbox : VBox
     * */
    public static void setCenterVBox(VBox vbox) {
        borderPane.setCenter(vbox);
    }

    /**
     * Method used to wrap tableColumn text.
     * @param tableColumn : TableColumn
     * */
    public static void wrappingTableViewColumn(TableColumn<ModelIssue,String> tableColumn){
        tableColumn.setCellFactory(new Callback<TableColumn<ModelIssue, String>, TableCell<ModelIssue, String>>() {
            @Override
            public TableCell<ModelIssue, String> call(TableColumn<ModelIssue, String> param) {

                return new TableCell<ModelIssue, String>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        Text text = new Text();

                        text.wrappingWidthProperty().bind(param.widthProperty().subtract(5));
                        text.setText(item);
                        setVisible(true);
                        setGraphic(text);
                        setPrefHeight(Control.USE_COMPUTED_SIZE);

                    }
                };

            };
        });
    }

    /**
     * Method used to wrap tableColumn text.
     * @param tableColumn : TableColumn
     * */
    public static void wrappingCheckInOutTableViewColumn(TableColumn<CheckInOutIssue,String> tableColumn){
        tableColumn.setCellFactory(new Callback<TableColumn<CheckInOutIssue, String>, TableCell<CheckInOutIssue, String>>() {
            @Override
            public TableCell<CheckInOutIssue, String> call(TableColumn<CheckInOutIssue, String> param) {

                return new TableCell<CheckInOutIssue, String>() {
                    @Override
                    protected void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        Text text = new Text();

                        text.wrappingWidthProperty().bind(param.widthProperty().subtract(5));
                        text.setText(item);
                        setVisible(true);
                        setGraphic(text);
                        setPrefHeight(Control.USE_COMPUTED_SIZE);


                    }
                };

            };
        });
    }

    /**
     * Method used to determine the total number of departments and employee in our company.
     * */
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


    /**
     * Change integers to time.
     * @param hour : int
     * @param minute : int
     * @return {@code hour:minute} : String
     * */
    public static String changeIntegersToHourMinute(int hour, int minute){
        return String.format("%02d",hour)  + ":" + String.format("%02d",minute);
    }

    /**
     * Method used to get an imageView.
     * @param path : String
     * */
    public static ImageView getImageView(String path){
        ImageView imageView = null;
        try{
            imageView = new ImageView(new Image(Objects.requireNonNull(PrincipalViewUtil.class.getResourceAsStream(path))));
            imageView.setFitHeight(buttonImageHeight);
            imageView.setFitWidth(buttonImageWidth);

        }catch (NullPointerException e){
            System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
        }
        return imageView;
    }


    /**
     * Method used to check if working times are correct.
     * @param inHour : int
     * @param outHour : int
     * @return true if working times are correct; false otherwise.
     * */
    public static boolean isWorkingTimeValid(int inHour, int outHour) {

        if (inHour > 15 && outHour <= 7) return false;
        if (inHour > 16 && outHour >= 20) return true;

        if (inHour <= 15) return inHour < outHour;
        else return false;

    }

    /**
     * Delete item in center boarderPane.
     * */
    public static void clearCenterItem(){
        borderPane.setCenter(null);

    }


    /**
     * Add an icon on a stage.
     * @param stage Stage in which the icon will be displayed : Stage.
     * @param path Path to the icon image : String.
     * */
    public static void addIcon(Stage stage, String path){
        Platform.runLater(()->{
            try {
                stage.getIcons().add(new Image(Objects.requireNonNull(PrincipalViewUtil.class.getResourceAsStream(path))));
            }catch (NullPointerException e){
                System.err.println("Error while loading icon : " + e.getMessage() + " : " + e.getCause());
            }
        });
    }


    /**
     * Method used to create default data for our company.
     * */
    public static void virtualCompany(){
        Department di = new Department("DI",1,"Mark Kore");
        Department dms = new Department("DMS",2,"Albert Jen");
        Department dae = new Department("DAE",3,"John Doe");

        Employee mark = new Employee("DI","Mark","Kore", Status.DG,"08:15","15:30");
        Employee albert = new Employee("DMS","Albert","Jen", Status.DRH,"08:15","17:30");
        Employee john = new Employee("DAE","John","Doe", Status.DRH,"08:15","17:30");
        Employee alberto = new Employee("DI","Alberto","Bastialla", Status.SimpleEMP,"08:15","18:15");

        di.addEmp(mark);
        di.addEmp(alberto);
        dms.addEmp(albert);
        dae.addEmp(john);

        try{
            company.addDept(di);
            company.addDept(dms);
            company.addDept(dae);

            totalDepartment = company.getListDept().size();
            totalEmployee = company.getAllEmployee().size();

        }catch (PrincipalException e){
            System.err.println("Error : " + e.getMessage() + " : " + e.getCause());
        }

    }

    /**
     * Method used to serialize all company data when we close <i>Principal Application</i>.
     * */
    public static void saveAllCompanyData(){
        ArrayList<Department> listDepartment = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        for (Department department : listDepartment) {
            if (!company.isDepartmentExist(department.getName())){
                company.addDept(department);
            }
            for (Employee employee : listEmployee) {
                if (department.getName().equals(employee.getDept())){
                    try{
                        company.addEmployeeInDepartment(employee);
                    }catch (PrincipalException e){
                        System.err.println("Error : " + e.getMessage() + " : " + e.getCause());
                    }
                }
            }
        }



        FileManager.clearFile(DataUtil.ALL_COMPANY_DEPARTMENT);
        FileManager.clearFile(DataUtil.ALL_COMPANY_EMPLOYEE);
        FileManager.clearFile(DataUtil.ALL_COMPANY_DATA);

        ArrayList<Company> companyList = new ArrayList<>();
        companyList.add(company);

        DataUtil.serialize(company.getListDept(),DataUtil.ALL_COMPANY_DEPARTMENT);
        DataUtil.serialize(company.getAllEmployee(),DataUtil.ALL_COMPANY_EMPLOYEE);
        DataUtil.serialize(companyList,DataUtil.ALL_COMPANY_DATA);

    }

    /**
     * Method used to initialize AllDeletedEmployeeView.
     * */
    public static void initializeAllDeletedEmployeeView(){
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/AllDeletedEmployee.fxml"));
            rootDeletedEmployee = (AnchorPane) loader.load();
            viewAllDeletedEmployee = loader.getController();
            ControllerAllDeletedEmployee controller = ControllerAllDeletedEmployee.getInstance();
            controller.setViewAllDeletedEmployee(viewAllDeletedEmployee);
            viewAllDeletedEmployee.setControllerAllDeletedEmployee(controller);


        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to display AllDeletedEmployeeView interface.
     * */
    public static void showAllDeletedEmployee(){
        stageDeletedEmployee.close();
        Scene scene = new Scene(rootDeletedEmployee);
        stageDeletedEmployee.setScene(scene);
        stageDeletedEmployee.setTitle("All Deleted Employee");
        addIcon(stageDeletedEmployee, PrincipalViewUtil.ICON_IMAGE_PATH);
        stageDeletedEmployee.show();
    }

    /**
     * Method used to initialize AllDeletedDepartmentView.
     * */
    public static void initializeAllDeletedDepartmentView(){
        try{
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(ViewPrincipalApp.class.getResource("/ViewPrincipalFxml/AllDeletedDepartment.fxml"));
            rootDeletedDepartment = (AnchorPane) loader.load();
            viewAllDeletedDepartment = loader.getController();
            ControllerAllDeletedDepartment controller = ControllerAllDeletedDepartment.getInstance();
            controller.setViewAllDeletedDepartment(viewAllDeletedDepartment);
            viewAllDeletedDepartment.setControllerAllDeletedDepartment(controller);


        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Method used to display AllDeletedDepartmentView interface.
     * */
    public static void showAllDeletedDepartment(){
        stageDeletedDepartment.close();
        Scene scene = new Scene(rootDeletedDepartment);
        stageDeletedDepartment.setScene(scene);
        stageDeletedDepartment.setTitle("All Deleted Department");
        addIcon(stageDeletedDepartment, PrincipalViewUtil.ICON_IMAGE_PATH);
        stageDeletedDepartment.show();
    }

    /**
     * Method used to fill employee hire information in <code>employeeDetailView</code>.
     * @param hireInfoModel : HireInfoModel
     * */
    public static void fillHireTextsField(HireInfoModel hireInfoModel) {
        employeeDetailView.fillHireTextsFields(hireInfoModel);
    }
}
