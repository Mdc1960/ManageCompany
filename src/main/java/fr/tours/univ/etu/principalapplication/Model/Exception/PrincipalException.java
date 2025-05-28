package fr.tours.univ.etu.principalapplication.Model.Exception;

/**
 * PrincipalException class used to throw an exception.
 *
 * @author SUPER CODEURS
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
