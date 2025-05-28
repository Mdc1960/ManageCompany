package fr.tours.univ.etu.principalapplication.Model.Company;

import fr.tours.univ.etu.principalapplication.Model.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.Model.Department.Department;
import fr.tours.univ.etu.principalapplication.Model.Employee.Employee;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.PrincipalViewUtil;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class Company implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private int compIdentifier;
    private static int numberOfCompanies = PrincipalViewUtil.ZERO;
    private String compName;
    private int numberDept;

    private final ArrayList<Department> listDept = new ArrayList<>();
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

    public void deleteDept(Department department){
        int indexToRemove = listDept.indexOf(department);
        if(indexToRemove !=(-PrincipalViewUtil.ONE)){
            listDept.remove(indexToRemove);
            deleteEmployeeInDepartment(department);
        }
    }
    public void addDept(Department department){
        numberDept++;
        listDept.add(department);
        addEmployeeInDepartment(department);
    }

    private void addEmployeeInDepartment(Department department){
        if (!isDepartmentExist(department.getName())){
            listEmployeeByDept.put(department, department.getEmployeeList());
        }else{
            throw new PrincipalException("This department already exist");
        }

    }

    private void deleteEmployeeInDepartment(Department department){
        listEmployeeByDept.remove(department);
    }

    @Override
    public String toString(){
        return compName + " : [ " + getAllDepartmentString().substring(PrincipalViewUtil.ZERO,getAllDepartmentString().length()- PrincipalViewUtil.TWO) + " ]\n";
    }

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

    public void addEmployeeInDepartment(Employee employee){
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


    }

    public boolean isDepartmentExist(String name){
        for (Department department : listEmployeeByDept.keySet()){
            if (department.getName().equals(name)){
                return true;
            }
        }
        return false;
    }

    public ArrayList<Employee> getAllEmployee(){
        ArrayList<Employee> result = new ArrayList<>();
        for (Department department : listEmployeeByDept.keySet()){
            result.addAll(department.getEmployeeList());
        }
        return result;
    }

}
