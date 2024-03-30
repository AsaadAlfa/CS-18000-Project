public interface PostInterface {


    public int getUpVotesPost();
    public int getDownVotesPost();

    public ArrayList <postUpVoters> getPostUpVoters();

    public ArrayList <postDownVoters> getPostDownVoters();

    public ArrayList <Comment> postComments();



}
