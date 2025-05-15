package fr.tours.univ.etu.principalapplication.ControllerPrincipal;


import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewCheckInOutVersionOne;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewPrincipalEmployee;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class ControllerEmployee {

    private Employee employee;
    private ViewPrincipalEmployee view;

    private String employeeRequest;

    private final AtomicInteger counter = new AtomicInteger(PrincipalUtil.ZERO);

    private ControllerEmployee() {}

    private static ControllerEmployee instance;

    public static ControllerEmployee getInstance() {
        if (instance == null) {
            instance = new ControllerEmployee();
        }
        return instance;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
    public void setView(ViewPrincipalEmployee view) {
        this.view = view;
    }

    private void setEmployeeRequest(String employeeRequest) {
        this.employeeRequest = employeeRequest;
    }

    public void takeEmployeeRequest(String employeeRequest) {
        setEmployeeRequest(employeeRequest);
        manageEmployeeRequest();
    }

    private void manageEmployeeRequest() {
        switch(employeeRequest){
            case "Add Employee Button":
                answerAddEmployee();
                System.out.println("Add Employee Button");
                break;
            case "Delete Employee Button":
                answerDeleteEmployee();
                System.out.println("Delete Employee Button");
                break;
            case "Update Employee Button":
                answerUpdateEmployee();
                System.out.println("Update Employee Button");
                break;
            case "Show Pointing Button":
                answerShowEmployeePointing();
                System.out.println("Show Pointing Button");
                break;
            case "Employee Detail Button":
                answerShowEmployeeDetail();
                System.out.println("Employee Detail Button");
                break;
            default:
                break;
        }
    }

    private void answerAddEmployee() {

        if (!view.getNameFromTextField().isEmpty() && !view.getSurnameFromTextField().isEmpty()) {

            if (PrincipalUtil.isWorkingTimeValid(view.getArrivalHour(),view.getDepartureHour())){

                String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
                String departureTime = PrincipalUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());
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

                String employeeUuid = newEmp.getID() + " : " + newEmp.getName() + " " + newEmp.getSurname();

                view.sendNewEmployeeToPointing(employeeUuid);
                view.takeIssueRequest(new TypeIssue(1),newEmp);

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

    private void answerDeleteEmployee() {

        Employee selected = view.getSelectedItem();

        if (selected != null) {
            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to delete this employee ?");

            if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK) {
                ViewPrincipalEmployee.masterData.remove(selected);
                deleteEmployee(selected);

            }
            view.clearSelectionTableView();
            view.clearFields();

        }else{
            view.clearFields();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Delete Error",null,"You have to select an employee first !!!");
        }

    }

    private void answerUpdateEmployee() {

        Employee selected = view.getSelectedItem();
        if (selected != null) {

            counter.incrementAndGet();
            if (counter.get() == PrincipalUtil.ONE){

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
                    counter.set(PrincipalUtil.ZERO);
                    view.clearSelectionTableView();
                }


            }else{
                if (counter.get() == PrincipalUtil.TWO){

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
                    counter.set(PrincipalUtil.ZERO);
                }
            }


        }else{
            view.clearFields();
            AlertMessage.setAlert(Alert.AlertType.ERROR,"Update Issue", null,"You have to select an employee first !!!");
        }

    }

    private void answerShowEmployeeDetail() {
        Employee employee = view.getSelectedItem();

        if (employee != null){
            PrincipalUtil.initEmployeeDetailView();
            PrincipalUtil.showEmployeeDetailView(new Stage());
            PrincipalUtil.fillTextsField(employee);
            System.out.println("Show Employee Details By ControllerEmployee");
            view.setEmployeeDetailButtonDisable(true);
            view.clearSelectionTableView();

        }else{
            AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Detail Issue",null,"You have to select an employee first !!!");
        }

    }

    private void answerShowEmployeePointing() {

        Employee selected = view.getSelectedItem();
        if (selected != null) {
            ViewCheckInOutVersionOne viewCheckInOutVersionOne = new ViewCheckInOutVersionOne();
            viewCheckInOutVersionOne.setControllerPrincipal(ControllerPrincipal.getInstance());
            viewCheckInOutVersionOne.initializeFilterByEmployeeUUID();
            viewCheckInOutVersionOne.filteredByEmployeeUUID(selected.getID());
            view.clearSelectionTableView();
        }else{
            AlertMessage.setAlert(Alert.AlertType.WARNING,"Employee Pointing Issue",null,"You have to select an employee first !!!");
        }

    }


    private void saveEmployee(Employee employee){
        DataUtil.loadAndSaveData(employee,DataUtil.EMPLOYEE_PATH);
    }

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


    private boolean sameValueWithTextFields(Employee employee){

        String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
        String departureTime = PrincipalUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());

        return  employee.getName().equals(view.getNameFromTextField()) &&
                employee.getSurname().equals(view.getSurnameFromTextField()) &&
                employee.getDept().equals(view.getDeptFromComboBox()) &&
                (view.getStatusFromComboBox() != null && employee.getStatus().equals(view.getStatusFromComboBox())) &&
                employee.getArrivalTime().equals(arrivalTime) &&
                employee.getDepartureTime().equals(departureTime);
    }

    private void fillEmployee(Employee employee){

        String arrivalTime = PrincipalUtil.changeIntegersToHourMinute(view.getArrivalHour(),view.getArrivalMinute());
        String departureTime = PrincipalUtil.changeIntegersToHourMinute(view.getDepartureHour(),view.getDepartureMinute());

        employee.setName(view.getNameFromTextField());
        employee.setSurname(view.getSurnameFromTextField());
        employee.setDept(view.getDeptFromComboBox());
        employee.setStatus(view.getStatusFromComboBox());
        employee.setArrivalTime(arrivalTime);
        employee.setDepartureTime(departureTime);
    }

    private void saveUpdate(Employee employee){
        ArrayList<Employee> list = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);
        ArrayList<Employee> listToSerialize = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            for (Employee emp : list) {
                if (employee.getID().equals(emp.getID())) {
                    //emp.setEmployee(employee);
                    listToSerialize.add(employee);
                    view.sendUpdateEmployeeToPointingApplication(employee);

                }else{
                    listToSerialize.add(emp);
                }

            }

            DataUtil.serialize(listToSerialize, DataUtil.EMPLOYEE_PATH);

        }
    }




}
