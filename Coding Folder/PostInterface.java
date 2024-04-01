import java.util.ArrayList;
public interface PostInterface {


    public int getUpVotesPost();
    public int getDownVotesPost();

    public ArrayList<String> getPostUpVoters(); // return ararylist of usernames

    public ArrayList<String> getPostDownVoters(); // return ararylist of usernames

    // public ArrayList<Comment> postComments(); // return ararylist of comments



}
