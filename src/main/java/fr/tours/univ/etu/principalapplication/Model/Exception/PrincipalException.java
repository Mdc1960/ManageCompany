package fr.tours.univ.etu.principalapplication.Model.Exception;

/**
 * PrincipalException class used to throw an exception.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */
public class PrincipalException extends RuntimeException {

    /**
     * Comfort constructor.
     * @param message : String
     * */
    public PrincipalException(String message) {
        super(message);
    }

    /**
     * Comfort constructor.
     * @param message : String
     * @param cause : Throwable
     * */
    public PrincipalException(String message, Throwable cause) {
        super(message, cause);
    }
}
