/**
 * Exception thrown when someone tries to create a user,
 * but uses invalid characters "<", ">", or  "," in username or password.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class InvalidCharactersException extends Exception {
    public InvalidCharactersException(String message) {
        super(message);
    }

}

