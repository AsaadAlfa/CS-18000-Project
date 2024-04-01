import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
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

    public boolean removeUser(User user) {
        for (int i = 0; i < users.size(); i++) {
            if (user.getUsername().equals(users.get(i).getUsername())) {
                users.remove(user);
                return true;
            }
        }
        return false;
    }

    public static User searchUser(String username) {
        System.out.println("running");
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

    public boolean passwordValidation(String password) {
        String errorMessage1 = "Your password cannot contain '<', '>', or ','.";

        if (password.contains("<") || password.contains(">") || password.contains(",")) {
            System.out.println(errorMessage1);
            return false;
        }
        return true;
    }

    public boolean loginCheck(String username, String password) {
        for (int i = 0; i < users.size(); i++) {
            if (username.equals(users.get(i).getUsername())) {
                if (users.get(i).getPassword().equals(password)) {
                    return true;
                }
            }
        }
        return false;
    }
}
