package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;

import java.util.ArrayList;
import java.util.HashMap;

public class Company {
    private int compIdentifier;
    private static int numberOfCompanies =0;
    private String compName;
    private int numberDept;
    private ArrayList<Department> listeDept = new ArrayList<>();
    private HashMap<Department, ArrayList<Employee>> listeEmployeeByDept = new HashMap<>();

    public Company(){//
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        compName ="NULL";

    }
    public Company(String ParamName){
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        compName =ParamName;

    }

    public int getIdentifier(){
        return compIdentifier;
    }
    public String getName(){
        return compName;
    }
    public ArrayList<Department> getListDept(){
        return listeDept;
    }
    public void setName(String name){
        compName = name;
    }
    public void DeleteDept(Department department){
        int indexToRemove = listeDept.indexOf(department);
        if(indexToRemove !=(-1)){
            listeDept.remove(indexToRemove);
        }
    }
    public void AddDept(Department department){
        numberDept++;
        listeDept.add(department);
    }

}
