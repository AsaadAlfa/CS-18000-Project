/**
 * Exception when no posts available to view (not following anyone, no friends have posted).
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class NoPostAvailableException extends Exception {
    public NoPostAvailableException(String message) {
        super(message);
    }
}
