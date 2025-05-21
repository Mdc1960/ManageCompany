package fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.UUID;

/**
 * CheckInOutFirstModel class representing a model for employee pointing (<i>Check In/Out</i>).
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class CheckInOutFirstModel implements Serializable {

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
    public CheckInOutFirstModel() {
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

        CheckInOutFirstModel checkInOut = (CheckInOutFirstModel) obj;

        return employeeId.equals(checkInOut.employeeId) && employeeFullName.equals(checkInOut.employeeFullName);
    }
}
