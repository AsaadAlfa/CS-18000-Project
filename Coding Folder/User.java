import java.util.ArrayList;

public class User {

  private String username;
  private String password;
  private ArrayList<Post> posts; // this is user's posts.
  private ArrayList<String> friends; // these are the people that I have followed...
  // ...They are the only people whose posts I see.

  /*
  This is used to create a new user. Requires username and password, and initially has no posts.
   */
  public User(String username, String password) {
    this.username = username;
    this.password = password;
    this.posts = new ArrayList<Post>();
    this.friends = new ArrayList<String>();
  }

  /*
  This is used for data persistence. This allows a long string
  from the database to be converted into a User object.
   */
  public User(String string) {
    string = string.substring(6, string.length() - 7); // trims <User> and </User>

    int index = string.indexOf("</Username>");
    this.username = string.substring(10, index);
    string = string.substring(index + 11); // trims ...</Username>;

    index = string.indexOf("</Password>");
    this.password = string.substring(10, index);
    string = string.substring(index + 11); // trims ...</Password>;
    String postsString = string; // this string is <Posts>...</Posts>;
    this.posts = Post.splitPosts(postsString);
  }


  public void upvote(Postable postable) {
    if (postable.upvoters.contains(this.username)) {
      // do nothing, you cannot upvote a post multiple times!!
    } else {
      postable.upvoters.add(this.username);
    }

    
  }

  public void downvote(Postable postable) {
    if (postable.downvoters.contains(this.username)) {
      // do nothing, you cannot upvote a post multiple times!!
    } else {
      postable.downvoters.add(this.username);
    }
  }
 
}
