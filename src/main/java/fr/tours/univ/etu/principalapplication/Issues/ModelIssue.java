package fr.tours.univ.etu.principalapplication.Issues;

import java.io.Serial;
import java.io.Serializable;

public class ModelIssue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String typeIssue;
    private String message;
    public ModelIssue() {
        this.typeIssue = "";
        this.message = "";
    }

    public String getTypeIssue() {
        return typeIssue;
    }

    public void setTypeIssue(String typeIssue) {
        this.typeIssue = typeIssue;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
