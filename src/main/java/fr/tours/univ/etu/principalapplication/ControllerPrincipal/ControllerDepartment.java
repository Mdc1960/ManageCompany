package fr.tours.univ.etu.principalapplication.ControllerPrincipal;

import fr.tours.univ.etu.principalapplication.AlertMessage.AlertMessage;
import fr.tours.univ.etu.principalapplication.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Issues.TypeIssue;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Department.Department;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;
import fr.tours.univ.etu.principalapplication.ViewPrincipal.ViewDepartment;

public class ControllerDepartment {

    private ViewDepartment viewDepartment;

    private String departmentRequest;

    private static ControllerDepartment instance;

    private static final String ADD_DEPARTMENT = "Add Department";
    private static final String DELETE_DEPARTMENT = "Delete Department";
    private static final String UPDATE_DEPARTMENT = "Update Department";
    private static final String SHOW_EMPLOYEE_LIST_IN_DEPARTMENT = "Show Employee List";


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
                answerAddDepartment();
                System.out.println("Add Department");
                break;
            case UPDATE_DEPARTMENT:
                answerUpdateDepartment();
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
                        .anyMatch(dept -> dept.getIdentifier() == deptId);
                if (idExists) {
                    AlertMessage.showError("This id is already used.");
                    return;
                }
                Department department = new Department(name, deptId, responsible);
                ViewDepartment.departmentList.add(department);

                DataUtil.loadAndSaveData(department,DataUtil.DEPARTMENT_PATH);

                viewDepartment.takeIssueRequest(new TypeIssue(PrincipalUtil.TWO),department);

                viewDepartment.clearTextFields();

            } catch (NumberFormatException ex) {
                AlertMessage.showError("Id should be an integer");
            }
        } else {
            AlertMessage.showError("Please, all fields required.");

        }
    }


    private void answerDeleteDepartment() {

        Department selected = viewDepartment.getSelectedDepartment();

        if (selected != null) {
            ViewDepartment.departmentList.remove(selected);
            viewDepartment.clearTextFields();
        } else {
            AlertMessage.showError("Please, choose the department to delete.");
        }

    }

    private void answerUpdateDepartment() {

        Department selected = viewDepartment.getSelectedDepartment();
        if (selected != null) {
            String newName = viewDepartment.getDepartmentName();
            String newIdText = viewDepartment.getDepartmentId();
            String newResp = viewDepartment.getDepartmentResponsible();
            try {
                int newId = Integer.parseInt(newIdText);
                boolean idExists = ViewDepartment.departmentList.stream()
                        .anyMatch(dept -> dept.getIdentifier() == newId && dept != selected);
                if (idExists) {
                    AlertMessage.showError("This id is already used..");
                    return;
                }

                selected.setName(newName);
                selected.setIdentifier(newId);
                selected.setNameRes(newResp);
                viewDepartment.displayRefresh();
                viewDepartment.clearTextFields();
            } catch (NumberFormatException ex) {
                AlertMessage.showError("Id must to be a valid number.");
            }
        } else {
            AlertMessage.showError("Please, choose the department to modify.");
        }
    }

    private void answerShowEmployeeListInDepartment() {
        Department selected = viewDepartment.getSelectedDepartment();
        if (selected == null) {
            AlertMessage.showError("Please select a department.");
        } else {
            viewDepartment.showEmployees(selected);
        }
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
        });
    }
}