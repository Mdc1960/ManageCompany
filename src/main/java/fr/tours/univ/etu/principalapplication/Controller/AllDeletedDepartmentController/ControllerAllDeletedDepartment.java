package fr.tours.univ.etu.principalapplication.Controller.AllDeletedDepartmentController;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Archives.DeletedEmployees;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.AllDeletedDepartmentView.ViewAllDeletedDepartment;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import java.util.ArrayList;

public class ControllerAllDeletedDepartment {

    private static ControllerAllDeletedDepartment instance;

    private String requestAllDeletedDepartment;

    private ViewAllDeletedDepartment viewAllDeletedDepartment;

    public static final ObservableList<Department> observableList = FXCollections.observableArrayList();

    private ControllerAllDeletedDepartment() {}

    public static ControllerAllDeletedDepartment getInstance() {
        if (instance == null) {
            instance = new ControllerAllDeletedDepartment();
        }
        return instance;
    }


    public void takeAllDeletedDepartmentRequest(String requestAllDeletedDepartment) {
        this.requestAllDeletedDepartment = requestAllDeletedDepartment;
        manageAllDeletedDepartmentRequest();
    }

    private void manageAllDeletedDepartmentRequest() {
        if (requestAllDeletedDepartment.equals("Close")){
            PrincipalViewUtil.stageDeletedDepartment.close();
        }
    }

    public void setViewAllDeletedDepartment(ViewAllDeletedDepartment viewAllDeletedDepartment) {
        this.viewAllDeletedDepartment = viewAllDeletedDepartment;
    }

    public void loadAllDeletedDept() {
        ArrayList<Department> listDeletedDept = DataUtil.deserialize(DataUtil.COMPANY_DELETE_DEPARTMENT);
        if(listDeletedDept != null && !listDeletedDept.isEmpty()){
            observableList.addAll(listDeletedDept);
            viewAllDeletedDepartment.getTableView().setItems(observableList);
        }
    }

    public void filterAllDeletedDept() {
        FilteredList<Department> filteredList = new FilteredList<>(viewAllDeletedDepartment.getTableView().getItems());
        viewAllDeletedDepartment.getFilter().textProperty().addListener((observable , oldValue , newValue)->{
            filteredList.setPredicate(deletedDepartment -> {
                if(newValue == null || newValue.isEmpty())
                    return true;
                String lowerCaseFilter = newValue.toLowerCase();

                if (deletedDepartment.getName().toLowerCase().contains(lowerCaseFilter)){
                    return true;
                }else if (String.valueOf(deletedDepartment.getIdentifier()).toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }else {
                    return (deletedDepartment.getNameRes().toLowerCase().contains(lowerCaseFilter));
                }
            });
            SortedList<Department> sortedList = new SortedList<>(filteredList);
            sortedList.comparatorProperty().bind(viewAllDeletedDepartment.getTableView().comparatorProperty());
            viewAllDeletedDepartment.getTableView().setItems(sortedList);

        });
    }
}
