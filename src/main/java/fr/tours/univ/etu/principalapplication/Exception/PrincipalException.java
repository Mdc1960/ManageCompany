package fr.tours.univ.etu.principalapplication.Exception;

public class PrincipalException extends RuntimeException {
    public PrincipalException(String message) {
        super(message);
    }
    public PrincipalException(String message, Throwable cause) {
        super(message, cause);
    }
}
