import java.util.ArrayList;

/**
 * Comment Class represents a comment on a post.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class Comment implements CommentsInterface {
    private final String poster; // this is the person who posted the comment.
    private final String text; // this is the actual text-content of the post.
    private final ArrayList<String> upvoters;
    private final ArrayList<String> downvoters;

    /*
    This is used for data persistence. This allows a long string formatted <Comment>...</Comment>
    from the database to be converted into a Comment object.
    */

    public Comment(String username, String message) {
        // comments cannot contain "<" or ">"
        message = message.replace("<", "");
        message = message.replace(">", "");

        this.poster = username;
        this.text = message;
        this.upvoters = new ArrayList<>();
        this.downvoters = new ArrayList<>();
    }

    public Comment(String string) throws InvalidDataException {
        string = string.substring(9, string.length() - 10); // trims <Comment> and </Comment>
        int index = string.indexOf("</Poster>");
        this.poster = string.substring(8, index);
        string = string.substring(index + 9); // trims ...</Poster>;
        index = string.indexOf("</Text>");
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
        if (!string.isEmpty()) {
            String exceptionString = String.format("Comment has extraneous text after </Downvoters>: %s", string);
            throw new InvalidDataException(exceptionString);
        }
        // string should be empty.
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
        StringBuilder outputString = new StringBuilder("<Comment>");

        outputString.append("<Poster>");
        outputString.append(this.poster);
        outputString.append("</Poster>");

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

        outputString.append("</Comment>");
        return outputString.toString();
    }


    @Override
    public int getUpvotes() {
        return upvoters.size();
    }

    @Override
    public int getDownvotes() {
        return downvoters.size();
    }

    @Override
    public ArrayList<String> getUpvoters() {
        return upvoters;
    }

    @Override
    public ArrayList<String> getDownvoters() {
        return downvoters;
    }

    public String getPoster() {
        return this.poster;
    }

    public String getText() {
        return this.text;
    }
}
