package fr.tours.univ.etu.principalapplication.Controller;

import fr.tours.univ.etu.principalapplication.Controller.CheckInOutIssuesController.ControllerCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue.PointingIncident;
import fr.tours.univ.etu.principalapplication.View.CheckInOutIssuesView.ViewCheckInOutIssue;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.FileManager.FileManager;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Controller.ExportController.ExportController;
import fr.tours.univ.etu.principalapplication.View.ViewAddPointing;
import fr.tours.univ.etu.principalapplication.View.ExportView.ViewExport;
import fr.tours.univ.etu.principalapplication.Model.Issues.ModelIssue;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.View.ViewIssue;
import fr.tours.univ.etu.principalapplication.Model.AddPointing.AddNewPointing;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.SettingsViewUtil;
import fr.tours.univ.etu.principalapplication.Controller.Server.Server;
import fr.tours.univ.etu.principalapplication.Model.Settings.ModelSettings;
import fr.tours.univ.etu.principalapplication.View.ViewSettings;
import fr.tours.univ.etu.principalapplication.Controller.StatisticController.ControllerStatistic;
import fr.tours.univ.etu.principalapplication.Model.Statistics.ModelStatistic;
import fr.tours.univ.etu.principalapplication.View.ViewStatistic;
import fr.tours.univ.etu.principalapplication.View.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * ControllerPrincipal class representing a <i>Controller</i> between <i>View</i><br>
 * and <i>Model</i> in order to manage <i>Principal Application</i> actions.<br>
 * This is a <i>Singleton</i> class.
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
public class ControllerPrincipal {

    /**
     * An attribute representing ViewPrincipalApp.
     * */
    private ViewPrincipalApp viewPrincipalApp;

    /**
     * String representing a request in order to perform a related action<br>
     * when user click on a button i.e : settings button ....
     * */
    private String principalRequest;

    /**
     * An instance of ControllerPrincipal.
     * */
    private static ControllerPrincipal instance;

    /**
     * Counter for current day pointing button click.
     * */
    AtomicInteger counterForDayPointing = new AtomicInteger(PrincipalViewUtil.ZERO);

    /**
     * Default constructor.
     * */
    private ControllerPrincipal() {

    }

    /**
     * Get the unique instance of the ControllerPrincipal class.
     * @return instance : ControllerPrincipal
     * */
    public static ControllerPrincipal getInstance() {
        if (instance == null) {
            instance = new ControllerPrincipal();
        }
        return instance;
    }

    /**
     * Setter for principalRequest (String).
     * @param principalRequest : String
     * */
    private void setPrincipalRequest(String principalRequest) {
        this.principalRequest = principalRequest;
    }

    /**
     * Method used to take the request corresponding to user interaction.<br>
     * in Principal Application.
     *
     * @param request : String
     * */
    public void takePrincipalRequest(String request) {
        setPrincipalRequest(request);
        managePrincipalRequest();
    }

    /**
     * Method used to perform the request action according to principalRequest value.
     * */
    private void managePrincipalRequest(){
        switch(principalRequest){
            case PrincipalViewUtil.SETTING :
                answerSettingsRequest();
                System.out.println("Principal Settings");
                break;
            case PrincipalViewUtil.CHECK_IN_OUT:
                answerCheckInOut();
                System.out.println("Principal CheckInOut");
                break;
            case PrincipalViewUtil.DEPARTMENT:
                answerDepartmentRequest();
                System.out.println("Principal Department");
                break;
            case PrincipalViewUtil.EMPLOYEE:
                answerEmployeeRequest();
                System.out.println("Principal Employee");
                break;
            case PrincipalViewUtil.COMPANY:
                answerCompany();
                System.out.println("Principal Company");
                break;
            case PrincipalViewUtil.ISSUES:
                answerIssues();
                System.out.println("Principal Issues");
                break;
            case PrincipalViewUtil.MANUAL_ADD_POINTING:
                answerManualAddPointing();
                System.out.println("Principal Add Manual Pointing");
                break;
            case PrincipalViewUtil.ISSUES_CHECK_IN_OUT:
                answerIssuesCheckInOut();
                System.out.println("Principal Issues CheckInOut");
                break;
            case PrincipalViewUtil.DUE_TIME_STATISTIC:
                answerDueTimeStatistic();
                System.out.println("Principal DueTmeStatistic");
                break;
            case PrincipalViewUtil.TOTAL_WORK_TIME_STATISTIC:
                answerTotalWorkStatistic();
                System.out.println("Principal TotalWorkStatistic");
                break;
            case PrincipalViewUtil.PLUS_TIME_STATISTIC:
                answerPlusTimeStatistic();
                System.out.println("Principal PlusTimeStatistic");
                break;
            case PrincipalViewUtil.ARCHIVE_DELETED_DEPARTMENT:
                answerArchiveDeleteDepartment();
                System.out.println("Principal Archive Department Deleted.");
                break;
            case PrincipalViewUtil.ARCHIVE_DELETED_EMPLOYEE:
                answerArchiveDeletedEmployee();
                System.out.println("Principal Archive Employee Deleted.");
                break;
            case PrincipalViewUtil.LOG_OUT:
                answerLogOut();
                System.out.println("Principal LogOut");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to manage logout request. This method will close the entire Principal Application.
     * */
    private void answerLogOut() {
        AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Log Out",null,"Are you sure you want to exit ?");

        if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK) {

            if (!ControllerPrincipal.getInstance().isConnexionOpen()){
                ControllerPrincipal.getInstance().closeConnexion();

            }

            DataUtil.closeInputStream();
            DataUtil.closeOutputStream();

            PrincipalViewUtil.saveAllCompanyData();

            Platform.exit();
        }

    }

    /**
     * Method used to show all deleted employees from the company.
     * */
    private void answerArchiveDeletedEmployee() {
        PrincipalViewUtil.initializeAllDeletedEmployeeView();
        PrincipalViewUtil.showAllDeletedEmployee();
    }

    /**
     * Method used to show all deleted department from the company.
     * */
    private void answerArchiveDeleteDepartment() {
        PrincipalViewUtil.initializeAllDeletedDepartmentView();
        PrincipalViewUtil.showAllDeletedDepartment();
    }

    /**
     * Method used to show barChart for employees plus work time.
     * */
    private void answerPlusTimeStatistic() {
        plusTimeStatisticView = new ViewStatistic();
        String title = "Employee Daily Statistic ( Plus Time )";
        answerStatisticView(plusTimeStatisticView, PrincipalViewUtil.getDueAndPlusTimeForBarChart().getLast(), PrincipalViewUtil.ONE,title);
    }

    /**
     * Method used to show barChart for employees total work time.
     * */
    private void answerTotalWorkStatistic() {
        totalWorkStatisticView = new ViewStatistic();
        String title = "Employee Daily Statistic ( Total Work Time )";
        answerStatisticView(totalWorkStatisticView, PrincipalViewUtil.getTotalWorkForBarChart(), PrincipalViewUtil.ZERO,title);

    }

    /**
     * Method used to show barChart for employees due work time.
     * */
    private void answerDueTimeStatistic() {
        dueTimeStatisticView = new ViewStatistic();
        String title = "Employee Daily Statistic ( Due Time )";
        answerStatisticView(dueTimeStatisticView, PrincipalViewUtil.getDueAndPlusTimeForBarChart().getFirst(), PrincipalViewUtil.TWO,title);
    }

    /**
     * Method used to initialize ViewStatistic.
     * @param viewStatistic : ViewStatistic
     * @param modelStatistic : ModelStatistic
     * @param color : int
     * @param title : String
     * */
    private void answerStatisticView(ViewStatistic viewStatistic, ModelStatistic modelStatistic,int color,String title) {

        viewStatistic.setControllerPrincipal(this);

        ControllerStatistic controllerStatistic = ControllerStatistic.getInstance();
        controllerStatistic.setViewStatistic(viewStatistic);
        viewStatistic.setControllerStatistic(controllerStatistic);

        controllerStatistic.initAndFillCollection(modelStatistic,color);

        viewStatistic.initialize();
        viewStatistic.setLabelTitleText(title);
        viewStatistic.showStatistics();
    }

    /**
     * Method called when user click on <i>Issues Check in/out</i> button<br>
     * in order to answer a related action.
     * */
    private void answerIssuesCheckInOut(){
        viewCheckInOutIssue = new ViewCheckInOutIssue();
        ControllerCheckInOutIssue controllerCheckInOutIssue = ControllerCheckInOutIssue.getInstance();
        controllerCheckInOutIssue.setViewIssue(viewCheckInOutIssue);
        viewCheckInOutIssue.setControllerCheckInOutIssue(controllerCheckInOutIssue);


        viewCheckInOutIssue.initialize();
        viewCheckInOutIssue.showViewCheckInOutIssue();
    }

    /*-----------------------CHECK IN OUT ISSUES-----------------------------------*/
    ViewCheckInOutIssue viewCheckInOutIssue;
    /*-----------------------CHECK IN OUT ISSUES-----------------------------------*/

    /**
     * Method called when user click on <i>Check in/out</i> button<br>
     * and the <i>First Version</i> menu item in order to answer a related action.
     * */
    private void answerCheckInOut(){
        viewCheckInOut = new ViewCheckInOut();
        viewCheckInOut.setControllerPrincipal(this);
        viewCheckInOut.initialize();
        viewCheckInOut.showCheckInOut();
    }

    /**
     * Method called when user click on <i>Add Pointing</i> button<br>
     * in order to answer a related action.
     * */
    private void answerManualAddPointing(){
        viewAddPointing = new ViewAddPointing();
        viewAddPointing.setControllerPrincipal(this);
        viewAddPointing.initAddPointing();
        viewAddPointing.showAddPointing();
        fillObservableListForAddPointingFilter();
    }

    /**
     * Method called when user click on <i>Company</i> button<br>
     * in order to answer a related action such as creating a fictive<br>
     * company with some employee.
     * */
    private void answerCompany(){
        AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Create New Company",null,"Are you sure you want to create a new Company ?\n" +
                "All data will be deleted.");

        if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK) {
            PrincipalViewUtil.virtualCompany();

            System.err.println("Company D : " + PrincipalViewUtil.company.getListDept());
            System.err.println("Company E : " + PrincipalViewUtil.company.getAllEmployee());

            FileManager.clearFile(DataUtil.INITIAL_COMPANY_DEPARTMENT);
            FileManager.clearFile(DataUtil.INITIAL_COMPANY_EMPLOYEE);

            DataUtil.serialize(PrincipalViewUtil.company.getListDept(),DataUtil.INITIAL_COMPANY_DEPARTMENT);
            DataUtil.serialize(PrincipalViewUtil.company.getAllEmployee(),DataUtil.INITIAL_COMPANY_EMPLOYEE);

            PrincipalViewUtil.totalDepartment = PrincipalViewUtil.company.getListDept().size();
            PrincipalViewUtil.totalEmployee = PrincipalViewUtil.company.getAllEmployee().size();

            PrincipalViewUtil.fillDepartmentsAndEmployeesTotal();

            viewPrincipalApp.fillEmployeesTotalLabel();
            viewPrincipalApp.fillDepartmentsTotalLabel();



            clearAllEmployeesAndSaveDefaultEmployees(PrincipalViewUtil.company.getAllEmployee());

            clearAllDepartmentAndSaveDefaultDepartments(PrincipalViewUtil.company.getListDept());

            clearAllOthersCompanyData();

            sendInitialEmployeeToPointingApplication(PrincipalViewUtil.company.getAllEmployee());

            System.out.println("My company : \n" + PrincipalViewUtil.company);
            System.out.println("Dept Number : " + PrincipalViewUtil.company.getNumberDept());


        }
    }

    /**
     * Method used to send initial company employees to Pointing Application.
     * @param list : ArrayList
     * */
    private void sendInitialEmployeeToPointingApplication(ArrayList<Employee> list){
        for (Employee employee : list) {
            String employeeUuid = employee.getID() + " : " + employee.getName() + " " + employee.getSurname();
            sendNewEmployeeToPointing(employeeUuid);
        }
    }

    /**
     * Method used to clear all other data such as check in/out or issues data.
     * */
    private void clearAllOthersCompanyData() {
        ArrayList<CheckInOutModel> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);
        FileManager.clearFile(DataUtil.CHECK_IN_OUT_PATH);

        checkInOutObservableList.clear();

        DataUtil.loadAndSaveDataCollection(list,DataUtil.COMPANY_EMPLOYEE_CHECK_IN_OUT_BACK_UP);

        FileManager.clearFile(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
        modelIssueObservableList.clear();

    }

    /**
     * Method used to clear department data and add some default departments.
     * @param listDept : ArrayList
     * */
    private void clearAllDepartmentAndSaveDefaultDepartments(ArrayList<Department> listDept) {

        ArrayList<Department> listDepartment = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

        FileManager.clearFile(DataUtil.DEPARTMENT_PATH);
        DataUtil.loadAndSaveDataCollection(listDept,DataUtil.DEPARTMENT_PATH);

        ViewDepartment.departmentList.clear();
        ViewDepartment.departmentList.addAll(listDept);

        DataUtil.loadAndSaveDataCollection(listDepartment,DataUtil.COMPANY_DELETE_DEPARTMENT);

    }

    /**
     * Method used to clear employee data and add some default employees.
     * @param allEmployee : ArrayList
     * */
    private void clearAllEmployeesAndSaveDefaultEmployees(ArrayList<Employee> allEmployee) {

        ArrayList<Employee> clearList = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        sendInitialDeleteEmployeeToPointingApplication(clearList);

        FileManager.clearFile(DataUtil.EMPLOYEE_PATH);
        DataUtil.loadAndSaveDataCollection(allEmployee,DataUtil.EMPLOYEE_PATH);

        ViewPrincipalEmployee.masterData.clear();
        ViewPrincipalEmployee.masterData.addAll(allEmployee);

        DataUtil.loadAndSaveDataCollection(clearList,DataUtil.COMPANY_DELETE_EMPLOYEE);

    }

    /**
     * Method used to send initial deleted employees from company to Pointing Application.
     * @param list : ArrayList
     * */
    private void sendInitialDeleteEmployeeToPointingApplication(ArrayList<Employee> list){
        ArrayList<String> listToSend = new ArrayList<>();
        for (Employee employee : list) {
            String employeeUuid = "Delete " + "; " + employee.getID() + " : " + employee.getName() + " " + employee.getSurname();
            listToSend.add(employeeUuid);
        }
        sendUpdateUuidToPointingApplication(listToSend);
    }

    /**
     * Method called when user click on <i>Issues</i> button<br>
     * in order to answer a related action. i.e : Show all issues.
     * */
    private void answerIssues(){
        showIssueView();
    }

    /**
     * Method called when user click on <i>Settings</i> button<br>
     * in order to answer a related action.
     * */
    private void answerSettingsRequest(){
        initAndShowSettingsView();
    }


    /**
     * Method called when user click on <i>Department</i> button<br>
     * in order to answer a related action.
     * */
    private void answerDepartmentRequest(){
        viewDepartment = new ViewDepartment();

        viewDepartment.setControllerPrincipal(this);
        ControllerDepartment controllerDepartment = ControllerDepartment.getInstance();
        controllerDepartment.setViewDepartment(viewDepartment);
        viewDepartment.setControllerDepartment(controllerDepartment);

        viewDepartment.initialize();
        viewDepartment.showDepartmentView();
    }

    /**
     * Method called when user click on <i>Employee</i> button<br>
     * in order to answer a related action.
     * */
    private void answerEmployeeRequest(){
        viewPrincipalEmployee = new ViewPrincipalEmployee();
        viewPrincipalEmployee.setControllerPrincipal(this);

        ControllerEmployee controllerEmployee = ControllerEmployee.getInstance();
        controllerEmployee.setView(viewPrincipalEmployee);
        viewPrincipalEmployee.setControllerEmployee(controllerEmployee);

        viewPrincipalEmployee.initialize();
        viewPrincipalEmployee.showEmployeeView();

    }

    /**
     * Setter for viewPrincipalApp (ViewPrincipalApp)
     * @param viewPrincipalApp : ViewPrincipalApp
     * */
    public void setViewPrincipal(ViewPrincipalApp viewPrincipalApp) {
        this.viewPrincipalApp = viewPrincipalApp;
    }

    /**
     * Method used to init and show the <i>Principal Application</i> interface.
     *
     * @param primaryStage : Stage
     * */
    public void initAndShowPrincipalView(Stage primaryStage) {
        PrincipalViewUtil.initPrincipalView(this);
        PrincipalViewUtil.showPrincipalView(primaryStage);
    }

    /*-----------------------CHECK IN OUT---------------------------*/

    /**
     * Attribute representing an instance of the first version of <i>CheckInOut</i> interface.
     * */
    private static ViewCheckInOut viewCheckInOut;

    /**
     * A String representing task to be performed when user click on <i>Check in/out</i> button<br>
     * and the <i>First Version</i> option.
     * */
    private String checkInOutRequest;

    /**
     * Temporary <i>ObservableList</i> to stock employee <i>Check In/Out</i>.
     * */
    public static final ObservableList<CheckInOutModel> checkInOutObservableList = FXCollections.observableArrayList();

    /**
     * AtomicInteger use to count the amount we click on filter button.
     * */
    private final AtomicInteger atomicIntegerForFilter = new AtomicInteger(PrincipalViewUtil.ONE);

    /**
     * Setter for check in/out request.
     * @param checkInOutRequest : String
     * */
    private void setCheckInOutRequest(String checkInOutRequest) {
        this.checkInOutRequest = checkInOutRequest;
    }

    /**
     * Method used to fill check in/out <i>tableView</i> with items.
     * @param list : ArrayList containing pointing information
     * */
    public static void fillCheckInOutTableView(ArrayList<String> list){

        int counter;

        Employee employee = findEmployeeByUUID(UUID.fromString(list.get(PrincipalViewUtil.ZERO)));

        if (employee != null) {
            System.err.println("Employee found using the UUID !!!");
            CheckInOutModel modelCheckInOut = new CheckInOutModel();
            modelCheckInOut.setEmployeeId(UUID.fromString(list.get(PrincipalViewUtil.ZERO)));
            modelCheckInOut.setEmployeeFullName(employee.getName() + " " + employee.getSurname());
            modelCheckInOut.setDayPointing(list.get(PrincipalViewUtil.ONE));
            counter = countModelInCheckInOutObservableList(modelCheckInOut);
            if ((counter % PrincipalViewUtil.TWO) == PrincipalViewUtil.ZERO){
                modelCheckInOut.setCheckIn(list.get(PrincipalViewUtil.TWO));
                modelCheckInOut.setCheckOut("-");
            }else{
                modelCheckInOut.setCheckIn("-");
                modelCheckInOut.setCheckOut(list.get(PrincipalViewUtil.TWO));
            }
            checkInOutObservableList.add(modelCheckInOut);

            DataUtil.loadAndSaveData(modelCheckInOut,DataUtil.CHECK_IN_OUT_PATH);

            ControllerCheckInOutIssue.takeCheckInOutIssue(new PointingIncident(3),modelCheckInOut);

            System.out.println("ModelCheckInOut ::: " + modelCheckInOut);


        }else{
            System.err.println("Employee not found using the UUID !!!");
        }
    }

    /**
     * Method use to count pointing related to an employee.
     * @param modelCheckInOut : CheckInOutFirstModel
     * @return counter : int
     * */
    private static int countModelInCheckInOutObservableList(CheckInOutModel modelCheckInOut){
        int counter = 0;
        for (CheckInOutModel model : checkInOutObservableList) {
            if (model.getEmployeeId().equals(modelCheckInOut.getEmployeeId())) {
                counter++;
            }
        }
        return counter;
    }

    /**
     * Method used to find an employee using the employee UUID.
     * @param uuid : UUID
     * @return An employee with the giving UUID if found; otherwise null.
     * */
    public static Employee findEmployeeByUUID(UUID uuid){
        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        if (listEmployee != null && !listEmployee.isEmpty()){
            for (Employee employee : listEmployee){
                if (employee.getID().equals(uuid)){
                    return employee;
                }
            }
        }
        return null;
    }

    /**
     * Method used to take a request when user click on <i>Check in/out</i> button.
     * @param checkInOutRequest : String
     * */
    public void takeCheckInOutRequest(String checkInOutRequest) {
        setCheckInOutRequest(checkInOutRequest);
        manageCheckInOutRequest();
    }

    /**
     * Method used to load employee pointing saved in a file.
     * */
    public void loadFirstVersionCheckInOut(){
        ArrayList<CheckInOutModel> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (list != null && !list.isEmpty()) {
            ControllerPrincipal.checkInOutObservableList.clear();
            ControllerPrincipal.checkInOutObservableList.addAll(list);
        }
    }

    /**
     * Method used to filter employee <i>CheckInOut</i> using his UUID.
     * @param uuid : UUID
     * @return <code>observableList</code> : ObservableList
     * */
    public ObservableList<CheckInOutModel> filterFirstVersionCheckInOutTableViewByUUID(UUID uuid){
        ObservableList<CheckInOutModel> observableList = FXCollections.observableArrayList();
        ArrayList<CheckInOutModel> listEmployee = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (listEmployee != null && !listEmployee.isEmpty()) {
            for (CheckInOutModel checkInOutFirstModel : listEmployee) {

                if (uuid.equals(checkInOutFirstModel.getEmployeeId())){
                    System.out.println("OK !");
                    observableList.add(checkInOutFirstModel);
                }
            }
        }
        return observableList;
    }


    /**
     * Method used to filter <i>CheckInOutVersionOne tableView</i> items.<br>
     * We can filter using <i>employee Full Name, pointing date, check In or Out</i>.
     * */
    public void handleFilterCheckInOutVersionOne() {

        FilteredList<CheckInOutModel> filteredList = new FilteredList<>(viewCheckInOut.getTableViewItem());

        viewCheckInOut.getFilterTextField().textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(check -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String value = newValue.toLowerCase();

                if (check.getEmployeeFullName().toLowerCase().contains(value)) {
                    return true;
                }else if (check.getDayPointing().toLowerCase().contains(value)) {
                    return true;
                }else if (check.getCheckIn().toLowerCase().contains(value)) {
                    return true;
                }else{
                    return check.getCheckOut().toLowerCase().contains(value);
                }

            });
            SortedList<CheckInOutModel> checkInOutFirstModelSortedList = new SortedList<>(filteredList);
            viewCheckInOut.bindSortedListWhitTableView(checkInOutFirstModelSortedList);

        });

    }

    /**
     * Method used to perform tasks related to <i>checkInOutRequest</i>.
     * */
    private void manageCheckInOutRequest(){
        switch(checkInOutRequest){
            case PrincipalViewUtil.CHECK_IN_OUT_EXPORT:
                answerExportCheckInOut();
                System.out.println("Export");
                break;
            case PrincipalViewUtil.CHECK_IN_OUT_RESET:
                answerResetCheckInOut();
                System.out.println("Reset");
                break;
            case PrincipalViewUtil.CHECK_IN_OUT_IMPORT:
                answerImportCheckInOut();
                System.out.println("Import");
                break;
            case PrincipalViewUtil.FILTER_BUTTON:
                answerFilterButtonAction();
                System.out.println("Filter Button");
                break;
            case PrincipalViewUtil.DAY_POINTING:
                answerCurrentDayPointing();
                System.out.println("Current Day Pointing");
                break;
            case PrincipalViewUtil.DELETE_POINTING:
                answerDeleteButtonAction();
                System.out.println("Delete Button");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to delete an employee check in/out.
     * */
    private void answerDeleteButtonAction(){
        CheckInOutModel SelectedCheckInOut=viewCheckInOut.getSelectedPointing();
        if(SelectedCheckInOut==null){
            viewCheckInOut.clearSelectedPointing();
            AlertMessage.showError("Please choose the pointing you wish to delete");
        }
        else{
            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice", null, "Are you sure you want to delete this employee's pointing?");
            if(AlertMessage.option.isPresent() && AlertMessage.option.get()==ButtonType.OK){
                ControllerPrincipal.checkInOutObservableList.remove(SelectedCheckInOut);
                deletePointing(SelectedCheckInOut);

            }
            viewCheckInOut.clearSelectedPointing();
        }

    }

    /**
     * Remove an employee check in/out from serialized file.
     * @param SelectedParam : CheckInOutModel
     * */
    private void deletePointing(CheckInOutModel SelectedParam){
        ArrayList<CheckInOutModel> CheckInOutListDeserialized=DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);
        if(CheckInOutListDeserialized!=null && !CheckInOutListDeserialized.isEmpty()){
            CheckInOutListDeserialized.remove(SelectedParam);
        }
        DataUtil.serialize(CheckInOutListDeserialized, DataUtil.CHECK_IN_OUT_PATH);
    }

    /**
     * Method used to show current date pointing or all pointing depending on the number of time we<br>
     * on day/all pointing button.
     * */
    private void answerCurrentDayPointing(){

        counterForDayPointing.incrementAndGet();

        if (counterForDayPointing.get() == PrincipalViewUtil.ONE){
            String day = PrincipalViewUtil.dateFormatter.format(LocalDate.now());

            ObservableList<CheckInOutModel> finalList = FXCollections.observableArrayList();

            for (CheckInOutModel checkInOutFirstModel : checkInOutObservableList) {
                if (Objects.equals(day, checkInOutFirstModel.getDayPointing())){
                    finalList.add(checkInOutFirstModel);
                }
            }

            viewCheckInOut.getTableView().setItems(finalList);
            viewCheckInOut.changeButtonName("Show All Pointing");
        }else{
            viewCheckInOut.getTableView().setItems(checkInOutObservableList);
            counterForDayPointing.set(PrincipalViewUtil.ZERO);
            viewCheckInOut.changeButtonName("Show to Day Pointing");
        }

    }

    /**
     * Method used to reset <i>Check In/Out</i> tableView and export its items into a <code>cvs</code> file.
     * */
    private void answerResetCheckInOut(){

        AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Reset CheckInOut",null,"Are you sure you want to reset check in/out tableView items ?");

        if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
            TableView<CheckInOutModel> tableView = getCheckInOutTableView();

            if (!tableView.getItems().isEmpty()){
                DataUtil.exportDataInCsvFormat(DataUtil.PATH_TO_RESET,tableView);

                clearCheckInOutTableView();
            }else{
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Reset Issue",null,"You cannot reset an empty checkInOutTableView");
            }

        }

    }

    /**
     * Method used to show import employee <i>Check In/Out</i> interface.
     * */
    private void answerImportCheckInOut(){
        ViewExport exportView = new ViewExport();
        ExportController exportController = ExportController.getInstance();
        exportController.setView(exportView);
        exportView.setExportController(exportController);
        exportView.initImportDataView();
        exportView.showImportView();
    }

    /**
     * Method used to show export employee <i>Check In/Out</i> interface.
     * */
    private void answerExportCheckInOut(){
        ViewExport exportView = new ViewExport();
        ExportController exportController = ExportController.getInstance();
        exportController.setView(exportView);
        exportView.setExportController(exportController);
        exportView.initialize();
        exportView.showExportView();
    }

    /**
     * Method called when user click on filter button in <i>ViewCheckInOutVersionOne</i> interface.<br>
     * The click will set visible filterTextField and the second one will hide it.
     * */
    private void answerFilterButtonAction(){
        switch(atomicIntegerForFilter.get()){
            case 1:
                viewCheckInOut.unHideFilterTextField(true);
                atomicIntegerForFilter.incrementAndGet();
                break;
            case 2:
                viewCheckInOut.unHideFilterTextField(false);
                atomicIntegerForFilter.decrementAndGet();
                break;
            default:
                break;
        }
    }

    /**
     * Method used to get <i>ViewCheckInOutVersionOne</i> tableView.
     * @return <code>viewCheckInOut.getTableView()</code> : TableView
     * */
    public TableView<CheckInOutModel> getCheckInOutTableView() {
        return viewCheckInOut.getTableView();
    }

    /**
     * Method used to clear all items inside <i>ViewCheckInOutVersionOne</i> tableView.
     * */
    public void clearCheckInOutTableView() {
        checkInOutObservableList.clear();
        FileManager.clearFile(DataUtil.CHECK_IN_OUT_PATH);
    }

    /**
     * Method used to simulate the button click of <i> CheckInOut First Version</i>.
     * */
    public void fireFirstVersionCheckInOut(){
        viewPrincipalApp.fireFirstVersionCheckInOut();
    }

    /**
     * Getter for viewPrincipalApp.
     * @return <code>viewPrincipalApp</code> : ViewPrincipalApp
     * */
    public ViewPrincipalApp getViewPrincipalApp(){
        return viewPrincipalApp;
    }



    /*-----------------------CHECK IN OUT---------------------------*/


    /*-----------------------EMPLOYEE---------------------------*/

    /**
     * Attribute representing viewPrincipalEmployee (ViewPrincipalEmployee).
     * */
    ViewPrincipalEmployee viewPrincipalEmployee;

    /**
     * Method used to send new employee to <i>Pointing Application</i><br>
     * when connexion is established with <i>Pointing Application</i>; otherwise the <br>
     * employee is <i>Serialized</i> in a file and as soon as connexion is established<br>
     * the contents of the file are sent to <i>Pointing Application</i>.
     * @param employeeUuid : String
     * */
    public void sendNewEmployeeToPointing(String employeeUuid) {

        if (server != null){
            new Thread(() -> {

                if (server.isConnected()){

                    server.sendMessageToClient(employeeUuid);
                }
            }).start();
        }else{
            saveEmployeeUuidNotSendToPointingApplication(employeeUuid);
        }


    }

    /**
     * Method used to save employee not send to <i>Pointing Application</i>.
     * @param employeeUuid : String
     * */
    private void saveEmployeeUuidNotSendToPointingApplication(String employeeUuid){
        DataUtil.loadAndSaveData(employeeUuid,DataUtil.UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method use to send new employee not send to <i>Pointing Application</i>.
     * */
    public void sendEmployeeUuidToPointingApplication(){
        sendChangesToPointingApplication(DataUtil.UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method use to send changes which are not sent to <i>Pointing Application</i>.
     * @param path : String
     * */
    public void sendChangesToPointingApplication(String path){
        if (server != null){
            ArrayList<String> list = DataUtil.deserialize(path);

            if (list != null && !list.isEmpty()){
                if (server.isConnected()){
                    for (String s : list){
                        System.out.println("?+++? " + s);
                        server.sendMessageToClient(s);
                    }

                    FileManager.clearFile(path);
                }
            }
        }
    }

    /**
     * Method use to send delete employee not send to <i>Pointing Application</i>.
     * */
    public void sendDeleteEmployeeToPointingApplication(){
        sendChangesToPointingApplication(DataUtil.DELETE_UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method used to send updated employee to <i>Pointing Application</i><br>
     * when connexion is established with <i>Pointing Application</i>; otherwise the <br>
     * employee is <i>Serialized</i> in a file and as soon as connexion is established<br>
     * the contents of the file are sent to <i>Pointing Application</i>.
     * @param listToSerialize : ArrayList
     * */
    public void sendUpdateUuidToPointingApplication(ArrayList<String> listToSerialize) {
        if (server != null){

            new Thread(() -> {

                if (server.isConnected()){
                    server.sendMessageToClient(listToSerialize.toString());

                }
            }).start();
        }else{
            ArrayList<String> list = DataUtil.deserialize(DataUtil.DELETE_UUID_EMPLOYEE_NOT_SEND_PATH);
            if (list != null && !list.isEmpty()){
                listToSerialize.addAll(list);
            }
            DataUtil.serialize(listToSerialize,DataUtil.DELETE_UUID_EMPLOYEE_NOT_SEND_PATH);
        }
    }

    /**
     * Method used to send Update employee to <i>Pointing Application</i> in order to save the changes.
     * @param emp : Employee
     * */
    public void sendUpdateEmployeeToPointingApplication(Employee emp) {
        String employeeUuid = emp.getID() + " : " + emp.getName() + " " + emp.getSurname();

        sendNewEmployeeToPointing(employeeUuid);
    }


    /**
     * Method used to send Updated employee to <i>Pointing Application</i> in order to delete it.
     * @param deleteString : String
     * */
    public void sendDeleteUuidToPointingApplication(String deleteString) {
        if (server != null){

            new Thread(() -> {

                if (server.isConnected()){
                    server.sendMessageToClient(deleteString);

                }
            }).start();
        }else{
            saveUpdateToDeleteInPointingApplication(deleteString);

        }
    }

    /**
     * Method used to save updated employee not send to <i>Pointing Application</i>.
     * @param deleteString : String
     * */
    private void saveUpdateToDeleteInPointingApplication(String deleteString){
        DataUtil.loadAndSaveData(deleteString,DataUtil.UPDATE_UUID_EMPLOYEE_NOT_SEND_PATH);
    }

    /**
     * Method used to send updated employee which are not sent to <i>Pointing Application</i>.
     * */
    private void sendOldValueOfEmployeeUpdate(){

        sendChangesToPointingApplication(DataUtil.UPDATE_UUID_EMPLOYEE_NOT_SEND_PATH);
        System.out.println("Old value");

    }



    /*-----------------------EMPLOYEE---------------------------*/





    /*-----------------------DEPARTMENT---------------------------*/

    /**
     * Attribute representing viewDepartment (ViewDepartment).
     * */
    private ViewDepartment viewDepartment;

    /*-----------------------DEPARTMENT---------------------------*/

    /*-----------------------SETTINGS---------------------------*/

    /**
     * Attribute for settingsView (SettingsView).
     * */
    private ViewSettings settingsView;

    /**
     * Attribute for settingsModel (SettingsModel).
     * */
    private ModelSettings settingsModel;

    /**
     * String representing settings request.
     * */
    private String settingsRequest;

    /**
     * IP address.
     * */
    private String stringIP;

    /**
     * Port number (String).
     * */
    private String stringPort;

    /**
     * Port number (Integer).
     * */
    private int settingsPort;

    /**
     * A <i>Sever</i> used to establish connexion with <i>Pointing Application</i><br>
     * in order to exchange data through <i>Socket</i> using the <b><i>TCP</i></b> protocol.
     * */
    private Server server;


    /**
     * Setter for settingsRequest.
     * @param settingsRequest :String
     * */
    private void setSettingsRequest(String settingsRequest) {
        this.settingsRequest = settingsRequest;
    }

    /**
     * Method used to take the request corresponding to user interaction.<br>
     * in Settings interface.
     *
     * @param request : String
     * */
    public void takeSettingsRequest(String request) {
        setSettingsRequest(request);
        manageSettingsRequest();
    }

    /**
     * Method used to perform the request action according to settingsRequest value.<br>
     * If settingsRequest is equal to <i>Open Connexion</i> connexion will be opened in order<br>
     * to connect to a <i>Client</i>.
     * */
    private void manageSettingsRequest() {

        switch (settingsRequest){
            case SettingsViewUtil.CANCEL :
                closeSettings();
                System.out.println("CANCEL");
                break;

            case SettingsViewUtil.OPEN_CONNEXION :

                stringIP = settingsView.getIP();
                stringPort = settingsView.getPort();
                settingsModel = new ModelSettings();

                if (!stringIP.isEmpty() && !stringPort.isEmpty()) {

                    if (isIPCorrect(stringIP)){
                        settingsModel.setIpAddress(stringIP);
                    }else{
                        System.err.println("Please enter IP address and Port !!!");
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"IP Issue",null,"Please enter an valid IP address !!!");
                    }

                    try{
                        if (!stringPort.isEmpty()){

                            settingsPort = Integer.parseInt(stringPort);

                            settingsModel.setPort(settingsPort);

                            settingsView.fillTextArea(stringIP,stringPort);

                            settingsView.clearTextFields();

                            new Thread(() -> {
                                OpenConnexion();
                                if (server.isConnected()){

                                    saveSettingsInfo();

                                    System.out.println("Server Open the Connexion");

                                    server.receiveMessageFromClient();
                                    server.sendMessageToClient("Server receive your message");

                                    sendEmployeeUuidToPointingApplication();
                                    sendDeleteEmployeeToPointingApplication();
                                    sendOldValueOfEmployeeUpdate();

                                }
                            }).start();



                        }else{
                            throw new IllegalArgumentException("Port number is composite at least on four digits. Please try again !!!");
                        }
                    }catch (NumberFormatException e){
                        settingsView.clearTextFields();
                        System.err.println("Invalid Port Number. Port number should be composite at least on three digits !!!");
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"Port Number Issue",null,"Invalid Port Number. Port number should be composite at least on four digits !!!");
                    }catch (IllegalArgumentException e){
                        settingsView.clearTextFields();
                        System.err.println(e.getMessage());
                        AlertMessage.setAlert(Alert.AlertType.WARNING,"Port Number Issue",null,e.getMessage());
                    }

                    System.out.println(settingsModel);

                }else {
                    settingsView.clearTextFields();
                    System.err.println("Please enter IP address and Port !!!");
                    AlertMessage.setAlert(Alert.AlertType.WARNING,"IP and Port Issue",null,"Please enter IP address and Port !!!");
                }

                System.out.println("OPEN CONNEXION");
                break;

            default :
                break;
        }
    }

    /**
     * Method used to <i>Open Connexion</i>.
     * */
    private void OpenConnexion() {

        server = new Server(settingsModel);

    }

    /**
     * Method used to check if an <i>IP address</i> is a valid one.
     * @param ip : String
     * @return true if IP address is valid, false otherwise.
     * */
    private boolean isIPCorrect(String ip) {

        if (ip.matches(SettingsViewUtil.IP_STRING_PATTERN) || ip.matches(SettingsViewUtil.IP_STRING_UP_PATTERN)){
            return true;
        }else if (ip.matches(SettingsViewUtil.IP_NUMBER_PATTERN)){
            return !ipStartWithZero(ip) && !ipStartWithDotAndNotEndWithDot(ip);
        }else {
            return false;
        }

    }

    /**
     * Method used to check if an <i>IP address</i> doesn't start or end with a dot.
     * @param ip : String
     * @return true if IP address start or end with a dot, false otherwise.
     * */
    private boolean ipStartWithDotAndNotEndWithDot(String ip) {
        char[] list = ip.toCharArray();
        return String.valueOf(list[SettingsViewUtil.ZERO]).equals(SettingsViewUtil.IP_CANNOT_START_OR_END_WITH_DOT) ||
                String.valueOf(list[list.length- SettingsViewUtil.ONE]).equals(SettingsViewUtil.IP_CANNOT_START_OR_END_WITH_DOT);
    }

    /**
     * Method used to check if an <i>IP address</i> doesn't start with a zero.
     * @param ip : String
     * @return true if IP address doesn't start with zero, false otherwise.
     * */
    private boolean ipStartWithZero(String ip) {
        return String.valueOf(ip.toCharArray()[SettingsViewUtil.ZERO]).equals(SettingsViewUtil.IP_CANNOT_START_WITH_ZERO);
    }

    /**
     * Setter for settingsView (SettingsView).
     * @param settingsView : SettingsView
     * */
    public void setSettingsView(ViewSettings settingsView) {
        this.settingsView = settingsView;
    }

    /**
     * Method used to close <i>Settings</i> interface.
     * */
    private void closeSettings(){
        SettingsViewUtil.settingStage.close();
    }


    /**
     * Method used to init and show <i>Settings</i> interface when user click<br>
     * on <i>Settings</i> button.
     * */
    public void initAndShowSettingsView(){
        SettingsViewUtil.initSettingsView(this);
        SettingsViewUtil.showSettingsView(SettingsViewUtil.settingStage);
        PrincipalViewUtil.addIcon(SettingsViewUtil.settingStage, PrincipalViewUtil.ICON_IMAGE_PATH);
    }

    /**
     * Method used to close connexion with <i>Pointing Application</i>.
     * */
    public void closeConnexion() {
        server.closeConnexion();
    }

    /**
     * Method used to check if <i>server</i> is null.
     * @return true if <i>server</i> is null, false otherwise.
     * */
    public boolean isConnexionOpen() {
        return server == null;

    }

    /**
     * Method used to <i>serialize</i> settings information when connexion<br>
     * is established with Pointing Application.
     * */
    private void saveSettingsInfo(){
        ArrayList<ModelSettings> listToSerialize = new ArrayList<>();

        ArrayList<ModelSettings> listSettings = DataUtil.deserialize(DataUtil.SETTING_PATH);

        if (listSettings != null && !listSettings.isEmpty()) {
            listToSerialize.addAll(listSettings);
        }
        listToSerialize.add(settingsModel);

        DataUtil.serialize(listToSerialize,DataUtil.SETTING_PATH);
    }


    /*-----------------------SETTINGS---------------------------*/



    /*-----------------------ADD POINTING---------------------------*/

    /**
     * Attribute representing viewAddPointing (ViewAddPointing).
     * */
    private ViewAddPointing viewAddPointing;

    /**
     * Attribute representing addNewPointingModel (AddNewPointing).
     * */
    private AddNewPointing addNewPointingModel;

    /**
     * String representing Add new pointing request.
     * */
    private String stringAddPointingRequest;

    public static final ObservableList<String> observableListForAddPointingFilter = FXCollections.observableArrayList();

    /**
     * Setter for add new pointing request.
     * @param stringAddPointingRequest : String
     * */
    private void setAddPointingRequest(String stringAddPointingRequest) {
        this.stringAddPointingRequest = stringAddPointingRequest;
    }

    /**
     * Method used to take request when user click on Add pointing button.
     * @param request : String
     * */
    public void takeAddPointingRequest(String request) {
        setAddPointingRequest(request);
        manageAddPointingRequest();
    }

    /**
     * Action performed when user click on Add pointing button.
     * */
    private void manageAddPointingRequest() {
        switch (stringAddPointingRequest){
            case PrincipalViewUtil.ADD_POINTING :
                try{
                    answerAddNewPointing();
                }catch (IllegalArgumentException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Add Pointing Error",null,e.getMessage());
                }catch(PrincipalException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Manual Add Pointing Error",null,e.getMessage());
                }

                break;
            case PrincipalViewUtil.CLOSE_POINTING:
                ViewAddPointing.stage.close();
                System.out.println("Close Pointing");
                break;
            default:
                break;
        }
    }



    /**
     * Action performed when user click in Add button in Add new pointing interface.
     * */
    private void answerAddNewPointing() {
        addNewPointingModel = new AddNewPointing();

        String uuid = viewAddPointing.getUuidEmployee();
        int inHour = viewAddPointing.getInHour();
        int inMinute = viewAddPointing.getInMinute();
        String inOutValue = viewAddPointing.getCheckInOutValue();


        LocalDate selectLocalDate = viewAddPointing.getSelectDate();
        LocalDate checkLocalDate = LocalDate.now();

        if (uuid != null ){
            if(!isDayAfterCurrentDate(checkLocalDate,selectLocalDate)){
                addNewPointingModel.setUuidEmployee(uuid);

                if (checkLocalDate.format(PrincipalViewUtil.dateFormatter).equals(
                        selectLocalDate.format(PrincipalViewUtil.dateFormatter)
                )){
                    if (LocalDateTime.now().getHour() < inHour){

                        throw new IllegalArgumentException("For the same date, hour should be behind current day hour.");
                    }
                    if (LocalDateTime.now().getHour() == inHour){
                        if(LocalDateTime.now().getMinute() < inMinute){
                            throw new IllegalArgumentException("For the same date, minute should be behind current minute.");
                        }
                    }

                }



                addNewPointingModel.setHour(inHour);
                addNewPointingModel.setMinute(inMinute);

                String[] employeeId = uuid.split(" : ");

                CheckInOutModel checkInOutFirstModel = new CheckInOutModel();

                if (employeeId.length == PrincipalViewUtil.TWO){

                    String date = viewAddPointing.getSelectDate().format(PrincipalViewUtil.dateFormatter);

                    checkInOutFirstModel.setEmployeeId(UUID.fromString(employeeId[PrincipalViewUtil.ZERO]));
                    checkInOutFirstModel.setEmployeeFullName(employeeId[PrincipalViewUtil.ONE]);
                    checkInOutFirstModel.setDayPointing(date);
                }else{
                    System.err.println("Error, employee selected is not correct !!!");
                    throw new PrincipalException("Error, employee selected is not correct !!!",new IllegalArgumentException());
                }

                switch(inOutValue){
                    case "IN":
                        if (!getAnEmployeePointingByDate(
                                UUID.fromString(employeeId[PrincipalViewUtil.ZERO]),viewAddPointing.getSelectDate()
                        ).isEmpty()){
                            if (isManualPointingValidForEmployee("IN",getAnEmployeePointingByDate(
                                    UUID.fromString(employeeId[PrincipalViewUtil.ZERO]),viewAddPointing.getSelectDate()
                            ))){
                                checkInOutFirstModel.setCheckIn(addNewPointingModel.getTime());
                                checkInOutFirstModel.setCheckOut("-");
                            }else{
                                throw new PrincipalException("Error, according to the date entered, it is a checkOut which is expected.");
                            }
                        }else{
                            checkInOutFirstModel.setCheckIn(addNewPointingModel.getTime());
                            checkInOutFirstModel.setCheckOut("-");
                        }
                        break;
                    case "OUT":
                        if (!getAnEmployeePointingByDate(
                                UUID.fromString(employeeId[PrincipalViewUtil.ZERO]),viewAddPointing.getSelectDate()
                        ).isEmpty()){
                            if (isManualPointingValidForEmployee("OUT",getAnEmployeePointingByDate(
                                    UUID.fromString(employeeId[PrincipalViewUtil.ZERO]),viewAddPointing.getSelectDate()
                            ))){
                                checkInOutFirstModel.setCheckIn("-");
                                checkInOutFirstModel.setCheckOut(addNewPointingModel.getTime());
                            }else{
                                throw new PrincipalException("Error, according to the date entered, it is a checkIn which is expected.");
                            }
                        }else{
                            throw new PrincipalException("Error, according to the date entered, it is a checkIn which is expected.");
                        }
                        break;
                    default:
                        break;
                }

                checkInOutObservableList.add(checkInOutFirstModel);

                DataUtil.loadAndSaveData(checkInOutFirstModel,DataUtil.CHECK_IN_OUT_PATH);

                ControllerCheckInOutIssue.takeCheckInOutIssue(new PointingIncident(3),checkInOutFirstModel);

                initAddPointingValues();

                AlertMessage.setAlert(Alert.AlertType.INFORMATION,"Add Pointing",null,"Employee pointing is successfully added");

                System.out.println("New Pointing : " + addNewPointingModel.toString());
            }
            else {
                initAddPointingValues();
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Date Error",null,"Choose a valid day !!!");
            }

        }else{
            initAddPointingValues();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Error About Employee ID",null,"Employee ID cannot be null !!!");
        }

    }

    /**
     * Get all employee pointing for a given date.
     * @param date : LocalDate
     * @return <code>datePointingList</code> : ArrayList
     * */
    private static ArrayList<CheckInOutModel> getAllPointingByDate(LocalDate date){

        ArrayList<CheckInOutModel> datePointingList = new ArrayList<>();

        ArrayList<CheckInOutModel> list = DataUtil.deserialize(DataUtil.CHECK_IN_OUT_PATH);

        if (list != null && !list.isEmpty()){
            for (CheckInOutModel checkInOutModel : list){
                LocalDate checkDate = LocalDate.parse(checkInOutModel.getDayPointing(),PrincipalViewUtil.dateFormatter);
                if (date.format(PrincipalViewUtil.dateFormatter).equals(
                        checkDate.format(PrincipalViewUtil.dateFormatter)
                )){
                    datePointingList.add(checkInOutModel);
                }
            }
        }


        return datePointingList;
    }

    /**
     * Get a specific employee pointing by using its UUID and the date of pointing.
     * @param uuid : UUID
     * @param date : LocalDate
     * @return <code>listEmployeePointing</code> : ArrayList
     * */
    public static ArrayList<CheckInOutModel> getAnEmployeePointingByDate(UUID uuid,LocalDate date){

        ArrayList<CheckInOutModel> listEmployeePointing = new ArrayList<>();

        ArrayList<CheckInOutModel> list = getAllPointingByDate(date);

        if (!list.isEmpty()){
            for (CheckInOutModel checkInOutModel : list){
                if (Objects.equals(uuid,checkInOutModel.getEmployeeId())){
                    listEmployeePointing.add(checkInOutModel);
                }
            }
        }

        return listEmployeePointing;

    }

    /**
     * Method used to check if the manual pointing for a specific employee is correct.
     * @param inOutValue : String
     * @param list : ArrayList
     * @return {@code true} if check in/out is correct; {@code false} otherwise.
     * */
    private boolean isManualPointingValidForEmployee(String inOutValue, ArrayList<CheckInOutModel> list){
        return switch (inOutValue) {
            case "IN" -> list.getLast().getCheckIn().equals("-") && !list.getLast().getCheckOut().equals("-");
            case "OUT" -> !list.getLast().getCheckIn().equals("-") && list.getLast().getCheckOut().equals("-");
            default -> false;
        };
    }

    /**
     * Initialize manual pointing value.
     * */
    private void initAddPointingValues(){
        viewAddPointing.fillTimeSpinner();
        viewAddPointing.setComboBoxInOutInitValue();
        viewAddPointing.setComboBoxForEmployeeIdValueToNull();
        viewAddPointing.setDatePickerValueToLocalDateNow();
    }

    /**
     * Method used to fill comboBoxForEmployeeId in <i>ViewAddPointing</i> interface.
     * */
    public void fillComboBoxWithEmployee(){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (list != null && !list.isEmpty()){
            for (Employee employee : list){
                String empId = employee.getID() + " : " + employee.getName() + " " + employee.getSurname();
                viewAddPointing.addEmployeeToComboBox(empId);
            }
        }
    }

    /**
     * Fill add manual pointing comboBox with employee information.
     * */
    private void fillObservableListForAddPointingFilter(){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (list != null && !list.isEmpty()){
            for (Employee employee : list){
                String empId = employee.getID() + " : " + employee.getName() + " " + employee.getSurname();

                if (!observableListForAddPointingFilter.contains(empId)){
                    observableListForAddPointingFilter.add(empId);
                }
            }
        }
    }

    /**
     * Method used to check to compare two LocalDates.
     * @param currentDate : LocalDate
     * @param date : LocalDate
     * @return <code>true</code> if currentDate is before date; otherwise <code>false</code>
     * */
    private boolean isDayAfterCurrentDate(LocalDate currentDate, LocalDate date){
        return currentDate.isBefore(date) ;
    }




    /*-----------------------ADD POINTING---------------------------*/


    /*-----------------------ISSUES---------------------------*/

    /**
     * Attribute representing viewIssue (ViewIssue).
     * */
    private ViewIssue viewIssue;

    /**
     * Temporary <i>ObservableList</i> to stock <i>Issues</i> related to an employee or department.
     * */
    public static final ObservableList<ModelIssue> modelIssueObservableList = FXCollections.observableArrayList();


    /**
     * Method used to show Issues interface.
     * */
    private void showIssueView() {
        viewIssue = new ViewIssue();
        viewIssue.setControllerPrincipal(this);
        viewIssue.initialize();
        loadIssues(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
        viewIssue.fillTableView();
        viewIssue.showIssueView();
    }

    /**
     * A String representing a task to be performed when click on a button in the <i>ViewIssue</i> interface.
     * */
    private String actionIssuesRequest;

    /**
     * Method used to take the request of the user.
     * @param actionIssuesRequest : String
     * */
    public void takeActionIssuesRequest(String actionIssuesRequest) {
        this.actionIssuesRequest = actionIssuesRequest;
        manageActionIssuesRequest();
    }

    /**
     * Method used to manage the request coming from <i>ViewIssue</i> interface.
     * */
    private void manageActionIssuesRequest(){
        switch (actionIssuesRequest){
            case PrincipalViewUtil.SETTLE_ISSUE:
                settleAnIssue();
                System.out.println("Settle");
                break;
            case PrincipalViewUtil.RESET_ISSUE:
                resetAllIssue();
                System.out.println("Reset");
                break;
            case PrincipalViewUtil.DELETE_ISSUE:
                deleteAnIssue();
                System.out.println("Delete");
                break;
            case PrincipalViewUtil.CANCEL_ISSUE:
                viewIssue.closeStage();
                System.out.println("Cancel");
                break;
            default:
                break;
        }
    }

    /**
     * Method used to correct a specific issue in <i>ViewIssue</i> interface.
     * */
    private void settleAnIssue(){
        ModelIssue modelIssue = viewIssue.getSelectedItem();

        if (modelIssue != null){
            viewIssue.closeStage();


            if (modelIssue.getIssues() instanceof Employee employee){
                answerEmployeeRequest();

                viewPrincipalEmployee.setItemSelected(employee);

                ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

                if (list != null && !list.isEmpty()){
                    if (list.contains(employee)){
                        Employee emp = findEmployeeByUUID(employee.getID());
                        if (emp != null){
                            if (emp.getStatus() == null || emp.getDept().isEmpty()){
                                viewPrincipalEmployee.fireHandleUpDate();
                            }else{
                                viewPrincipalEmployee.clearSelectionTableView();
                                AlertMessage.setAlert(Alert.AlertType.ERROR,"Settle Issue",null,"Issues are corrected.\n" +
                                        "You have to delete a related issue.");
                            }
                        }

                    }else{
                        AlertMessage.setAlert(Alert.AlertType.ERROR,"Error About Settle Issue",null,"This employee doesn't exist.\n" +
                                "You have to delete a related issue.");
                    }
                }else{
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Error About Settle Issue",null,"This employee doesn't exist.\n" +
                            "You have to delete a related issue.");
                }
            }else{
                if (modelIssue.getIssues() instanceof Department department){

                    ArrayList<Department> listDepartment = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);

                    if (listDepartment != null && !listDepartment.isEmpty()){
                        if (listDepartment.contains(department)){
                            Department dept = findDepartment(department);

                            if (dept != null){
                                if (dept.getNameRes() == null || dept.getNameRes().isEmpty()){
                                    answerDepartmentRequest();
                                    viewDepartment.setItemSelected(department);
                                    viewDepartment.fireHandleUpDate();
                                }else{
                                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Settle Issue",null,"Issues are corrected.\n" +
                                            "You have to delete a related issue.");
                                }
                            }

                        }else{
                            AlertMessage.setAlert(Alert.AlertType.ERROR,"Settle Issue",null,"Issues are corrected.\n" +
                                    "You have to delete a related issue.");
                        }
                    }else{
                        AlertMessage.setAlert(Alert.AlertType.ERROR,"Error About Settle Issue",null,"This department doesn't exist.\n" +
                                "You have to delete a related issue.");
                    }

                    System.out.println("Settle department issue !!!");
                }
            }

        }else{
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Settle Issue Error",null,"You have to select an issue first !!!");
        }
    }

    /**
     * Find a department in all department list.
     * @param department : Department
     * @return <code>dept</code> : Department if found; <code>null</code> otherwise.
     * */
    private Department findDepartment(Department department){
        ArrayList<Department> listDepartment = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);
        for (Department dept : listDepartment){
            if (dept.equals(department)){
                return dept;
            }
        }
        return null;
    }

    /**
     * Method used to reset all issues in <i>ViewIssue</i> interface.
     * */
    private void resetAllIssue(){

        AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to reset all issues ?");

        if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
            if (!modelIssueObservableList.isEmpty()){
                FileManager.clearFile(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                modelIssueObservableList.clear();
            }else{
                AlertMessage.setAlert(Alert.AlertType.ERROR,"Reset Issue",null,"You cannot reset an empty issueTableView");
            }

        }else{
            viewIssue.clearSelectionModel();
        }

    }

    /**
     * Method used to delete a specific issue in <i>ViewIssue</i> interface.
     * */
    private void deleteAnIssue(){
        ModelIssue modelIssue = viewIssue.getSelectedItem();

        if (modelIssue != null){

            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to delete this issues ?");

            if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
                ArrayList<ModelIssue> list = DataUtil.deserialize(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);

                if (list != null && !list.isEmpty()){
                    if (list.contains(modelIssue)){
                        System.err.println("Issue is found !!!");

                        list.remove(modelIssue);

                    }
                    modelIssueObservableList.remove(modelIssue);
                    DataUtil.serialize(list,DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                    loadIssues(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                }
            }else{
                viewIssue.clearSelectionModel();
            }

        }else{
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Delete Issue Error",null,"You have to select an issue first !!!");
        }
    }

    /**
     * An attribute representing an <i>ModelIssue</i>.
     * */
    private static final ModelIssue modelIssue = new ModelIssue();

    /**
     * Attribute representing the <i>TypeIssue</i>.
     * */
    private TypeIssue typeIssue;

    /**
     * Method used to take an issue on an <i>Object</i>.
     * @param typeIssue : TypeIssue
     * @param object : Object
     * */
    public void takeIssueRequest(TypeIssue typeIssue,Object object) {
        new Thread(()->{
            this.typeIssue = typeIssue;
            modelIssue.setIssues(object);
            manageIssues();
        }).start();

    }

    /**
     * Method used to manage an Issue type according to the type <i>Object</i>.
     * */
    private void manageIssues() {

        switch(typeIssue.getType()){
            case PrincipalViewUtil.ONE:
                if (modelIssue.getIssues() instanceof Employee emp){

                    if(emp.getDept().isEmpty() && emp.getStatus() == null){

                        typeIssue.setMessage("This employee doesn't have a status and department");
                        modelIssue.setTypeIssue(typeIssue);
                        DataUtil.loadAndSaveData(modelIssue,DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);

                    }else{
                        if (emp.getDept().isEmpty()){
                            typeIssue.setMessage("This employee doesn't have department");
                            modelIssue.setTypeIssue(typeIssue);
                            DataUtil.loadAndSaveData(modelIssue,DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                        }else if(emp.getStatus() == null){
                            typeIssue.setMessage("This employee doesn't have a status");
                            modelIssue.setTypeIssue(typeIssue);
                            DataUtil.loadAndSaveData(modelIssue,DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                        }
                    }

                }

                break;
            case PrincipalViewUtil.TWO:

                if (modelIssue.getIssues() instanceof Department department){
                    if (department.getNameRes() == null || department.getNameRes().isEmpty()){
                        typeIssue.setMessage("This department doesn't have a responsible");
                        modelIssue.setTypeIssue(typeIssue);
                        DataUtil.loadAndSaveData(modelIssue,DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);
                    }
                }

                break;

            default:
                break;
        }

        loadIssues(DataUtil.NEW_EMPLOYEE_OR_Department_ISSUES);


    }

    /**
     * Method used to load all issues save in a file.
     * @param path : String
     * */
    private void loadIssues(String path){
        ArrayList<ModelIssue> list = DataUtil.deserialize(path);

        if (list != null && !list.isEmpty()){

            modelIssueObservableList.clear();
            modelIssueObservableList.addAll(list);
        }

    }

    /**
     * Method used set disable all buttons in <i>ViewPrincipalApp</i>.
     * @param disable : boolean
     * */
    public void disableAllButtons(boolean disable){
        viewPrincipalApp.disableALLButtons(disable);

    }



    /*-----------------------ISSUES---------------------------*/


    /*-----------------------TOTAL WORK STATISTICS---------------------------*/
    /**
     * An instance of <i>ViewStatistic</i>.
     * */
    ViewStatistic totalWorkStatisticView;
    /*-----------------------TOTAL WORK STATISTICS---------------------------*/

    /*-----------------------DUE TIME STATISTICS---------------------------*/
    /**
     * An instance of <i>ViewStatistic</i>.
     * */
    ViewStatistic dueTimeStatisticView;
    /*-----------------------DUE TIME STATISTICS---------------------------*/

    /*-----------------------PLUS TIME STATISTICS---------------------------*/
    /**
     * An instance of <i>ViewStatistic</i>.
     * */
    ViewStatistic plusTimeStatisticView;
    /*-----------------------PLUS TIME STATISTICS---------------------------*/


}
