import java.io.FileNotFoundException;

public interface DatabaseInterface {
    User createUser(String username, String password) throws UsernameAlreadyExistsException, InvalidCharactersException;
    boolean removeUser(String username);
    User searchUser(String username);
    User login(String username, String password) throws LoginFailedException;
    void writeFile(String fileName ) throws FileNotFoundException;
    void readFile(String fileName) throws FileNotFoundException;
}
