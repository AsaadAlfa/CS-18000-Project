import java.util.ArrayList;

public interface Postable  {
    String text = ""; // this is the actual text-content of the post.
    int postNumber = 0;
    ArrayList<Comment> comments = new ArrayList<>();
    ArrayList<String> upvoters = new ArrayList<>();
    ArrayList<String> downvoters = new ArrayList<>();


}
