package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Status.Status;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class Employee implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private UUID empID;

    private String empDept;
    private String empName;
    private String empSurname;


    private String arrivalTime;
    private String departureTime;

    private Status status;

    public Employee(){
        empID = UUID.randomUUID();

        empDept ="";
        empName ="";
        empSurname ="";
        status=Status.SimpleEMP;
        arrivalTime = "08:15";
        departureTime = "18:15";

    }

    public Employee(String paramDept, String paramName, String paramSurname, Status paramType, String paramArrivalTime, String paramDepartureTime){
            empID = UUID.randomUUID();
            empDept =paramDept;
            empName =paramName;
            empSurname =paramSurname;
            status=paramType;

            arrivalTime = paramArrivalTime;

            departureTime = paramDepartureTime;
    }
    public UUID getID(){
        return empID;
    }
    public String getDept(){return empDept;}
    public String getName(){return empName;}

    public String getSurname() {
        return empSurname;
    }
    public void setID(UUID paramID){
        empID =paramID;
    }
    public void setDept(String paramDept) {
        empDept = paramDept;
    }
    public void setName(String paramName){
        empName =paramName;
    }
    public void setSurname(String paramSurname){
        empSurname =paramSurname;
    }
    public void setStatus(Status paramStatus){
        status=paramStatus;
    }

    @Override
    public String toString(){
        return empID + ", " + empName + ", " + empSurname + ", " + empDept + ", " + status + ", " + arrivalTime + ", " + departureTime;
    }

    @Override
    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;

        Employee emp = (Employee)object;

        return empID.equals(emp.empID) && empName.equals(emp.empName) && empSurname.equals(emp.empSurname) &&
                empDept.equals(emp.empDept) && status.equals(emp.status) && arrivalTime.equals(emp.arrivalTime) &&
                departureTime.equals(emp.departureTime);
    }

    public Status getStatus() {
        return status;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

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
