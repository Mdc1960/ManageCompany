package fr.tours.univ.etu.principalapplication.Model.Archives;

import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.Model.Status.Status;

import java.util.Objects;
import java.util.UUID;

/**
 * DeletedEmployees class representing a model for deleted employees.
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
public class DeletedEmployees {

    /**
     * Employee UUID.
     * */
    private UUID employeeID;

    /**
     * Employee name.
     * */
    private String nameEmp;

    /**
     * Employee surname.
     * */
    private String surnameEmp;

    /**
     * Employee department.
     * */
    private String department;

    /**
     * Employee status.
     * */
    private Status status;

    /**
     * Comfort constructor.
     * @param employee : Employee
     * */
    public DeletedEmployees(Employee employee){
        employeeID = employee.getID();
        nameEmp = employee.getName();
        surnameEmp = employee.getSurname();
        department = employee.getDept();
        status = employee.getStatus();
    }

    /**
     * Getters and setters.
     * @return <code>employeeID</code> : UUID
     * */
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

    /**
     * Transform an instance of <i><b>DeletedEmployees</b></i> into a string.
     * @return {@code DeletedEmployees.toString()} : String
     * */
    @Override
    public String toString(){
        return employeeID + ", "+ nameEmp + ", " + surnameEmp + ", " + department + ", " + status + "\n";
    }

    /**
     * Compare two instances of <i><b>DeletedEmployees</b></i>.
     * @param object : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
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
