import java.util.ArrayList;

public class Post implements PostInterface {
  private String text; // this is the actual text-content of the post.
  private int postNumber;
  private ArrayList<Comment> postComments;
  private ArrayList<String> postUpvoters;
  private ArrayList<String> postDownvoters;

  /*
  This is how a new post is created.
   */
  public Post(String text, int postNumber) {
    this.text = text;
    this.postNumber = postNumber;
    this.postComments = new ArrayList<>();
    this.postUpVoters = new ArrayList<>();
    this.postDownVoters = new ArrayList<>();
  }

  /*
  This is used for data persistence. This allows a long string formatted <Post>...</Post>
  from the database to be converted into a Post object.
   */
  public Post(String string) {
    string = string.substring(6, string.length() - 7); // trims <Post> and </Post>
    int index = string.indexOf("</Text>");
    this.text = string.substring(6, index);
    string = string.substring(index + 7); // trims ...</Text>;
    index = string.indexOf("</Upvoters>");
    String postUpVotersString = string.substring(10, index);
    this.postUpVoters = Persistence.splitAtCommas(postUpVotersString);
    string = string.substring(index + 11); // trims ...</Upvoters>;
    // all that's left is <Comments>...</Comments>
    String commentsString = string;
    this.postComments = Comment.splitComments(commentsString);
  }

  /*
  This is used for data persistence. This allows a long string formatted <Posts>...</Posts>
  from the database to be converted into an ArrayList of posts.
   */
  public static ArrayList<Post> splitPosts(String string) {
    string = string.substring(7, string.length() - 8); // trims <Posts> and </Posts>
    ArrayList<Post> posts = new ArrayList<>();
    String postString;
    Post post;

    while(string.contains("</Post>")) {
      int index = string.indexOf("</Post>");

      postString = string.substring(0, index + 10);
      post = new Post(postString);
      posts.add(post);

      string = string.substring(index + 10);

    }

    return posts;
  }

  public int getPostUpvotes() {
    return PostUpVoters.size();
  }

  public int getPostDownvotes() {
    return postDownVoters.size();
  }

  public void postUpvote(String username) {
    if (!postUpvoters.contains(username)) {
      postUpvoters.add(username);
    }
  }
  public void postDownvote(String username) {
    if (!postDownvoters.contains(username)) {
      postDownvoters.add(username);
    }
  }

}
