package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept;


import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company.Company;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;

import java.util.ArrayList;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;
import java.util.UUID;


public class Department {
    private int DeptIdentifier;
    private String DeptName;
    private ArrayList<Employee> EmployeeList = new ArrayList<>();


    public Department(String ParamName, int ParamID){
        DeptName = ParamName;
        DeptIdentifier = ParamID;
    }

    public String getName(){
        return DeptName;
    }

    public int getIdentifier(){
        return DeptIdentifier;
    }

    public void setIdentifier(int ParamID) {
        DeptIdentifier = ParamID;
    }

    public void setName(String ParamName){
        DeptName = ParamName;
    }

    public void addEmp(Employee ParamEmp){
        EmployeeList.add(ParamEmp);
    }

    public void removeEmp(Employee ParamEmp){
        int IndexToRemove = EmployeeList.indexOf(ParamEmp);
        if(IndexToRemove != (-1)){
            EmployeeList.remove(IndexToRemove);
        }
    }

    /**
     * methods for converting attributes
     * */
    public IntegerProperty deptIdentifierProperty() {
        return new SimpleIntegerProperty(DeptIdentifier);
    }

    public StringProperty deptNameProperty() {
        return new SimpleStringProperty(DeptName);
    }
}
