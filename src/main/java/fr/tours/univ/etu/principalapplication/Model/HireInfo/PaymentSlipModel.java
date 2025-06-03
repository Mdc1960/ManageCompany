package fr.tours.univ.etu.principalapplication.Model.HireInfo;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class PaymentSlipModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private UUID uuid;
    private String name;
    private String surname;
    private LocalDate month;
    private LocalDate hireDate;
    private double salary;
    private String dateRange;
    private double prime;

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public LocalDate getMonth() {
        return month;
    }

    public void setMonth(LocalDate month) {
        this.month = month;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDateRange() {
        return dateRange;
    }

    public void setDateRange(String dateRange) {
        this.dateRange = dateRange;
    }

    public double getPrime() {
        return prime;
    }

    public void setPrime(double prime) {
        this.prime = prime;
    }

    @Override
    public String toString() {
        return uuid + ", " + name + ", " + surname + ", " + month + ", " + salary + ", " + dateRange + ", " + prime;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        PaymentSlipModel paymentSlipModel = (PaymentSlipModel) obj;

        return Objects.equals(uuid,paymentSlipModel.uuid) &&
                Objects.equals(name,paymentSlipModel.name) &&
                Objects.equals(surname,paymentSlipModel.surname) &&
                Objects.equals(month,paymentSlipModel.month) &&
                Objects.equals(salary,paymentSlipModel.salary) &&
                Objects.equals(dateRange,paymentSlipModel.dateRange) &&
                Objects.equals(prime,paymentSlipModel.prime);

    }

}
