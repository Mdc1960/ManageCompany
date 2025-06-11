package fr.tours.univ.etu.principalapplication.Model.CheckInOut;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * CheckInOutFirstModel class representing a model for employee pointing (<i>Check In/Out</i>).
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class CheckInOutModel implements Serializable {

    /**
     * Serial ID.
     * */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Employee UUID.
     * */
    private UUID employeeId;

    /**
     * Employee full name.
     * */
    private String employeeFullName;

    /**
     * Check In/Out date.
     * */
    private String dayPointing;

    /**
     * Check In.
     * */
    private String checkIn;

    /**
     * Check Out.
     * */
    private String checkOut;

    /**
     * Default constructor.
     * */
    public CheckInOutModel() {
        employeeId = null;
        employeeFullName = null;
        dayPointing = null;
        checkIn = null;
        checkOut = null;
    }

    /**
     * Getter for employee UUID.
     * @return {@code employeeId} : UUID
     * */
    public UUID getEmployeeId() {
        return employeeId;
    }

    /**
     * Setter for employee UUID.
     * @param employeeId : UUID
     * */
    public void setEmployeeId(UUID employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Getter for employeeFullName.
     * @return {@code employeeFullName} : String
     * */
    public String getEmployeeFullName() {
        return employeeFullName;
    }

    /**
     * Setter for employeeFullName.
     * @param employeeFullName : String
     * */
    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    /**
     * Getter for dayPointing.
     * @return {@code dayPointing} : String
     * */
    public String getDayPointing() {
        return dayPointing;
    }

    /**
     * Setter for dayPointing.
     * @param dayPointing : String
     * */
    public void setDayPointing(String dayPointing) {
        this.dayPointing = dayPointing;
    }

    /**
     * Setter for checkIn.
     * @return {@code checkIn} : String
     * */
    public String getCheckIn() {
        return checkIn;
    }

    /**
     * Setter for checkIn.
     * @param checkIn : String
     * */
    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    /**
     * Setter for checkOut.
     * @return {@code checkOut} : String
     * */
    public String getCheckOut() {
        return checkOut;
    }

    /**
     * Setter for checkOut.
     * @param checkOut : String
     * */
    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    /**
     * Transform an instance of <i><b>CheckInOutFirstModel</b></i> into a string.
     * @return {@code CheckInOutFirstModel.toString()} : String
     * */
    @Override
    public String toString() {
        return employeeId + ", " + employeeFullName + ", " + dayPointing + ", " + checkIn + ", " + checkOut;
    }

    /**
     * Compare two instances of <i><b>CheckInOutFirstModel</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        CheckInOutModel checkInOut = (CheckInOutModel) obj;

        return Objects.equals(employeeId,checkInOut.employeeId) &&
                Objects.equals(employeeFullName,checkInOut.employeeFullName) &&
                Objects.equals(dayPointing,checkInOut.dayPointing) &&
                Objects.equals(checkIn,checkInOut.checkIn) &&
                Objects.equals(checkOut,checkInOut.checkOut);
    }
}
