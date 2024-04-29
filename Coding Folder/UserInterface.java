import java.util.ArrayList;

/**
 * Interface for User class.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public interface UserInterface {

    String getUsername();

    String getPassword();

    ArrayList<Post> getPosts();

    ArrayList<String> getFriends(); // returns list of usernames


}
