import java.util.ArrayList;

public interface PersistenceInterface {
    ArrayList<String> splitAtCommas(String fullString);
    ArrayList<Comment> splitComments(String string);
    ArrayList<Post> splitPosts(String string);

}
