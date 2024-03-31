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
