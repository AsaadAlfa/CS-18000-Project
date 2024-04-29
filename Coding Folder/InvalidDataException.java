/**
 * Exception thrown when database text file is corrupt.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class InvalidDataException extends Exception {
    public InvalidDataException(String message) {
        super(message);
    }
}
