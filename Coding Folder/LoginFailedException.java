/**
 * Exception when logging in with invalid username or password.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class LoginFailedException extends Exception {
    public LoginFailedException(String message) {
        super(message);
    }
}
