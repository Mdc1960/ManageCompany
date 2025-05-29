package fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;

import java.io.Serial;
import java.io.Serializable;

/**
* CheckInOutIssue.
**/
public class CheckInOutIssue implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String uuidFullName;
    private String date;
    private String description;
    public String getUuidFullName(){ return uuidFullName;}
    public String getDate(){return date;}
    public String getDescription(){return description;}
    public void setUuidFullName(String newUUIDFullName){
        uuidFullName = newUUIDFullName;}
    public void setDate(String newDate){ date = newDate;}
    public void setDescription(String message){description = message;}
    @Override
    public String toString(){return uuidFullName;}

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        CheckInOutIssue checkInOutIssue = (CheckInOutIssue) obj;

        return uuidFullName.equals(checkInOutIssue.uuidFullName) && date.equals(checkInOutIssue.date) && description.equals(checkInOutIssue.description);
    }



}
