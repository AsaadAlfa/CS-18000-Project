import java.io.*;
import java.util.ArrayList;

public class Database {

    private static ArrayList<User> users = new ArrayList<>();
    private static String dataBaseIn;

    public static User createUser(String username, String password) throws UsernameAlreadyExistsException, InvalidCharactersException {
        String errorMessage1 = "Your username cannot contain '<', '>', or ','.";
        String errorMessage2 = String.format("An account with the username \"%s\" already exists.", username);
        String errorMessage3 = "Your password cannot contain '<', '>', or ','.";

        if (username.contains("<") || username.contains(">") || username.contains(",")) {
            throw new InvalidCharactersException(errorMessage1);
        } else if (password.contains("<") || password.contains(">") || password.contains(",")) {
            throw new InvalidCharactersException(errorMessage3);
        } else if (searchUser(username) != null) {
            throw new UsernameAlreadyExistsException(errorMessage2);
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
        System.out.println("Username never existed!");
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


    public static User login(String username, String password) throws LoginFailedException {
        for (User user: users) {
            if (user.getUsername().equals(username)) {
                if (user.getPassword().equals(password)) {
                    return user;
                }
                throw new LoginFailedException("Incorrect password!");
            }
        }
        throw new LoginFailedException(String.format("An account with the username \"%s\" does not exist!",username));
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
