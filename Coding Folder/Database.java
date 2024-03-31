import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Database {

    private ArrayList<User> users = new ArrayList<User>();
    private String search;
    private String dataBaseIn;

    public Database(ArrayList<User> users, String dataBaseIn) {
        this.users = users;
        this.dataBaseIn = dataBaseIn;
    }

    public void addUser(User user) throws userValidationException, userNotFoundException {
        String message1 = "The username you entered is not valid.";
        String message2 = "The username you entered is not exist.";
        if (userNameValidation(user.getUsername())) {
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getUsername().equals(user.getUsername())) {
                    users.add(user);
                } else {
                    throw new userNotFoundException(message2);
                }
            }
        } else {
            throw new userValidationException(message1);
        }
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

    public User searchUser(String username) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(username)) {
                return users.get(i);
            }
        }
        return null;
    }

    public boolean userNameValidation(String username) {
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
