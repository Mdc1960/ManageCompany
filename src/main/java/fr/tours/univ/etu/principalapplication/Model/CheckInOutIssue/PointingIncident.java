package fr.tours.univ.etu.principalapplication.Model.CheckInOutIssue;
import fr.tours.univ.etu.principalapplication.Model.Issues.TypeIssue;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalTime;

/**
 * PointingIncident class representing a model for employee check in/out incident.<br>
 * This class extents <i>TypeIssue</i> and implements the interface<i>Serializable</i>.
 *
 * @author SUPER CODEURS.
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class PointingIncident extends TypeIssue implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Comfort constructor.
     *
     * @param id : Issue ID.
     */
    public PointingIncident(int id) {
        super(id);
    }
}
