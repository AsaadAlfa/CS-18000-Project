import java.util.ArrayList;

public class Post implements Postable {
  private String text; // this is the actual text-content of the post.
  private int postNumber;
  private ArrayList<Comment> comments;
  private ArrayList<String> upvoters;
  private ArrayList<String> downvoters;

  /*
  This is how a new post is created.
   */
  public Post(String text, int postNumber) {
    this.text = text;
    this.postNumber = postNumber;
    this.comments = new ArrayList<>();
    this.upvoters = new ArrayList<>();
    this.downvoters = new ArrayList<>();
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
    String upvotersString = string.substring(10, index);
    this.upvoters = Persistence.splitAtCommas(upvotersString);
    string = string.substring(index + 11); // trims ...</Upvoters>;
    // all that's left is <Comments>...</Comments>
    String commentsString = string;
    this.comments = Comment.splitComments(commentsString);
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

  public int getUpvotes() {
    return upvoters.size();
  }

  public int getDownvotes() {
    return downvoters.size();
  }

  public void upvote(String username) {
    if (!upvoters.contains(username)) {
      upvoters.add(username);
    }
  }
  public void downvote(String username) {
    if (!downvoters.contains(username)) {
      downvoters.add(username);
    }
  }

}
