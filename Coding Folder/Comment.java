import java.util.ArrayList;

public class Comment implements CommentsInterface {
    private String poster; // this is the person who posted the comment.
    private String text; // this is the actual text-content of the post.
    private ArrayList<String> upvoters;
    private ArrayList<String> downvoters;

    /*
    This is used for data persistence. This allows a long string formatted <Comment>...</Comment>
    from the database to be converted into a Comment object.
    */

    public Comment(String username, String message) {
        this.poster = username;
        this.text = message;
        this.upvoters = new ArrayList<String>();
        this.downvoters = new ArrayList<String>();
    }

    public Comment(String string) {
        string = string.substring(9, string.length() - 10); // trims <Comment> and </Comment>
        int index = string.indexOf("</Poster>");
        this.poster = string.substring(9, index);
        string = string.substring(index + 9); // trims ...</Poster>;
        index = string.indexOf("</Text>");
        this.text = string.substring(6, index);
        string = string.substring(index + 7); // trims ...</Text>;
        index = string.indexOf("</Upvoters>");
        String upvotersString = string.substring(10, index);
        this.upvoters = Persistence.splitAtCommas(upvotersString);
        string = string.substring(index + 11); // trims ...</Upvoters>;
        index = string.indexOf("</Upvoters>");
        String downvotersString = string.substring(12, index);
        this.downvoters = Persistence.splitAtCommas(downvotersString);
        string = string.substring(index + 13); // trims ...</Downvoters>;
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
        String outputString = "<Comment>";

        outputString += "<Poster>";
        outputString += this.poster;
        outputString += "</Poster>";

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

        outputString += "</Comment>";
        return outputString;
    }



    @Override
    public int getUpVotesComment() {
        return upvoters.size();
    }

    @Override
    public int getDownVotesComment() {
        return downvoters.size();
    }

}
