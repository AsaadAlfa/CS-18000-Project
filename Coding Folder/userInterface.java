import java.util.ArrayList;
public interface UserInterface {

    public String getUsername();
    public String getPassword();

    public ArrayList<Post> getPosts();

    public ArrayList<String> getFriends(); // returns list of usernames


}
