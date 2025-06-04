package fr.tours.univ.etu.principalapplication.Model.HireInfo;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class HireInfoModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private UUID employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private LocalDate hireDate;
    private double salary;

    private LocalDate birthDate;
    private String gender;
    private String weddingStatus;
    private int nbChildren;


    public HireInfoModel() {}

    public UUID getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(UUID employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getWeddingStatus() {
        return weddingStatus;
    }

    public void setWeddingStatus(String weddingStatus) {
        this.weddingStatus = weddingStatus;
    }

    public int getNbChildren() {
        return nbChildren;
    }

    public void setNbChildren(int nbChildren) {
        this.nbChildren = nbChildren;
    }

    @Override
    public String toString(){
        return "New HireInfo :\n"+
               "             - UUID             : " + employeeId + "\n" +
               "             - First Name       : " + firstName + "\n" +
               "             - Last Name        : " + lastName + "\n" +
               "             - Birthdate        : " + birthDate + "\n" +
               "             - Gender           : " + gender + "\n" +
               "             - Wedding status   : " + weddingStatus + "\n" +
               "             - Children         : " + nbChildren + "\n" +
               "             - Hire Date        : " + hireDate + "\n" +
               "             - Salary           : " + salary + "€" + "\n" +
               "             - Email            : " + email + "\n" +
               "             - Phone            : " + phone + "\n" +
               "             - Address          : " + address + "\n" +
               "             - City             : " + city + "\n" +
               "             - State            : " + state + "\n" ;

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        HireInfoModel hireInfoModel = (HireInfoModel) obj;

        return Objects.equals(employeeId, hireInfoModel.employeeId) &&
                Objects.equals(firstName, hireInfoModel.firstName) &&
                Objects.equals(lastName, hireInfoModel.lastName) &&
                Objects.equals(hireDate,hireInfoModel.hireDate) &&
                Objects.equals(salary, hireInfoModel.salary) &&
                Objects.equals(email, hireInfoModel.email) &&
                Objects.equals(phone, hireInfoModel.phone) &&
                Objects.equals(address, hireInfoModel.address) &&
                Objects.equals(city, hireInfoModel.city) &&
                Objects.equals(state, hireInfoModel.state) &&
                Objects.equals(birthDate,hireInfoModel.birthDate) &&
                Objects.equals(gender,hireInfoModel.gender) &&
                Objects.equals(weddingStatus,hireInfoModel.weddingStatus) &&
                Objects.equals(nbChildren,hireInfoModel.nbChildren);
    }

}
