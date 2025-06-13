package fr.tours.univ.etu.principalapplication.Model.Employee;

import fr.tours.univ.etu.principalapplication.Model.Status.Status;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * Employee class representing a model for employee. This class will<br>
 * carry employee information such as UUID, name, Surname...
 *
 * @author : SUPER CODEUR
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class Employee implements Serializable {

    /**
     * Serial UUID.
     * */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Employee UUID.
     * */
    private UUID empID;

    /**
     * Employee department.
     * */
    private String empDept;

    /**
     * Employee name.
     * */
    private String empName;

    /**
     * Employee surname.
     * */
    private String empSurname;

    /**
     * Employee arrival time.
     * */
    private String arrivalTime;

    /**
     * Employee departure time.
     * */
    private String departureTime;

    /**
     * Employee status.
     * */
    private Status status;

    /**
     * Default constructor.
     * */
    public Employee(){
        empID = UUID.randomUUID();

        empDept ="";
        empName ="";
        empSurname ="";
        status = Status.SimpleEMP;
        arrivalTime = "08:15";
        departureTime = "18:15";

    }


    /**
     * Comfort constructor.
     * @param paramDept : String
     * @param paramName : String
     * @param paramSurname : String
     * @param paramType : Status
     * @param paramArrivalTime : String
     * @param paramDepartureTime : String
     * */
    public Employee(String paramDept, String paramName, String paramSurname, Status paramType, String paramArrivalTime, String paramDepartureTime){
            empID = UUID.randomUUID();
            empDept =paramDept;
            empName =paramName;
            empSurname =paramSurname;
            status=paramType;

            arrivalTime = paramArrivalTime;

            departureTime = paramDepartureTime;
    }

    /**
     * Getter for employee UUID.
     * @return {@code empID} : UUID
     * */
    public UUID getID(){
        return empID;
    }

    /**
     * Getter for empDept.
     * @return {@code empDept} : String
     * */
    public String getDept(){return empDept;}

    /**
     * Getter for empName.
     * @return {@code empName} : String
     * */
    public String getName(){return empName;}

    /**
     * Getter for empSurname.
     * @return {@code empSurname} : String
     * */
    public String getSurname() {
        return empSurname;
    }

    /**
     * Setter for employee UUID.
     * @param paramID : UUID
     * */
    public void setID(UUID paramID){
        empID =paramID;
    }

    /**
     * Setter for empDept.
     * @param paramDept : String
     * */
    public void setDept(String paramDept) {
        empDept = paramDept;
    }

    /**
     * Setter for empName.
     * @param paramName : String
     * */
    public void setName(String paramName){
        empName =paramName;
    }

    /**
     * Setter for empSurname.
     * @param paramSurname : String
     * */
    public void setSurname(String paramSurname){
        empSurname =paramSurname;
    }

    /**
     * Setter for status.
     * @param paramStatus : Status
     * */
    public void setStatus(Status paramStatus){
        status=paramStatus;
    }


    /**
     * Transform an instance of <i><b>Employee</b></i> into a string.
     * @return {@code Employee.toString()} : String
     * */
    @Override
    public String toString(){
        return empID + ", " + empName + ", " + empSurname + ", " + empDept + ", " + status + ", " + arrivalTime + ", " + departureTime;
    }

    /**
     * Compare two instances of <i><b>Employee</b></i>.
     * @param object : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;

        Employee emp = (Employee)object;

        return empID.equals(emp.empID) && empName.equals(emp.empName) && empSurname.equals(emp.empSurname);

    }

    @Override
    public int hashCode(){
        return Objects.hashCode(empID) + empName.hashCode() + empSurname.hashCode();
    }

    /**
     * Getter for status.
     * @return {@code status} : Status
     * */
    public Status getStatus() {
        return status;
    }

    /**
     * Getter for arrivalTime.
     * @return {@code arrivalTime} : String
     * */
    public String getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Getter for departureTime.
     * @return {@code departureTime} : String
     * */
    public String getDepartureTime() {
        return departureTime;
    }

    /**
     * Setter for arrivalTime.
     * @param arrivalTime : String
     * */
    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    /**
     * Setter for departureTime.
     * @param departureTime : String
     * */
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Copy employee into another employee.
     * @param employee : Employee
     * */
    public void setEmployee(Employee employee) {
        this.empID = employee.empID;
        this.empDept = employee.empDept;
        this.empName = employee.empName;
        this.empSurname = employee.empSurname;
        this.status = employee.status;
        this.arrivalTime = employee.arrivalTime;
        this.departureTime = employee.departureTime;
    }
}
