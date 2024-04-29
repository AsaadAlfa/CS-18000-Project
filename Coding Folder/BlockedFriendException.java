/**
 * Exception thrown when trying to add a friend, but
 * that user has blocked you!
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class BlockedFriendException extends Exception {
    public BlockedFriendException(String message) {
        super(message);
    }
}
