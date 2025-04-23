package fr.tours.univ.etu.principalapplication.ModelsPrincipal.Emp;

import fr.tours.univ.etu.principalapplication.ModelsPrincipal.Dept.Department;

public class Employee {
    private Long EmpID;
    private Department EmpDept;
    private String EmpName;
    private String EmpSurname;
    private enum TypeEmp{
        DG,DRH,Simple;
    }
    private TypeEmp Status;
    public Employee(Long ParamID,Department ParamDept, String ParamName, String ParamSurname, TypeEmp ParamType){
            EmpID=ParamID;
            EmpDept=ParamDept;
            EmpName=ParamName;
            EmpSurname=ParamSurname;
            Status=ParamType;
    }
    public Long getID(){
        return EmpID;
    }
    public Department getDept(){return EmpDept;}
    public String getName(){return EmpName;}

    public String getSurname() {
        return EmpSurname;
    }
    public void setID(Long ParamID){
        EmpID=ParamID;
    }
    public void setDept(Department ParamDept) {
        EmpDept = ParamDept;
    }
    public void setName(String ParamName){
        EmpName=ParamName;
    }
    public void setSurname(String ParamSurname){
        EmpSurname=ParamSurname;
    }
    public void setStatus(TypeEmp ParamStatus){
        Status=ParamStatus;
    }

}
