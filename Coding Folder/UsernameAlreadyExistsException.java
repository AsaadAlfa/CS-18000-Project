/**
 * Exception thrown when trying to create a new account with a
 * username that already exists.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class UsernameAlreadyExistsException extends Exception {
    public UsernameAlreadyExistsException(String message) {
        super(message);
    }

}
