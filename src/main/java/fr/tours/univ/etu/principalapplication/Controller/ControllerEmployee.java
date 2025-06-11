package fr.tours.univ.etu.principalapplication.Controller;


import fr.tours.univ.etu.principalapplication.Controller.HireInfoController.ControllerHireInfo;
import fr.tours.univ.etu.principalapplication.Model.HireInfo.HireInfoModel;
import fr.tours.univ.etu.principalapplication.View.HireInfoView.ViewHireInfo;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.View.ViewCheckInOut;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalApp;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalEmployee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;


/**
 * ControllerEmployee class representing a <i>Controller</i> for <br>
 * <i>ViewPrincipalEmployee</i> in order to manage all interaction with<br>
 * users. This class is a <i>Singleton</i> one.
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
public class ControllerEmployee {

    /**
     * Attribute representing an instance of <i>Employee</i>.
     * */
    private Employee employee;

    /**
     * An instance of <i>ViewPrincipalEmployee</i>.
     * */
    private ViewPrincipalEmployee view;

    /**
     * String representing a request from <i>ViewPrincipalEmployee</i>.<br>
     * This value is updated whenever user click on a button in <i>ViewPrincipalEmployee</i>.
     * */
    private String employeeRequest;

    /**
     * Attribute used to determine number of click update button.
     * */
    private final AtomicInteger counter = new AtomicInteger(PrincipalViewUtil.ZERO);


    /**
     * Default constructor.
     * */
    private ControllerEmployee() {}

    /**
     * An instance of <i>ControllerEmployee</i>.
     * */
    private static ControllerEmployee instance;

    /**
     * Getter for the <i>ControllerEmployee</i> class instance.
     * @return instance : <i>ControllerEmployee</i>
     * */
    public static ControllerEmployee getInstance() {
        if (instance == null) {
            instance = new ControllerEmployee();
        }
        return instance;
    }

    /**
     * Setter for employee (<i>Employee</i>).
     * @param employee : Employee
     * */
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    /**
     * Setter for view (<i>ViewPrincipalEmployee</i>).
     * @param view : ViewPrincipalEmployee
     * */
    public void setView(ViewPrincipalEmployee view) {
        this.view = view;
    }

    /**
     * Setter for the request.
     * @param employeeRequest : String
     * */
    private void setEmployeeRequest(String employeeRequest) {
        this.employeeRequest = employeeRequest;
    }

    /**
     * Method used to take request when user click on button in <i>ViewPrincipalEmployee</i><br>
     * interface.
     * @param employeeRequest : String
     * */
    public void takeEmployeeRequest(String employeeRequest) {
        setEmployeeRequest(employeeRequest);
        manageEmployeeRequest();
    }

    /**
     *Method used to manage all interaction with <i>ViewPrincipalEmployee</i><br>
     * interface.
     * */
    private void manageEmployeeRequest() {
        switch(employeeRequest){
            case PrincipalViewUtil.ADD_EMPLOYEE_BUTTON:
                answerAddEmployee();
                System.out.println("Add Employee Button");
                break;
            case PrincipalViewUtil.DELETE_EMPLOYEE_BUTTON:
                answerDeleteEmployee();
                System.out.println("Delete Employee Button");
                break;
            case PrincipalViewUtil.UPDATE_EMPLOYEE_BUTTON:
                answerUpdateEmployee();
                System.out.println("Update Employee Button");
                break;
            case PrincipalViewUtil.SHOW_POINTING_BUTTON:
                answerShowEmployeePointing();
                System.out.println("Show Pointing Button");
                break;
            case PrincipalViewUtil.EMPLOYEE_DETAIL_BUTTON:
                answerShowEmployeeDetail();
                System.out.println("Employee Detail Button");
                break;
            case PrincipalViewUtil.HIRE_INFORMATION:
                answerHireInfo();
                System.out.println("Hire Info Button");
                break;
            default:
                break;
        }
    }

    /**
     * Method called when user click on <i>HireInfo</i> button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will show information about employee hire day and salary.
     * */
    private void answerHireInfo() {

        Employee selected = view.getSelectedItem();

        if (selected != null) {

            view.clearSelectionTableView();
            view.clearFields();

            viewHireInfo = new ViewHireInfo();
            ControllerHireInfo controllerHireInfo = ControllerHireInfo.getInstance();
            controllerHireInfo.setViewHireInfo(viewHireInfo);
            viewHireInfo.setControllerHireInfo(controllerHireInfo);



            viewHireInfo.initialize();
            viewHireInfo.showHireInfo();

            controllerHireInfo.setEmployee(selected);
            controllerHireInfo.setDisableOrAbleHireInfoContents();
            controllerHireInfo.setOnActionCheckBox();

        }else{
            view.clearFields();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Hire Info Error",null,"You have to select an employee first !!!");
        }



    }

    /*-------------------------------HIRE INFO----------------------------------*/
    /**
     * An instance of ViewHireInfo.
     * */
    ViewHireInfo viewHireInfo;
    /*-------------------------------HIRE INFO----------------------------------*/

    /**
     * Method called when user click on add button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will add a new <i>Employee</i> in employee tableView.<br>
     * When some issues occurred an <i>alert</i> box is shown to inform user.
     * */
    private void answerAddEmployee() {

        if (!view.getNameFromTextField().isEmpty() && !view.getSurnameFromTextField().isEmpty()) {

            if (PrincipalViewUtil.isWorkingTimeValid(view.getArrivalHour(),view.getDepartureHour())){

                String arrivalTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
                String departureTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());
                Employee newEmp = new Employee(
                        view.getDeptFromComboBox() != null ? view.getDeptFromComboBox() : "",
                        view.getNameFromTextField(),
                        view.getSurnameFromTextField(),
                        view.getStatusFromComboBox(),
                        arrivalTime,
                        departureTime

                );
                ViewPrincipalEmployee.masterData.add(newEmp);
                view.setItemsToTableView();

                saveEmployee(newEmp);

                ViewPrincipalApp.fillDepartmentsAndEmployeesTotal();
                ControllerPrincipal.getInstance().getViewPrincipalApp().fillEmployeesTotalLabel();

                String employeeUuid = newEmp.getID() + " : " + newEmp.getName() + " " + newEmp.getSurname();

                view.sendNewEmployeeToPointing(employeeUuid);
                view.takeIssueRequest(new TypeIssue(PrincipalViewUtil.ONE),newEmp);

                view.clearFields();

                System.out.println("CE");

            }else{

                AlertMessage.setAlert(Alert.AlertType.ERROR,"Work Time Error",null, "Please enter a correct Work Time !");
            }


        } else {
            view.clearFields();
            AlertMessage.showAlert("Add Employee Warning", "Please enter the Name and Surname !");
        }
        view.clearSelectionTableView();


    }

    /**
     * Method called when user click on delete button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will delete an employee in the tableView.<br>
     * When some issues occurred an <i>alert</i> box is shown to inform user.
     * */
    private void answerDeleteEmployee() {

        Employee selected = view.getSelectedItem();

        if (selected != null) {
            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to delete this employee ?");

            if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK) {
                ViewPrincipalEmployee.masterData.remove(selected);
                deleteEmployee(selected);
                saveDeleteEmployee(selected);

                ViewPrincipalApp.fillDepartmentsAndEmployeesTotal();
                ControllerPrincipal.getInstance().getViewPrincipalApp().fillEmployeesTotalLabel();

            }
            view.clearSelectionTableView();
            view.clearFields();

        }else{
            view.clearFields();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Delete Error",null,"You have to select an employee first !!!");
        }

    }

    /**
     * Method called when user click on update button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will <i>update</i> an existent employee and add a changes to the tableView.<br>
     * When some issues occurred an <i>alert</i> box is shown to inform user.
     * */
    private void answerUpdateEmployee() {

        Employee selected = view.getSelectedItem();
        if (selected != null) {

            counter.incrementAndGet();
            if (counter.get() == PrincipalViewUtil.ONE){

                AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to update this employee ?");

                if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
                    String[] arrivalTime = selected.getArrivalTime().split(":");
                    String[] departureTime = selected.getDepartureTime().split(":");
                    view.setNameTextField(selected.getName());
                    view.setSurnameTextField(selected.getSurname());
                    view.setDeptComboBox(selected.getDept());
                    view.setStatusComboBox(selected.getStatus());

                    view.setArrivalHour(Integer.parseInt(arrivalTime[0]));
                    view.setArrivalMinute(Integer.parseInt(arrivalTime[1]));
                    view.setDepartureHour(Integer.parseInt(departureTime[0]));
                    view.setDepartureMinute(Integer.parseInt(departureTime[1]));


                    view.setDisableTableView(true);
                    view.setDisableButtonsExceptUpdateButton(true);

                    System.out.println("Update Employee");
                }else{
                    counter.set(PrincipalViewUtil.ZERO);
                    view.clearSelectionTableView();
                }


            }else{
                if (counter.get() == PrincipalViewUtil.TWO){

                    if (sameValueWithTextFields(selected)){
                        System.out.println("Same Value");
                        view.clearFields();
                    }else{


                        String deteleString = "Delete " + "; " + selected.getID() + " : " + selected.getName() + " " + selected.getSurname();

                        fillEmployee(selected);
                        System.out.println("New ?= " + selected);

                        saveUpdate(selected);

                        view.sendDeleteUuidToPointingApplication(deteleString);


                        System.out.println("Different Value");
                        view.clearFields();
                    }
                    view.takePrincipalEmployeeRequest("Employee");
                    view.setDisableTableView(false);
                    view.setDisableButtonsExceptUpdateButton(false);
                    view.clearSelectionTableView();
                    counter.set(PrincipalViewUtil.ZERO);
                }
            }


        }else{
            view.clearFields();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Update Issue", null,"You have to select an employee first !!!");
        }

    }

    /**
     * Method called when user click on show detail button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will display all information about an employee.<br>
     * When some issues occurred an <i>alert</i> box is shown to inform user.
     * */
    private void answerShowEmployeeDetail() {
        Employee employee = view.getSelectedItem();



        if (employee != null){

            HireInfoModel hireInfoModel = findHireInformationByEmployeeUuid(employee.getID());

            PrincipalViewUtil.initEmployeeDetailView();
            PrincipalViewUtil.showEmployeeDetailView(new Stage());
            PrincipalViewUtil.fillTextsField(employee);

            if (hireInfoModel != null){
                PrincipalViewUtil.fillHireTextsField(hireInfoModel);
            }

            System.out.println("Show Employee Details By ControllerEmployee");
            view.setEmployeeDetailButtonDisable(true);
            view.clearSelectionTableView();

        }else{
            AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Detail Issue",null,"You have to select an employee first !!!");
        }

    }

    /**
     * Find a specific employee hire information.
     * @param uuid : UUID
     * @return list : ArrayList
     * */
    private HireInfoModel findHireInformationByEmployeeUuid(UUID uuid){

        ArrayList<HireInfoModel> list = DataUtil.deserialize(DataUtil.HIRE_INFO_PATH);

        ArrayList<HireInfoModel> currentList = new ArrayList<>();

        if (list != null && !list.isEmpty()){
            for (HireInfoModel hireInfoModel : list){
                if (Objects.equals(uuid,hireInfoModel.getEmployeeId())){
                    currentList.add(hireInfoModel);
                }
            }
        }
        if (!currentList.isEmpty()){
            return currentList.getLast();
        }
        return null;

    }

    /**
     * Method called when user click on show employee pointing button in <i>ViewPrincipalEmployee</i><br>
     * interface. This method will display all pointing (<i>Check In/Out</i>) related to an employee.<br>
     * When some issues occurred an <i>alert</i> box is shown to inform user.
     * */
    private void answerShowEmployeePointing() {

        Employee selected = view.getSelectedItem();
        if (selected != null) {
            ViewCheckInOut viewCheckInOut = new ViewCheckInOut();
            viewCheckInOut.setControllerPrincipal(ControllerPrincipal.getInstance());
            viewCheckInOut.initializeFilterByEmployeeUUID();
            viewCheckInOut.filteredByEmployeeUUID(selected.getID());
            view.clearSelectionTableView();
        }else{
            AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Pointing Issue",null,"You have to select an employee first !!!");
        }

    }

    /**
     * Method used to <i>serialize</i> a new employee in a file.
     * @param employee : Employee
     **/
    private void saveEmployee(Employee employee){
        DataUtil.loadAndSaveData(employee,DataUtil.EMPLOYEE_PATH);
    }

    /**
     * Deletes the specified employee from the list and updates the serialized data.
     *
     * @param employee the employee to delete
     */
    private void deleteEmployee(Employee employee){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (list != null && !list.isEmpty()){

            list.remove(employee);
            ArrayList<Employee> listToSerialize = new ArrayList<>(list);

            ArrayList<String> listToSend = new ArrayList<>();

            String employeeUuid = "Delete " + "; " + employee.getID() + " : " + employee.getName() + " " + employee.getSurname();

            listToSend.add(employeeUuid);

            DataUtil.serialize(listToSerialize,DataUtil.EMPLOYEE_PATH);
            view.sendUpdateToPointingApplication(listToSend);

        }
        DataUtil.loadAndSaveData(employee, DataUtil.DELETE_EMPLOYEE);

    }

    /**
     * Save the specified employee delete from the employee list and updates the serialized data.
     *
     * @param employee the employee deleted
     */
    private void saveDeleteEmployee(Employee employee){
        DataUtil.loadAndSaveData(employee, DataUtil.COMPANY_DELETE_EMPLOYEE);
    }


    /**
     * Compares the values of the given employee with the data currently entered the input fields.
     *
     * @param employee The employee whose data is to be compared with the input fields.
     * @return {@code true} if the employee's data matches the input fields, {@code false} otherwise.
     */
    private boolean sameValueWithTextFields(Employee employee){

        String arrivalTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
        String departureTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());


        return  employee.getName().equals(view.getNameFromTextField()) &&
                employee.getSurname().equals(view.getSurnameFromTextField()) &&
                employee.getDept().equals(view.getDeptFromComboBox()) &&
                (view.getStatusFromComboBox() != null && employee.getStatus() != null && employee.getStatus().equals(view.getStatusFromComboBox())) &&
                employee.getArrivalTime().equals(arrivalTime) &&
                employee.getDepartureTime().equals(departureTime);
    }

    /**
     * Fills the provided employee object with data from the input fields.
     *
     * @param employee The employee to be populated with values from the input fields.
     */
    private void fillEmployee(Employee employee){

        String arrivalTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
        String departureTime = PrincipalViewUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());

        employee.setName(view.getNameFromTextField());
        employee.setSurname(view.getSurnameFromTextField());
        employee.setDept(view.getDeptFromComboBox());
        employee.setStatus(view.getStatusFromComboBox());
        employee.setArrivalTime(arrivalTime);
        employee.setDepartureTime(departureTime);
    }

    /**
     * Updates the provided employee in the serialized employee list and sends the updated employee to the pointing application.
     *
     * @param employee The employee to be updated in the list and synchronized with the pointing application.
     */
    private void saveUpdate(Employee employee){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        ArrayList<Employee> listToSerialize = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            for (Employee emp : list) {
                if (employee.getID().equals(emp.getID())) {
                    listToSerialize.add(employee);
                    view.sendUpdateEmployeeToPointingApplication(employee);

                }else{
                    listToSerialize.add(emp);
                }

            }

            DataUtil.serialize(listToSerialize, DataUtil.EMPLOYEE_PATH);

        }
    }


    /**
     * Filters the employee table based on the search input in the search field.
     * <p>
     * Updates the displayed employees in the table as the user types in the search field.
     * </p>
     */
    public void handleFilterEmployee() {
        ViewPrincipalEmployee.filteredData = new FilteredList<>(ViewPrincipalEmployee.masterData, p -> true);

        view.getSearchField().textProperty().addListener((observable, oldValue, newValue) -> {
            ViewPrincipalEmployee.filteredData.setPredicate(emp -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();


                return emp.getName().toLowerCase().contains(lowerCaseFilter) ||
                        emp.getSurname().toLowerCase().contains(lowerCaseFilter);
            });
        });

        view.setFilteredListToTableView(ViewPrincipalEmployee.filteredData);
    }


    /**
     * Filters the employees based on the department name and displays the results in the table view.
     *
     * @param name the department name to filter by
     */
    public void filterEmployeeByDepartment(String name) {

        ObservableList<Employee> observableList = FXCollections.observableArrayList();
        ArrayList<Employee> listEmployee = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        if (listEmployee != null && !listEmployee.isEmpty()) {
            for (Employee employee : listEmployee) {
                if (name.equals(employee.getDept())) {
                    observableList.add(employee);
                }
            }
        }

        view.fillTotalEmployeesLabel("Total Employees In " + name + " : ");
        view.fillTotalEmployeesNumberLabel(String.valueOf(observableList.size()));

        view.setObservableListToTableView(observableList);
        view.showFilterEmployeeTableView();

    }
}
