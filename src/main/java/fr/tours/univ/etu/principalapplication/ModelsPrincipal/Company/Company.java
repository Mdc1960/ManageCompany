package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company;

import fr.tours.univ.etu.principalapplication.Exception.PrincipalException;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;
import fr.tours.univ.etu.principalapplication.PrincipalUtility.PrincipalUtil;

import java.util.ArrayList;
import java.util.HashMap;

public class Company {

    private int compIdentifier;
    private static int numberOfCompanies = PrincipalUtil.ZERO;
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
        return listDept;
    }

    public void setName(String name){
        compName = name;
    }

    public void deleteDept(Department department){
        int indexToRemove = listDept.indexOf(department);
        if(indexToRemove !=(-PrincipalUtil.ONE)){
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
        listEmployeeByDept.put(department, department.getEmployeeList());
    }

    private void deleteEmployeeInDepartment(Department department){
        listEmployeeByDept.remove(department);
    }

    @Override
    public String toString(){
        return compName + " : [ " + getAllDepartmentString().substring(PrincipalUtil.ZERO,getAllDepartmentString().length()-PrincipalUtil.TWO) + " ]\n";
    }

    private String getAllDepartmentString(){
        String result = "[ ";
        for (Department department : listEmployeeByDept.keySet()){
            String dept = department.getName() + "[ ";
            for (Employee employee : listEmployeeByDept.get(department)){
                dept += employee.toString()+ "\n";
            }
            dept += " ]";
            result += dept + " ],\n";

        }
        return result;
    }

    public void addEmployeeInDepartment(Employee employee){
        if (!employee.getDept().isEmpty()){
            if (isDepartmentExist(employee.getDept())){
                listEmployeeByDept.forEach((department, employees) -> {
                    if (department.getName().equals(employee.getDept())){
                        employees.add(employee);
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
