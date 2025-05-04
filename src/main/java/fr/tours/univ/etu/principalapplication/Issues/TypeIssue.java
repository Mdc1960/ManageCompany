package fr.tours.univ.etu.principalapplication.Issues;

public class TypeIssue {
    private String type;
    private String message;
    public TypeIssue() {
        this.type = "";
        this.message = "";
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
