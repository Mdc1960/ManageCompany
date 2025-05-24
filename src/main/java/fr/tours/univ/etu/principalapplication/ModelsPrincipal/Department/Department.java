package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Department;


import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Employee.Employee;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;


public class Department implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private int deptIdentifier;
    private String deptName;
    private ArrayList<Employee> employeeList = new ArrayList<>();
    private String nameResponsible;


    public Department(String paramName, int paramID, String nameRes){
        deptName = paramName;
        deptIdentifier = paramID;
        nameResponsible= nameRes;
    }

    public ArrayList<Employee> getEmployeeList(){
        return employeeList;
    }



    public String getNameRes() {
        return nameResponsible;
    }

    public void setNameRes(String nameResponsible) {
        this.nameResponsible = nameResponsible;
    }

    public String getName(){
        return deptName;
    }

    public int getIdentifier(){
        return deptIdentifier;
    }

    public void setIdentifier(int paramID) {
        deptIdentifier = paramID;
    }

    public void setName(String paramName){
        deptName = paramName;
    }

    public void addEmp(Employee paramEmp){
        employeeList.add(paramEmp);
    }

    public void removeEmp(Employee paramEmp){
        int indexToRemove = employeeList.indexOf(paramEmp);
        if(indexToRemove != (-1)){
            employeeList.remove(indexToRemove);
        }
    }

    @Override
    public String toString(){
        return deptIdentifier + ", " + deptName + ", " + nameResponsible + "\n";
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Department department = (Department) obj;

        return deptIdentifier == department.deptIdentifier && deptName.equals(department.deptName);
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(deptIdentifier) + deptName.hashCode();
    }

    /**
     * methods for converting attributes
     * */
    public IntegerProperty deptIdentifierProperty() {
        return new SimpleIntegerProperty(deptIdentifier);
    }

    public StringProperty deptNameProperty() {
        return new SimpleStringProperty(deptName);
    }

    public StringProperty nameResponsibleProperty() {
        return new SimpleStringProperty(nameResponsible);
    }
}
