package fr.tours.univ.etu.principalapplication.Issues;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.Serial;
import java.io.Serializable;

public class ModelIssue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private TypeIssue typeIssue;

    private Object issues;

    public ModelIssue() {
        this.typeIssue = null;
    }

    public Object getIssues() {
        return issues;
    }

    public void setIssues(Object issues) {
        this.issues = issues;
    }

    public TypeIssue getTypeIssue() {
        return typeIssue;
    }

    public void setTypeIssue(TypeIssue typeIssue) {
        this.typeIssue = typeIssue;
    }


}
