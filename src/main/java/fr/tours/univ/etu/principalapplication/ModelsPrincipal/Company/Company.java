package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;

import java.util.ArrayList;
import java.util.HashMap;

public class Company {
    private int compIdentifier;
    private static int numberOfCompanies =0;
    private String CompName;
    private int numberDept;
    private ArrayList<Department> listeDept = new ArrayList<>();
    private HashMap<Department, ArrayList<Employee>> listeEmployeeByDept = new HashMap<>();

    public Company(){//
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        CompName="NULL";
        listeDept.clear();
    }
    public Company(String ParamName){
        numberOfCompanies++;
        compIdentifier = numberOfCompanies;
        CompName=ParamName;
        listeDept.clear();
    }

    public int getIdentifier(){
        return compIdentifier;
    }
    public String getName(){
        return CompName;
    }
    public ArrayList<Department> getListeDept(){
        return listeDept;
    }
    public void setName(String ParamName){
        CompName=ParamName;
    }
    public void DeleteDept(Department ParamDept){
        int IndexToRemove= listeDept.indexOf(ParamDept);
        if(IndexToRemove!=(-1)){
            listeDept.remove(IndexToRemove);}
    }
    public void AddDept(Department ParamDept){
        numberDept++;
        listeDept.add(ParamDept);
    }

}
