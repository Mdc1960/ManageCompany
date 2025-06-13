package fr.tours.univ.etu.principalapplication.Model.Issues;

import java.io.Serial;
import java.io.Serializable;

/**
 * ModelIssue class represent a model of the issue.<br>
 * This class use TypeIssue to build the issue.
 * @author SUPER CODEUR
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class ModelIssue implements Serializable {

    /**
     * Serial ID.
     * */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * An instance of TypeIssue.
     * */
    private TypeIssue typeIssue;

    /**
     * Attribute representing an <i>Object</i> in which an issue occurred.
     * */
    private Object issues;

    /**
     * Default constructor.
     * */
    public ModelIssue() {
        this.typeIssue = null;
    }

    /**
     * Getter for <i>Object</i> in which an issue occurred.
     * @return <code>issues</code> : Object
     * */
    public Object getIssues() {
        return issues;
    }

    /**
     * Setter for <i>Object</i> in which an issue occurred.
     * @param issues : Object
     * */
    public void setIssues(Object issues) {
        this.issues = issues;
    }

    /**
     * Getter for issue type.
     * @return <code>typeIssue</code> : TypeIssue
     * */
    public TypeIssue getTypeIssue() {
        return typeIssue;
    }

    /**
     * Setter for issue type.
     * @param typeIssue : TypeIssue
     * */
    public void setTypeIssue(TypeIssue typeIssue) {
        this.typeIssue = typeIssue;
    }

    /**
     * Compare two instances of <i><b>ModelIssue</b></i>.
     * @param obj : Object
     * @return {@code true} if there are equals {@code false} otherwise.
     * */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        ModelIssue modelIssue = (ModelIssue) obj;

        return issues.equals(modelIssue.issues) && typeIssue.equals(modelIssue.typeIssue);
    }


}
