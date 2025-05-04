package fr.tours.univ.etu.principalapplication.Issues;

public class TypeIssue {

    private int type;
    private String message;

    public TypeIssue(int id) {
        this.type = id;
        this.message = "";
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return message;
    }
}
