package fr.tours.univ.etu.principalapplication.Model.Issues;

import java.io.Serial;
import java.io.Serializable;

/**
 * TypeIssue class represent a type of the issue.<br>
 * Ex : Issue about an employee or department.
 *
 * @author SUPER CODEUR
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class TypeIssue implements Serializable {

    /**
     * Serial ID.
     * */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Integer representing issue identifier.
     * */
    private int type;

    /**
     * A descriptive message about the issue.
     * */
    private String message;

    /**
     * Comfort constructor.
     * @param id : Issue ID.
     * */
    public TypeIssue(int id) {
        this.type = id;
        this.message = "";
    }

    /**
     * Getter for issue ID.
     * */
    public int getType() {
        return type;
    }

    /**
     * Setter for issue ID.
     * */
    public void setType(int type) {
        this.type = type;
    }

    /**
     * Getter for descriptive message.
     * */
    public String getMessage() {
        return message;
    }

    /**
     * Setter for descriptive message.
     * */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Transform an instance of <i><b>TypeIssue</b></i> into a string.
     * @return {@code TypeIssue.toString()} : String
     * */
    @Override
    public String toString() {
        return message;
    }

    /**
     * Compare two instances of <i><b>TypeIssue</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        TypeIssue typeIssue = (TypeIssue) obj;

        return type == typeIssue.type && message.equals(typeIssue.message);
    }
}
