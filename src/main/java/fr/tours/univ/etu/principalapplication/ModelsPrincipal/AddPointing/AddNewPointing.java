package fr.tours.univ.etu.principalapplication.ModelsPrincipal.AddPointing;

public class AddNewPointing {

    private String uuidEmployee;
    private int inHour;
    private int inMinute;
    private int outHour;
    private int outMinute;

    public AddNewPointing() {
        uuidEmployee = "";
        inHour = 0;
        inMinute = 0;
        outHour = 0;
        outMinute = 0;
    }
    public String getUuidEmployee() {
        return uuidEmployee;
    }
    public void setUuidEmployee(String uuidEmployee) {
        this.uuidEmployee = uuidEmployee;
    }
    public int getInHour() {
        return inHour;
    }
    public void setInHour(int inHour) {
        this.inHour = inHour;
    }
    public int getInMinute() {
        return inMinute;
    }
    public void setInMinute(int inMinute) {
        this.inMinute = inMinute;
    }
    public int getOutHour() {
        return outHour;
    }
    public void setOutHour(int outHour) {
        this.outHour = outHour;
    }
    public int getOutMinute() {
        return outMinute;
    }
    public void setOutMinute(int outMinute) {
        this.outMinute = outMinute;
    }


    @Override
    public String toString() {
        return uuidEmployee + "; " + String.format("%02d",inHour)  + ":" + String.format("%02d",inMinute) + "; " + String.format("%02d",outHour) + ":" + String.format("%02d",outMinute);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        AddNewPointing newPointing = (AddNewPointing) obj;

        return uuidEmployee.equals(newPointing.uuidEmployee) && inHour == newPointing.inHour &&
                inMinute == newPointing.inMinute && outHour == newPointing.outHour &&
                outMinute == newPointing.outMinute;
    }

}
