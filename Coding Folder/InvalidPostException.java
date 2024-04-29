/**
 * Exception thrown when post info in database text file is corrupt.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class InvalidPostException extends Exception {
    public InvalidPostException(String message) {
        super(message);
    }
}
