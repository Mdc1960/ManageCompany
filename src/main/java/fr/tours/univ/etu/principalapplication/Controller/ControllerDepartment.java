package fr.tours.univ.etu.principalapplication.Controller;

import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import fr.tours.univ.etu.principalapplication.View.ViewDepartment;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalApp;
import fr.tours.univ.etu.principalapplication.View.ViewPrincipalEmployee;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class ControllerDepartment {

    private ViewDepartment viewDepartment;

    private String departmentRequest;

    private static ControllerDepartment instance;

    private static final String ADD_DEPARTMENT = "Add Department";
    private static final String DELETE_DEPARTMENT = "Delete Department";
    private static final String UPDATE_DEPARTMENT = "Update Department";
    private static final String SHOW_EMPLOYEE_LIST_IN_DEPARTMENT = "Show Employee List";

    /**
     * Attribute used to determine number of click update button.
     * */
    private final AtomicInteger counter = new AtomicInteger(PrincipalViewUtil.ZERO);


    private ControllerDepartment() {}

    public static ControllerDepartment getInstance() {
        if (instance == null) {
            instance = new ControllerDepartment();
        }
        return instance;
    }

    public void setViewDepartment(ViewDepartment viewDepartment) {
        this.viewDepartment = viewDepartment;
    }

    private void setDepartmentRequest(String departmentRequest) {
        this.departmentRequest = departmentRequest;
    }

    public void takeDepartmentRequest(String departmentRequest) {
        setDepartmentRequest(departmentRequest);
        manageDepartmentRequest();
    }

    private void manageDepartmentRequest() {
        switch(departmentRequest){
            case ADD_DEPARTMENT:
                try{
                    answerAddDepartment();
                }catch(PrincipalException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Department ID Error",null,e.getMessage());
                }

                System.out.println("Add Department");
                break;
            case UPDATE_DEPARTMENT:
                try{
                    answerUpdateDepartment();
                }catch(PrincipalException e){
                    AlertMessage.setAlert(Alert.AlertType.ERROR,"Department Update ID Error",null,e.getMessage());
                    viewDepartment.clearTextFields();
                    viewDepartment.clearSelectionTableView();
                    viewDepartment.setDisableTableView(false);
                    viewDepartment.setDisableButtonsExceptUpdateButton(false);
                    counter.set(PrincipalViewUtil.ZERO);
                }

                System.out.println("Update Department");
                break;
            case DELETE_DEPARTMENT:
                answerDeleteDepartment();
                System.out.println("Delete Department");
                break;
            case SHOW_EMPLOYEE_LIST_IN_DEPARTMENT:
                answerShowEmployeeListInDepartment();
                System.out.println("Show Employee List");
                break;
            default:
                break;
        }
    }

    private void answerAddDepartment() {
        String idText = viewDepartment.getDepartmentId();
        String name = viewDepartment.getDepartmentName();
        String responsible = viewDepartment.getDepartmentResponsible();

        if (!idText.isEmpty() && !name.isEmpty()) {
            try {
                int deptId = Integer.parseInt(idText);
                boolean idExists = ViewDepartment.departmentList.stream()
                        .anyMatch(dept -> dept.getIdentifier() == deptId || dept.getName().equals(name));
                if (idExists) {
                    AlertMessage.showError("This department id or name is already used.");
                    return;
                }
                if (deptId == PrincipalViewUtil.ZERO) {
                    throw new PrincipalException("Error, department ID cannot be zero.",new IllegalArgumentException());
                }
                Department department = new Department(name, deptId, responsible);
                ViewDepartment.departmentList.add(department);

                DataUtil.loadAndSaveData(department,DataUtil.DEPARTMENT_PATH);

                ViewPrincipalApp.fillDepartmentsAndEmployeesTotal();
                ControllerPrincipal.getInstance().getViewPrincipalApp().fillDepartmentsTotalLabel();

                viewDepartment.takeIssueRequest(new TypeIssue(PrincipalViewUtil.TWO),department);

                viewDepartment.clearTextFields();
                viewDepartment.clearSelectionTableView();

            } catch (NumberFormatException ex) {
                AlertMessage.showError("Id should be an integer");
                viewDepartment.clearSelectionTableView();
            }
        } else {
            AlertMessage.showError("Please, department Id and Name are required.");
            viewDepartment.clearSelectionTableView();
        }
    }


    private void answerDeleteDepartment() {

        Department selected = viewDepartment.getSelectedDepartment();

        if (selected != null) {

            AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to delete this department ?");

            if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){
                ViewDepartment.departmentList.remove(selected);

                deleteDepartment(selected);
                updateEmployeesInDeletedDepartment(selected);
                ViewPrincipalApp.fillDepartmentsAndEmployeesTotal();
                ControllerPrincipal.getInstance().getViewPrincipalApp().fillDepartmentsTotalLabel();
            }

            viewDepartment.clearTextFields();
            viewDepartment.clearSelectionTableView();
        } else {
            viewDepartment.clearSelectionTableView();
            AlertMessage.showError("Please, choose the department to delete.");
        }

    }

    private void deleteDepartment(Department selected) {
        ArrayList<Department> list = DataUtil.deserialize(DataUtil.DEPARTMENT_PATH);
        if (list != null && !list.isEmpty()) {
            list.remove(selected);
        }
        DataUtil.serialize(list, DataUtil.DEPARTMENT_PATH);
    }

    private void updateEmployeesInDeletedDepartment(Department department){
        ArrayList<Employee> employees = DataUtil.deserialize(DataUtil.EMPLOYEE_PATH);

        if (employees != null && !employees.isEmpty()) {
            employees.forEach(employee -> {
                if (employee.getDept().equals(department.getName())) {
                    employee.setDept("");
                    ControllerPrincipal.getInstance().takeIssueRequest(new TypeIssue(PrincipalViewUtil.ONE),employee);
                }
            });
        }
        DataUtil.serialize(employees, DataUtil.EMPLOYEE_PATH);

        for (Employee employee : ViewPrincipalEmployee.masterData) {
            if (employee.getDept().equals(department.getName())) {
                employee.setDept("");
            }
        }

    }

    private void answerUpdateDepartment() {

        Department selected = viewDepartment.getSelectedDepartment();
        if (selected != null) {

            counter.incrementAndGet();

            if (counter.get() == PrincipalViewUtil.ONE) {
                AlertMessage.setAlert(Alert.AlertType.CONFIRMATION,"Make Your Choice",null,"Are you sure you want to update this department ?");

                if (AlertMessage.option.isPresent() && AlertMessage.option.get() == ButtonType.OK){

                    viewDepartment.setDisableTableView(true);
                    viewDepartment.setDisableButtonsExceptUpdateButton(true);

                }else{
                    counter.set(PrincipalViewUtil.ZERO);
                    viewDepartment.clearTextFields();
                    viewDepartment.clearSelectionTableView();
                }
            }else{
                if (counter.get() == PrincipalViewUtil.TWO) {
                    if (sameValueWithTextFields(selected)){
                        System.out.println("Same Value");
                        viewDepartment.clearTextFields();
                    }else{

                        String newName = viewDepartment.getDepartmentName();
                        String newIdText = viewDepartment.getDepartmentId();
                        String newResp = viewDepartment.getDepartmentResponsible();
                        int newId;

                        if (!newIdText.equals(String.valueOf(selected.getIdentifier()))) {
                            try {
                                newId = Integer.parseInt(newIdText);
                                boolean idExists = ViewDepartment.departmentList.stream()
                                        .anyMatch(dept -> dept.getIdentifier() == newId && dept != selected);
                                if (idExists) {
                                    AlertMessage.showError("This id is already used..");
                                    return;
                                }

                                if (newId == PrincipalViewUtil.ZERO) {
                                    throw new PrincipalException("Error, department ID cannot be updated to zero.",new IllegalArgumentException());
                                }

                                deleteDepartment(selected);

                                selected.setName(newName);
                                selected.setIdentifier(newId);
                                selected.setNameRes(newResp);
                                viewDepartment.displayRefresh();
                                viewDepartment.clearTextFields();

                            } catch (NumberFormatException ex) {
                                AlertMessage.showError("DepartmentId must be a valid number.");
                            }
                        }else{
                            deleteDepartment(selected);

                            newId = selected.getIdentifier();
                            selected.setName(newName);
                            selected.setIdentifier(newId);
                            selected.setNameRes(newResp);
                            viewDepartment.displayRefresh();
                            viewDepartment.clearTextFields();
                        }

                        DataUtil.loadAndSaveData(selected,DataUtil.DEPARTMENT_PATH);
                    }
                    viewDepartment.displayRefresh();
                    viewDepartment.clearTextFields();
                    viewDepartment.clearSelectionTableView();
                    viewDepartment.setDisableTableView(false);
                    viewDepartment.setDisableButtonsExceptUpdateButton(false);
                    counter.set(PrincipalViewUtil.ZERO);
                }
            }

        } else {
            AlertMessage.showError("Please, choose the department to modify.");
        }
    }

    private boolean sameValueWithTextFields(Department selected) {
        return String.valueOf(selected.getIdentifier()).equals(viewDepartment.getDepartmentId()) &&
                selected.getName().equals(viewDepartment.getDepartmentName()) &&
                (selected.getNameRes() != null && viewDepartment.getDepartmentResponsible() != null &&
                        selected.getNameRes().equals(viewDepartment.getDepartmentResponsible()));
    }

    private void answerShowEmployeeListInDepartment() {
        Department selected = viewDepartment.getSelectedDepartment();
        if (selected == null) {
            AlertMessage.showError("Please select a department.");
            viewDepartment.clearSelectionTableView();

        } else {
            viewDepartment.showEmployees(selected);
            viewDepartment.clearSelectionTableView();

        }
        viewDepartment.clearTextFields();
    }

    public void filter(){
        viewDepartment.getField().textProperty().addListener((obs, oldVal, newVal) -> {
            ViewDepartment.filteredList.setPredicate(dept -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return String.valueOf(dept.getIdentifier()).contains(lower)
                        || dept.getName().toLowerCase().contains(lower)
                        || dept.getNameRes().toLowerCase().contains(lower);
            });
            viewDepartment.setFilteredList(ViewDepartment.filteredList);
        });
    }
}