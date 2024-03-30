import java.util.ArrayList;

public class Post implements Postable {
  private String text; // this is the actual text-content of the post.
  private ArrayList<Comment> comments;
  private ArrayList<String> upvoters;
  private ArrayList<String> downvoters;

  /*
  This is how a new post is created.
   */
  public Post(String text) {
    this.text = text;
    this.comments = new ArrayList<>();
    this.upvoters = new ArrayList<>();
    this.downvoters = new ArrayList<>();
  }

  /*
  This is used for data persistence. This allows a long string formatted <Post>...</Post>
  from the database to be converted into a Post object.
   */
  public Post(String string, boolean persistence) {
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
      post = new Post(postString, true);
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

  public String toString() {
    String outputString = "<Post>";

    outputString += "<Text>";
    outputString += this.text;
    outputString += "</Text>";

    outputString += "<Upvoters>";

    for (String upvoter: this.upvoters) {
      outputString += upvoter;
      outputString += ",";
    }

    // remove trailing comma. username1,username2, -> username1,username2
    if (outputString.charAt(outputString.length() - 1) == ',') {
      outputString = outputString.substring(0, outputString.length() - 1);
    }
    outputString += "</Upvoters>";

    outputString += "<Downvoters>";

    for (String downvoter: this.downvoters) {
      outputString += downvoter;
      outputString += ",";
    }

    // remove trailing comma. username1,username2, -> username1,username2
    if (outputString.charAt(outputString.length() - 1) == ',') {
      outputString = outputString.substring(0, outputString.length() - 1);
    }
    outputString += "</Downvoters>";

    outputString += "</Post>";

    return outputString;

  }

  public static String postsToString(ArrayList<Post> posts) {
    String outputString = "<Posts>";
    for (Post post: posts) {
      outputString += post.toString();
    }
    outputString += "</Posts>";
    return outputString;
  }


}
