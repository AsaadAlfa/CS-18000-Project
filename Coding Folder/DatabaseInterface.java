import java.io.FileNotFoundException;

/**
 * Interface for Database class.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public interface DatabaseInterface {
    User createUser(String username, String password) throws UsernameAlreadyExistsException, InvalidCharactersException;

    boolean removeUser(String username);

    User searchUser(String username);

    User login(String username, String password) throws LoginFailedException;

    void writeFile(String fileName) throws FileNotFoundException;

    void readFile(String fileName) throws FileNotFoundException;
}
