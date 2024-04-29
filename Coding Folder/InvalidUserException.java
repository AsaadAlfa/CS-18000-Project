/**
 * Exception thrown when user info in database text file is corrupt.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class InvalidUserException extends Exception {
    public InvalidUserException(String message) {
        super(message);
    }
}
