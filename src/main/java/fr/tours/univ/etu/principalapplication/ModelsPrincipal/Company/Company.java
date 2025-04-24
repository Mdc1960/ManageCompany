package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;

import java.util.ArrayList;

public class Company {
    private int CompIdentifier;
    private static int NumberOfCompanies=0;
    private String CompName;
    private int numberDept;
    private ArrayList<Department> ListeDept=new ArrayList<>();
    public Company(){//
        NumberOfCompanies++;
        CompIdentifier=NumberOfCompanies;
        CompName="NULL";
        ListeDept.clear();
    }
    public Company(String ParamName){
        NumberOfCompanies++;
        CompIdentifier=NumberOfCompanies;
        CompName=ParamName;
        ListeDept.clear();
    }

    public int getIdentifier(){
        return CompIdentifier;
    }
    public String getName(){
        return CompName;
    }
    public ArrayList<Department> getListeDept(){
        return ListeDept;
    }
    public void setName(String ParamName){
        CompName=ParamName;
    }
    public void DeleteDept(Department ParamDept){
        int IndexToRemove= ListeDept.indexOf(ParamDept);
        if(IndexToRemove!=(-1)){
            ListeDept.remove(IndexToRemove);}
    }
    public void AddDept(Department ParamDept){
        numberDept++;
        ListeDept.add(ParamDept);
    }

}
