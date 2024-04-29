import java.util.ArrayList;

/**
 * Interface for Comment class.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public interface CommentsInterface {


    int getUpvotes();

    int getDownvotes();

    ArrayList<String> getUpvoters(); // return ararylist of usernames

    ArrayList<String> getDownvoters(); // return ararylist of usernames

    // public ArrayList<Comment> getComments(); // return ararylist of comments


}
