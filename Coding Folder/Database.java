import java.io.*;
import java.util.ArrayList;

public class Database {

    private static ArrayList<User> users = new ArrayList<>();
    private static String dataBaseIn;

    public static void addUser(User user) throws userValidationException, userNotFoundException {
    }

    public static User createUser(String username, String password) {
        String errorMessage1 = "Your username cannot contain '<', '>', or ','.";
        String errorMessage2 = "Your username is already exists.";
        String errorMessage3 = "Your password  cannot contain '<', '>', or ','.";

        if (username.contains("<") || username.contains(">") || username.contains(",")) {
            System.out.println(errorMessage1);
            return null;
        } else if (password.contains("<") || password.contains(">") || password.contains(",")) {
            System.out.println(errorMessage3);
            return null;
        } else if (searchUser(username) != null) {
            System.out.println(errorMessage2);
            return null;
        }
        User newUser = new User(username, password);
        users.add(newUser);
        return newUser;
    }

    public boolean removeUser(String username) {
        for (User user: users) {
            if (user.getUsername().equals(username)) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public static User searchUser(String username) {
        if (users == null) {
            return null;
        }
        for (User user: users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public static boolean userNameValidation(String username) {
        String errorMessage1 = "Your username cannot contain '<', '>', or ','.";
        String errorMessage2 = "Your username is already exists.";

        if (username.contains("<") || username.contains(">") || username.contains(",")) {
            System.out.println(errorMessage1);
            return false;
        }
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(username)) {
                System.out.println(errorMessage2);
                return false;
            }
        }
        return true;
    }

    public static boolean passwordValidation(String password) {
        String errorMessage1 = "Your password cannot contain '<', '>', or ','.";

        if (password.contains("<") || password.contains(">") || password.contains(",")) {
            System.out.println(errorMessage1);
            return false;
        }
        return true;
    }

    public static boolean loginCheck(String username, String password) {
        for (int i = 0; i < users.size(); i++) {
            if (username.equals(users.get(i).getUsername())) {
                if (users.get(i).getPassword().equals(password)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void writeFile(String fileName ) throws FileNotFoundException {
        FileOutputStream fos = new FileOutputStream(fileName, false);
        PrintWriter pw = new PrintWriter(fos);
        for (User user: users) {
            pw.println(user);
        }
        pw.close();
    }

    public static void readFile(String fileName) throws FileNotFoundException {
        FileReader fr = new FileReader(fileName);
        BufferedReader bfr = new BufferedReader(fr);
        try {
            String line = bfr.readLine();
            while (line != null) {
                users.add(new User(line));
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
        return;
    }


}
