import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Persistence {

    /**
     * A program that reads file objects in and out.
     *
     *
     * @author Jeremy Gilhart
     * @version March 28, 2024
     */


    /*
    This is reading in the entire database as a single line.
     */
    public static String readData() throws FileNotFoundException {
        String fileName = "database.txt";
        String allData = ""; // we are going to read the database into one single string.
        FileReader fr = new FileReader(fileName);
        BufferedReader bfr = new BufferedReader(fr);
        try {
            String line = bfr.readLine();
            while (line != null) {
                allData += line;
                line = bfr.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bfr != null) {
                try {
                    bfr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return allData;
    }

    /*
    Useful function to split strings that are separated by commas, expecting a trailing comma.
     */
    public static ArrayList<String> splitAtCommas(String fullString) {
        ArrayList<String> strings = new ArrayList<>();
        int commaIndex;
        String string;
        while (fullString.indexOf(',') != -1) {
            commaIndex = fullString.indexOf(',');
            string = fullString.substring(0,commaIndex);
            strings.add(string);
            fullString = fullString.substring(commaIndex + 1);
        }
        //string = fullString;
        //strings.add(string);

        return strings;
    }


    /*
    This is used for data persistence. This allows a long string formatted <Comments>...</Comments>
    from the database to be converted into an ArrayList of comments.
     */
    public static ArrayList<Comment> splitComments(String string) {
        string = string.substring(10, string.length() - 11); // trims <Comments> and </Comments>
        ArrayList<Comment> comments = new ArrayList<>();
        String commentString;
        Comment comment;

        while(string.indexOf("</Post>") != -1) {
            int index = string.indexOf("</Post>");

            commentString = string.substring(0, index + 10);
            comment = new Comment(commentString);
            comments.add(comment);

            string = string.substring(index + 10);

        }

        return comments;
    }

    /*
    This is used for data persistence. This allows a long string formatted <Posts>...</Posts>
    from the database to be converted into an ArrayList of posts.
     */
    public static ArrayList<Post> splitPosts(String string) {
        //System.out.printf("Posts: %s\n", string);
        string = string.substring(7, string.length() - 8); // trims <Posts> and </Posts>
        ArrayList<Post> posts = new ArrayList<>();
        String postString;
        Post post;

        while(string.contains("</Post>")) {
            int index = string.indexOf("</Post>");
            //System.out.printf("Post: %s\n", string);

            postString = string.substring(0, index + 6);
            post = new Post(postString, true);
            posts.add(post);

            string = string.substring(index + 7);

        }

        return posts;
    }

    public static String usersToString(ArrayList<User> users) {
        String outputString = "<Users>";
        for (User user: users) {
            outputString += user.toString();
        }
        outputString += "</Users>";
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

    public static String commentsToString(ArrayList<Comment> comments) {
        String outputString = "<Comments>";
        for (Comment comment: comments) {
            outputString += comment.toString();
        }
        outputString += "</Comments>";
        return outputString;
    }


}
