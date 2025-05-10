package fr.tours.univ.etu.principalapplication.ModelsPrincipal.CheckInOut;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

public class CheckInOutFirstModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private UUID employeeId;
    private String employeeFullName;
    private String dayPointing;
    private String checkIn;
    private String checkOut;

    public CheckInOutFirstModel() {
        employeeId = null;
        employeeFullName = null;
        dayPointing = null;
        checkIn = null;
        checkOut = null;
    }

    public UUID getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(UUID employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    public String getDayPointing() {
        return dayPointing;
    }

    public void setDayPointing(String dayPointing) {
        this.dayPointing = dayPointing;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    @Override
    public String toString() {
        return employeeId + ", " + employeeFullName + ", " + dayPointing + ", " + checkIn + ", " + checkOut;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        CheckInOutFirstModel checkInOut = (CheckInOutFirstModel) obj;

        return employeeId.equals(checkInOut.employeeId) && employeeFullName.equals(checkInOut.employeeFullName);
    }
}
