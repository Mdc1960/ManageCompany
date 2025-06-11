package fr.tours.univ.etu.principalapplication.Model.Company;

import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Company class representing a model for our company data. This class<br>
 * carry all data about a company.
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
public class Company implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private int compIdentifier;
    private static int numberOfCompanies = PrincipalViewUtil.ZERO;
    private String compName;
    private int numberDept;

    /**
     * List department.
     * */
    private final ArrayList<Department> listDept = new ArrayList<>();

    /**
     * HashMap representing all employee in a particular department.
     * */
    private final HashMap<Department, ArrayList<Employee>> listEmployeeByDept = new HashMap<>();

    public Company(){
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        compName ="NULL";

    }
    public Company(String paramName){
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        compName = paramName;

    }

    public int getNumberDept(){
        return numberDept;
    }

    public int getIdentifier(){
        return compIdentifier;
    }

    public String getName(){
        return compName;
    }

    public ArrayList<Department> getListDept(){
        return new ArrayList<>(listEmployeeByDept.keySet());
    }

    public void setName(String name){
        compName = name;
    }

    /**
     * Delete a specific department from company.
     * @param department : Department
     * */
    public void deleteDept(Department department){
        int indexToRemove = listDept.indexOf(department);
        if(indexToRemove !=(-PrincipalViewUtil.ONE)){
            listDept.remove(indexToRemove);
            deleteDepartment(department);
        }
    }
    public void addDept(Department department){
        numberDept++;
        listDept.add(department);
        addEmployeeInDepartment(department);
    }

    /**
     * Add a department to a company.
     * @param department : Department
     * */
    private void addEmployeeInDepartment(Department department){
        if (!isDepartmentExist(department.getName())){
            listEmployeeByDept.put(department, department.getEmployeeList());
        }else{
            throw new PrincipalException("This department already exist");
        }

    }

    /**
     * Delete department inside a hashMap.
     * @param department : Department
     * */
    private void deleteDepartment(Department department){
        listEmployeeByDept.remove(department);
    }

    /**
     * Transform a company to a string.
     * */
    @Override
    public String toString(){
        return compName + " : [ " + getAllDepartmentString().substring(PrincipalViewUtil.ZERO,getAllDepartmentString().length()- PrincipalViewUtil.TWO) + " ]\n";
    }

    /**
     * Transform all departments en employees to a string.
     * @return <code>string</code> : String
     * */
    private String getAllDepartmentString(){
        StringBuilder result = new StringBuilder("[ ");
        for (Department department : listEmployeeByDept.keySet()){
            StringBuilder dept = new StringBuilder(department.getName() + "[ ");
            for (Employee employee : listEmployeeByDept.get(department)){
                dept.append(employee.toString()).append("\n");
            }
            dept.append(" ]");
            result.append(dept).append(" ],\n");

        }
        return result.toString();
    }

    /**
     * Add an employee to a department.
     *
     * @param employee : Employee
     * @return <code>throwable</code> : Throwable
     */
    public Throwable addEmployeeInDepartment(Employee employee){
        if (!employee.getDept().isEmpty()){
            if (isDepartmentExist(employee.getDept())){
                listEmployeeByDept.forEach((department, employees) -> {
                    if (department.getName().equals(employee.getDept())){
                        if (!employees.contains(employee)){
                            employees.add(employee);
                        }
                    }
                });
            }else{
                throw new PrincipalException("This employee department does not exist",new IllegalArgumentException());
            }
        }else{
            throw new PrincipalException("This employee does not have a department",new IllegalArgumentException());
        }


        return null;
    }

    /**
     * Check if department exist in the company.
     * @param name : String
     * @return <code>true</code> if department exist, <code>false</code> otherwise.
     * */
    public boolean isDepartmentExist(String name){
        for (Department department : listEmployeeByDept.keySet()){
            if (department.getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    /**
     * Get all employee in a company.
     * @return <code>result</code> : ArrayList
     * */
    public ArrayList<Employee> getAllEmployee(){
        ArrayList<Employee> result = new ArrayList<>();
        for (Department department : listEmployeeByDept.keySet()){
            result.addAll(department.getEmployeeList());
        }
        return result;
    }

}
