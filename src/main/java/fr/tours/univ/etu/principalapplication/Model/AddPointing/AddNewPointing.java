package fr.tours.univ.etu.principalapplication.Model.AddPointing;

/**
 * AddNewPointing class representing add pointing model.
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
public class AddNewPointing {

    /**
     * Employee uuid to string.
     * */
    private String uuidEmployee;

    /**
     * Check In/Out hour.
     * */
    private int hour;

    /**
     * Check In/Out minute.
     * */
    private int minute;

    /**
     * Default constructor.
     * */
    public AddNewPointing() {
        uuidEmployee = "";
        hour = 0;
        minute = 0;
    }

    /**
     * Getter for uuidEmployee.
     * @return {@code uuidEmployee} : String
     * */
    public String getUuidEmployee() {
        return uuidEmployee;
    }

    /**
     * Setter for uuidEmployee.
     * @param uuidEmployee : String
     * */
    public void setUuidEmployee(String uuidEmployee) {
        this.uuidEmployee = uuidEmployee;
    }

    /**
     * Getter for hour.
     * @return {@code hour} : int
     * */
    public int getHour() {
        return hour;
    }

    /**
     * Setter for hour.
     * @param hour : int
     * */
    public void setHour(int hour) {
        this.hour = hour;
    }

    /**
     * Getter for minute.
     * @return {@code minute} : int
     * */
    public int getMinute() {
        return minute;
    }

    /**
     * Setter for minute.
     * @param minute : int
     * */
    public void setMinute(int minute) {
        this.minute = minute;
    }

    /**
     * Method used to get time by combining {@code hour}:{@code minute}.
     * @return {@code hour:minute} : String
     * */
    public String getTime(){
        return String.format("%02d", hour)  + ":" + String.format("%02d", minute);
    }


    /**
     * Transform an instance of <i><b>AddNewPointing</b></i> into a string.
     * @return {@code AddNewPointing.toString()} : String
     * */
    @Override
    public String toString() {
        return uuidEmployee + "; " + String.format("%02d", hour)  + ":" + String.format("%02d", minute);
    }

    /**
     * Compare two instances of <i><b>AddNewPointing</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        AddNewPointing newPointing = (AddNewPointing) obj;

        return uuidEmployee.equals(newPointing.uuidEmployee) && hour == newPointing.hour &&
                minute == newPointing.minute;
    }

}
