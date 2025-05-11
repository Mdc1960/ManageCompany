package fr.tours.univ.etu.principalapplication.ModelsPrincipal.AddPointing;

public class AddNewPointing {


    private String uuidEmployee;
    private int hour;
    private int minute;

    public AddNewPointing() {
        uuidEmployee = "";
        hour = 0;
        minute = 0;
    }
    public String getUuidEmployee() {
        return uuidEmployee;
    }
    public void setUuidEmployee(String uuidEmployee) {
        this.uuidEmployee = uuidEmployee;
    }
    public int getHour() {
        return hour;
    }
    public void setHour(int hour) {
        this.hour = hour;
    }
    public int getMinute() {
        return minute;
    }
    public void setMinute(int minute) {
        this.minute = minute;
    }


    public String getTime(){
        return String.format("%02d", hour)  + ":" + String.format("%02d", minute);
    }



    @Override
    public String toString() {
        return uuidEmployee + "; " + String.format("%02d", hour)  + ":" + String.format("%02d", minute);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        AddNewPointing newPointing = (AddNewPointing) obj;

        return uuidEmployee.equals(newPointing.uuidEmployee) && hour == newPointing.hour &&
                minute == newPointing.minute;
    }

}
