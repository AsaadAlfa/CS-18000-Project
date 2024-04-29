/**
 * Exception thrown when comment info in database text file is corrupt.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class InvalidCommentException extends Exception {
    public InvalidCommentException(String message) {
        super(message);
    }
}
