import java.util.ArrayList;

import static org.junit.Assert.fail;

/**
 * Interface for Persistence class.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public interface PersistenceInterface {

    static ArrayList<String> splitAtCommas(String fullString) {
        ArrayList<String> strings = new ArrayList<>();
        int commaIndex;
        String string;
        while (fullString.indexOf(',') != -1) {
            commaIndex = fullString.indexOf(',');
            string = fullString.substring(0, commaIndex);
            strings.add(string);
            fullString = fullString.substring(commaIndex + 1);
        }
        //string = fullString;
        //strings.add(string);

        return strings;
    }

    static ArrayList<Comment> splitComments(String string) {
        string = string.substring(10, string.length() - 11); // trims <Comments> and </Comments>
        ArrayList<Comment> comments = new ArrayList<>();
        String commentString;
        Comment comment;

        while (string.contains("</Comment>")) {
            int index = string.indexOf("</Comment>");

            commentString = string.substring(0, index + 10);
            try {
                comment = new Comment(commentString);
                comments.add(comment);
            } catch (Exception e) {
                fail("Unexpected error!");
            }
            string = string.substring(index + 10);

        }

        return comments;
    }

    static ArrayList<Post> splitPosts(String string) {
        //System.out.printf("Posts: %s\n", string);
        string = string.substring(7, string.length() - 8); // trims <Posts> and </Posts>
        ArrayList<Post> posts = new ArrayList<>();
        String postString;
        Post post;

        while (string.contains("</Post>")) {
            int index = string.indexOf("</Post>");
            //System.out.printf("Post: %s\n", string);

            postString = string.substring(0, index + 7);

            post = new Post(postString, true);
            posts.add(post);

            string = string.substring(index + 7);

        }

        return posts;
    }

}
