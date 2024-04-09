import java.util.ArrayList;

public interface CommentsInterface {


    public int getUpvotes();
    public int getDownvotes();

    public ArrayList<String> getUpvoters(); // return ararylist of usernames

    public ArrayList<String> getDownvoters(); // return ararylist of usernames

    // public ArrayList<Comment> getComments(); // return ararylist of comments


}
