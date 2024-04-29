/**
 * Exception thrown when trying to add a friend or block a user, but
 * the username does not exist!
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}
