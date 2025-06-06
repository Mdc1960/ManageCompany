package fr.tours.univ.etu.principalapplication.Model.Archives;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;

import java.util.Objects;
import java.util.UUID;

public class DeletedEmployees {
    private UUID employeeID;
    private String nameEmp;
    private String surnameEmp;
    private String department;
    private Status status;

    public DeletedEmployees(Employee employee){
        employeeID = employee.getID();
        nameEmp = employee.getName();
        surnameEmp = employee.getSurname();
        department = employee.getDept();
        status = employee.getStatus();
    }

    public UUID getEmployeeID() {
        return employeeID;
    }

    public String getNameEmp() {
        return nameEmp;
    }

    public String getSurnameEmp() {
        return surnameEmp;
    }

    public String getDepartment() {
        return department;
    }

    public Status getStatus() {
        return status;
    }

    @Override
    public String toString(){
        return employeeID + ", "+ nameEmp + ", " + surnameEmp + ", " + department + ", " + status + "\n";
    }

    @Override
    public boolean equals(Object object){
        if(this == object)
            return true;
        if(object == null || getClass() != object.getClass())
            return false;
        DeletedEmployees deletedEmployees = (DeletedEmployees) object;
        return Objects.equals(employeeID, deletedEmployees.employeeID) && Objects.equals(nameEmp, deletedEmployees.nameEmp) && Objects.equals(surnameEmp, deletedEmployees.surnameEmp) && Objects.equals(department, deletedEmployees.department) && Objects.equals(status, deletedEmployees.status);
    }






}
