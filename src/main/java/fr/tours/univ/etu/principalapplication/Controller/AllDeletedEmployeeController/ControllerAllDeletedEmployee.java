package fr.tours.univ.etu.principalapplication.Controller.AllDeletedEmployeeController;

import fr.tours.univ.etu.principalapplication.Controller.DataCenter.DataUtil.DataUtil;
import fr.tours.univ.etu.principalapplication.Model.Archives.DeletedEmployees;
import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.AllDeletedEmployeeView.ViewAllDeletedEmployee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

import java.util.ArrayList;
import java.util.Objects;

public class ControllerAllDeletedEmployee {
    private String request ;
    private ViewAllDeletedEmployee viewAllDeletedEmployee;
    public static final ObservableList<DeletedEmployees> observableList = FXCollections.observableArrayList();
    public static FilteredList<DeletedEmployees> filteredList ;
    public void setViewAllDeletedEmployee(ViewAllDeletedEmployee newViewAllDeletedEmployee){
        viewAllDeletedEmployee = newViewAllDeletedEmployee;
    }
    private static ControllerAllDeletedEmployee instance ;
    private ControllerAllDeletedEmployee(){

    }
    public static ControllerAllDeletedEmployee getInstance(){
        if(instance == null){
            instance = new ControllerAllDeletedEmployee();
        }
        return instance;
    }
    public void takeAllDeletedEmployeeRequest(String request){
        this.request = request;
        manageRequest();
    }

    private void manageRequest() {
        if(Objects.equals(request, "Close")){
            PrincipalViewUtil.stageDeletedEmployee.close();
        }


    }

    public void loadAllDeletedEmp() {
        ArrayList<Employee> listDeletedEmp = DataUtil.deserialize(DataUtil.COMPANY_DELETE_EMPLOYEE);
        if(listDeletedEmp != null && !listDeletedEmp.isEmpty()){
            for(Employee emp : listDeletedEmp){
                DeletedEmployees deletedEmployees = new DeletedEmployees(emp);
                observableList.add(deletedEmployees);
            }
            viewAllDeletedEmployee.getTableViewDeletedEmployee().setItems(observableList);
        }

    }

    public void filterAllDeletedEmployee() {
        FilteredList<DeletedEmployees> filteredList = new FilteredList<>(viewAllDeletedEmployee.getTableViewDeletedEmployee().getItems());
        viewAllDeletedEmployee.getFilter().textProperty().addListener((observable , oldValue , newValue)->{
            filteredList.setPredicate(deletedEmployees -> {
                if(newValue == null || newValue.isEmpty())
                    return true;
                String lowerCaseFilter = newValue.toLowerCase();

                if (deletedEmployees.getNameEmp().toLowerCase().contains(lowerCaseFilter)){
                    return true;
                }else if (deletedEmployees.getSurnameEmp().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }else if (deletedEmployees.getDepartment().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }else{
                    return deletedEmployees.getStatus() != null && deletedEmployees.getStatus().toString().toLowerCase().contains(lowerCaseFilter);
                }


            });
            SortedList<DeletedEmployees> sortedList = new SortedList<>(filteredList);
                  sortedList.comparatorProperty().bind(viewAllDeletedEmployee.getTableViewDeletedEmployee().comparatorProperty());
                  viewAllDeletedEmployee.getTableViewDeletedEmployee().setItems(sortedList);

        } );


    }
}

