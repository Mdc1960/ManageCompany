package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept;


import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Company.Company;
import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp.Employee;

import java.util.ArrayList;
import java.util.UUID;
public class Department {
    private Company CompDept;
    private int DeptIdentifier;
    private String DeptName;
    private ArrayList<Employee> EmployeeList=new ArrayList<>();
    public Department(Company ParamCompany, String ParamName, int ParamID){
        CompDept=ParamCompany;
        DeptName=ParamName;
        DeptIdentifier=ParamID;
    };
    public Company getCompany(){
        return CompDept;
    }
    public String getName(){
        return DeptName;
    }
    public int getIdentifier(){
        return DeptIdentifier;
    }
    public void setIdentifier(int ParamID){//Exception Identifiant déjà utilisé
        DeptIdentifier=ParamID;
    }
    public void setName(String ParamName){
        DeptName=ParamName;
    }
    public void AjoutDept(){
        CompDept.AddDept(this);
    }
    public void addEmp(Employee ParamEmp){
        EmployeeList.add(ParamEmp);
    }
    public void removeEmp(Employee ParamEmp){
        int IndexToRemove=EmployeeList.indexOf(ParamEmp);
        if(IndexToRemove!=(-1)){
            EmployeeList.remove(IndexToRemove);
        }
    }

}
