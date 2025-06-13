package fr.tours.univ.etu.principalapplication.Model.HireInfo;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * PaymentSlipModel class representing a model for employee payment slip.<br>
 * This class implements the interface <i>Serializable</i>.
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class PaymentSlipModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Employee UUID.
     * */
    private UUID uuid;

    /**
     * Employee name.
     * */
    private String name;

    /**
     * Employee surname.
     * */
    private String surname;

    /**
     * Month to pay.
     * */
    private LocalDate month;

    /**
     * Employee hire date.
     * */
    private LocalDate hireDate;

    /**
     * Employee salary.
     * */
    private double salary;

    /**
     * The interval of payment.
     * */
    private String dateRange;

    /**
     * Prime for the employee.
     * */
    private double prime;

    /**
     * Getters and setters.
     * */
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

    /**
     * Transform an instance of <i><b>PaymentSlipModel</b></i> into a string.
     * @return {@code PaymentSlipModel.toString()} : String
     * */
    @Override
    public String toString() {
        return uuid + ", " + name + ", " + surname + ", " + month + ", " + salary + ", " + dateRange + ", " + prime;
    }

    /**
     * Compare two instances of <i><b>PaymentSlipModel</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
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
