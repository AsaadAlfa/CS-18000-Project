import java.io.*;
import java.util.ArrayList;

/**
 * Database Class manages collection of user objects.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class Database implements DatabaseInterface {

    private final ArrayList<User> users;

    public Database() {
        this.users = new ArrayList<>();

    }
    // NEED TO ADD
    // ADD FRIEND
    //CREATE_POST
//VIEW_POST
//BLOCKEDUSER

    public User createUser(String username, String password) throws UsernameAlreadyExistsException, InvalidCharactersException {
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
        User newUser = new User(username, password, this);
        users.add(newUser);
        return newUser;
    }

    public boolean removeUser(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                users.remove(user);
                return true;
            }
        }
        System.out.println("Username never existed!");
        return false;
    }

    public User searchUser(String username) {
        if (users == null) {
            return null;
        }
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }


    public User login(String username, String password) throws LoginFailedException {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                if (user.getPassword().equals(password)) {
                    return user;
                }
                throw new LoginFailedException("Incorrect password!");
            }
        }
        throw new LoginFailedException(String.format("An account with the username \"%s\" does not exist!", username));
    }

    public void writeFile(String fileName) throws FileNotFoundException {
        FileOutputStream fos = new FileOutputStream(fileName, false);
        PrintWriter pw = new PrintWriter(fos);
        for (User user : users) {
            pw.println(user);
        }
        pw.close();
    }

    public void readFile(String fileName) throws FileNotFoundException {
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
    }


}
