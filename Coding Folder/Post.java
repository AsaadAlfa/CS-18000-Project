import java.util.ArrayList;

/**
 * Post Class
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class Post implements PostInterface {
    private final String text; // this is the actual text-content of the post.
    private ArrayList<Comment> comments;
    private ArrayList<String> upvoters;
    private ArrayList<String> downvoters;
    private ArrayList<String> hiddenUsers;

    private int commentIndex = 0;
    private String poster = "";

    /*
    This is how a new post is created.
     */
    public Post(String text) {
        // posts cannot contain "<" or ">"
        text = text.replace("<", "");
        text = text.replace(">", "");
        this.text = text;
        this.comments = new ArrayList<>();
        this.upvoters = new ArrayList<>();
        this.downvoters = new ArrayList<>();
        this.hiddenUsers = new ArrayList<>();
    }

    /*
    This is used for data persistence. This allows a long string formatted <Post>...</Post>
    from the database to be converted into a Post object.
     */
    public Post(String string, boolean ignoredPersistence) {
        // persistence is ignored, but by passing in a boolean indicates post is created from Persisted data.
        this.comments = new ArrayList<>();
        this.upvoters = new ArrayList<>();
        this.downvoters = new ArrayList<>();
        this.hiddenUsers = new ArrayList<>();
        this.poster = "";

        string = string.substring(6, string.length() - 7); // trims <Post> and </Post>
        int index = string.indexOf("</Text>");
        this.text = string.substring(6, index);
        string = string.substring(index + 7); // trims ...</Text>;
        index = string.indexOf("</Upvoters>");
        String upvotersString = string.substring(10, index);
        this.upvoters = Persistence.splitAtCommas(upvotersString);
        string = string.substring(index + 11); // trims ...</Upvoters>;
        index = string.indexOf("</Downvoters>");
        String downvotersString = string.substring(12, index);
        this.downvoters = Persistence.splitAtCommas(downvotersString);
        string = string.substring(index + 13); // trims ...</Downvoters>;
        index = string.indexOf("</Hidden>");
        String hiddenUsersString = string.substring(8, index);
        this.hiddenUsers = Persistence.splitAtCommas(hiddenUsersString);
        string = string.substring(index + 9); // trims ...</hidden>;
        // all that's left is <Comments>...</Comments>
        String commentsString = string;
        this.comments = Persistence.splitComments(commentsString);

    }


    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public int getUpvotes() {
        int upvotes = upvoters.size();
        return upvotes;
    }

    public int getDownvotes() {
        return downvoters.size();
    }

    public String getText() {
        return this.text;
    }

    public ArrayList<String> getUpvoters() {
        return this.upvoters;
    } // return ararylist of usernames

    public ArrayList<String> getDownvoters() {
        return this.downvoters;
    }

    public ArrayList<Comment> getComments() {
        return this.comments;
    }

    public ArrayList<String> getHiddenUsers() {
        return this.hiddenUsers;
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

    public void addHiddenUser(String username) {
        hiddenUsers.add(username);

    }

    public String toString() {
        StringBuilder outputString = new StringBuilder("<Post>");

        outputString.append("<Text>");
        outputString.append(this.text);
        outputString.append("</Text>");

        outputString.append("<Upvoters>");

        for (String upvoter : this.upvoters) {
            outputString.append(upvoter);
            outputString.append(",");
        }

        outputString.append("</Upvoters>");

        outputString.append("<Downvoters>");

        for (String downvoter : this.downvoters) {
            outputString.append(downvoter);
            outputString.append(",");
        }

        outputString.append("</Downvoters>");

        outputString.append("<Hidden>");
        for (String hider : this.hiddenUsers) {
            outputString.append(hider);
            outputString.append(",");
        }

        outputString.append("</Hidden>");


        outputString.append("<Comments>");
        for (Comment comment : this.comments) {
            outputString.append(comment.toString());
        }

        outputString.append("</Comments>");


        outputString.append("</Post>");

        return outputString.toString();

    }

    public Comment getComment() throws Exception {
        // returns a comment on this post. Tries to increment.
        if (this.comments.isEmpty()) {
            String errorMessage = "This post has no comments!";
            throw new Exception(errorMessage);
        }
        return this.comments.get(commentIndex++ % this.comments.size());
    }

    public void removeComment(Comment comment) {
        this.comments.remove(comment);
    }

    public void setPoster(String posterUsername) {
        // this is used to set the post user before passing post to someone who can see it.
        this.poster = posterUsername;
    }

    public String getPoster() {
        // this is used for getting poster to display in terminal/gui.
        return this.poster;
    }


}
