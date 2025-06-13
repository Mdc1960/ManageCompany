package fr.tours.univ.etu.principalapplication.Model.Department;


import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.StringProperty;


/**
 * Represents the business model of a department.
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
public class Department implements Serializable {

    /**
     * Unique ID used for Serializable class version control
     **/
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Unique identifier for the department
     **/
    private int deptIdentifier;

    /**
 * Name of the department
 **/
    private String deptName;

    /**
     * List of employees associated with the department
     **/
    private ArrayList<Employee> employeeList = new ArrayList<>();


    /**
     * Name of the person responsible for the department
     **/
        private String nameResponsible;


    /**
     * Constructor to initialize a Department object with name, ID, and responsible person
     * @param paramName : String
     * @param paramID : int
     * @param nameRes : String
     **/
        public Department(String paramName, int paramID, String nameRes){
            deptName = paramName;
            deptIdentifier = paramID;
            nameResponsible= nameRes;
        }

        /**
         * Comfort constructor.
         * */
        public Department(Department paramDepartment){
            this.deptIdentifier = paramDepartment.deptIdentifier;
            this.deptName = paramDepartment.deptName;
            this.nameResponsible= paramDepartment.nameResponsible;
            this.employeeList = paramDepartment.employeeList;
        }

    /**
     * Returns the list of employees in the department
     * @return ArrayList
     **/
        public ArrayList<Employee> getEmployeeList(){
            return employeeList;
        }


    /**
     * Gets the name of the person responsible for the department
     * @return String
     **/
        public String getNameRes() {
            return nameResponsible;
        }

    /**
     * Sets the name of the person responsible for the department
     * @param nameResponsible : String
     **/
        public void setNameRes(String nameResponsible) {
            this.nameResponsible = nameResponsible;
        }

    /**
     * Gets the department name
     * @return String
     **/
        public String getName(){
            return deptName;
        }

    /**
     * Gets the department identifier
     * @return int
     **/
        public int getIdentifier(){
            return deptIdentifier;
        }

    /**
     * Sets the department identifier
     * @param paramID : int
     **/
        public void setIdentifier(int paramID) {
            deptIdentifier = paramID;
        }

    /**
     * Sets the department name
     * @param paramName : String
     **/
        public void setName(String paramName){
            deptName = paramName;
        }

    /**
     * Adds an employee to the department's employee list
     * @param paramEmp : Employee
     **/
        public void addEmp(Employee paramEmp){
            employeeList.add(paramEmp);
        }


    /**
     * Removes an employee from the department's employee list
     * @param paramEmp :  Employee
     **/
        public void removeEmp(Employee paramEmp){
            int indexToRemove = employeeList.indexOf(paramEmp);
            if(indexToRemove != (-1)){
                employeeList.remove(indexToRemove);
            }
        }

    /**
     * Converts the Department object to a string representation
     * @return String
     **/
        @Override
        public String toString(){
            return deptIdentifier + ", " + deptName + ", " + nameResponsible + "\n";
        }

    /**
     * Checks equality between Department objects based on ID and name
     * @param obj : Object
     * @return boolean
     **/
        @Override
        public boolean equals(Object obj){
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Department department = (Department) obj;

            return deptIdentifier == department.deptIdentifier && deptName.equals(department.deptName);
        }

    /**
     * Generates a hash code for the Department object
     * @return int
     **/
        @Override
        public int hashCode(){
            return Objects.hashCode(deptIdentifier) + deptName.hashCode();
        }

    /**
     * Returns a property wrapper for deptIdentifier (for JavaFX bindings)
     * @return <code>deptIdentifier</code> : IntegerProperty
     **/
    public IntegerProperty deptIdentifierProperty() {
        return new SimpleIntegerProperty(deptIdentifier);
    }

    /**
     * Returns a property wrapper for deptName (for JavaFX bindings)
     * @return <code>deptName</code> : StringProperty
     **/
    public StringProperty deptNameProperty() {
        return new SimpleStringProperty(deptName);
    }

    /**
     * Returns a property wrapper for nameResponsible (for JavaFX bindings)
     * @return <code>nameResponsible</code> : StringProperty
     **/
    public StringProperty nameResponsibleProperty() {
        return new SimpleStringProperty(nameResponsible);
    }
}
