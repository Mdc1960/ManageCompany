package fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;

import fr.tours.univ.etu.principalapplication.Model.CheckInOut.CheckInOutModel;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

/**
 * CheckInOutIssue class representing a model for employee check in/out issue.<br>
 * This class implements the interface<i>Serializable</i>.
 *
 * @author SUPER CODEURS.
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class CheckInOutIssue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Employee full name.
     * */
    private String uuidFullName;

    /**
     * Check in/out date.
     * */
    private String date;

    /**
     * Description about check in/out issue.
     * */
    private String description;

    /**
     * An instance of CheckInOutModel.
     * */
    private transient CheckInOutModel checkInOutModel;

    public CheckInOutModel getCheckInOutModel() {
        return checkInOutModel;
    }

    /**
     * Setter for checkInOutModel.
     * @param checkInOutModel : CheckInOutModel
     * */
    public void setCheckInOutModel(CheckInOutModel checkInOutModel) {
        this.checkInOutModel = checkInOutModel;
        UUID uuid = this.checkInOutModel.getEmployeeId();
        String name = this.checkInOutModel.getEmployeeFullName();
        this.uuidFullName = uuid.toString() + "\n\t\t\t\t" + name;
    }

    /**
     * Setters and getters.
     * @return uuidFullName : String
     * */
    public String getUuidFullName(){ return uuidFullName;}

    public String getDate(){return date;}

    public String getDescription(){return description;}

    public void setUuidFullName(String newUUIDFullName){
        uuidFullName = newUUIDFullName;
    }

    public void setDate(String newDate){ date = newDate;}

    public void setDescription(String message){description = message;}


    /**
     * Transform an instance of <i><b>CheckInOutIssue</b></i> into a string.
     * @return {@code CheckInOutIssue.toString()} : String
     * */
    @Override
    public String toString(){
        return uuidFullName;
    }

    /**
     * Compare two instances of <i><b>CheckInOutIssue</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        CheckInOutIssue checkInOutIssue = (CheckInOutIssue) obj;

        return Objects.equals(uuidFullName,checkInOutIssue.uuidFullName) &&
                Objects.equals(date,checkInOutIssue.date) &&
                Objects.equals(description,checkInOutIssue.description);
    }



}
