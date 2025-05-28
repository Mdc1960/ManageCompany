package fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;

/**
* CheckInOutIssue.
**/
public class CheckInOutIssue implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String UUIDFullName;
    private String date;
    private String description;
    public String getUUIDFullName(){ return UUIDFullName;}
    public String getDate(){return date;}
    public String getDescription(){return description;}
    public void setUUIDFullName(String newUUIDFullName){UUIDFullName = newUUIDFullName;}
    public void setDate(String newDate){ date = newDate;}
    public void setDescription(String message){description = message;}
    @Override
    public String toString(){return UUIDFullName;}



}
