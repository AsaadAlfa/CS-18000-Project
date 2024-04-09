import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class DatabaseTest {
    @Test
    public void create_user_test_1() {
        // this attempts to create a user that already exists, and catch the error.
        try {
            User jeremy = Database.createUser("jgilhart", "12345678");
            User dunsmore = Database.createUser("Prof_DUNSMORE", "IUSUCKS");
            User jeremy2 = Database.createUser("jgilhart", "myPassword");
            fail("Expected an UsernameAlreadyExistsException");
        } catch (UsernameAlreadyExistsException e) {
            assertEquals("An account with the username \"jgilhart\" already exists.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }
    @Test
    public void create_user_test_2() {
        // this attempts to create two new users, and should do so successfully.
        try {
            User newUser1 = Database.createUser("newUser1", "12345678");
            User newUser2 = Database.createUser("newUser2", "IUSUCKS");
            System.out.println(newUser1);
            assertEquals("<User><Username>newUser1</Username><Password>12345678</Password><Friends></Friends><Blocked></Blocked><Posts></Posts></User>", newUser1.toString());
            assertEquals("<User><Username>newUser2</Username><Password>IUSUCKS</Password><Friends></Friends><Blocked></Blocked><Posts></Posts></User>", newUser2.toString());
        } catch (UsernameAlreadyExistsException e) {
            fail("Unexpected UsernameAlreadyExistsException");
        } catch (Exception e) {
            fail("Unexpected error.");

        }
    }
    @Test
    public void create_user_test_3() {
        // this attempts to create a user with an invalid username, and throws an error.
        try {
            User myInvalidUsername = Database.createUser("<>myUsername<>", "12345678");
            fail("Expected an InvalidCharactersException message for invalid username!");
        } catch (InvalidCharactersException e) {
            assertEquals("Your username cannot contain '<', '>', or ','.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected error.");

        }
    }
    @Test
    public void create_user_test_4() {
        // this attempts to create a user with an invalid password, and throws an error.
        try {
            User myInvalidPassword = Database.createUser("myUsername", ",,,,");
            fail("Expected an InvalidCharactersException message for invalid username!");
        } catch (InvalidCharactersException e) {
            assertEquals("Your password cannot contain '<', '>', or ','.", e.getMessage());
        } catch (Exception e) {
            fail("Unexpected error.");
        }
    }
    @Test
    public void login_test_1() {
        // this attempts to create two new users, and should do so successfully.
        try {
            User newUser6 = Database.createUser("newUser6", "12345678");
            newUser6 = null;
            newUser6 = Database.login("newUser6", "12345678");
            assertEquals("<User><Username>newUser6</Username><Password>12345678</Password><Friends></Friends><Blocked></Blocked><Posts></Posts></User>", newUser6.toString());
        } catch (Exception e) {
            fail("Unexpected exception.");
        }
    }
    @Test
    public void login_test_2() {
        // this attempts to login to an account that does not exist, and throws an error.
        try {
            User newUser7 = Database.createUser("newUser7", "12345678");
            newUser7 = null;
            User newUser8 = Database.login("newUser8", "IUsucks");
            fail("Expected a LoginFailedException for incorrect username.");
        } catch (Exception e) {
            assertEquals("An account with the username \"newUser8\" does not exist!",e.getMessage());
        }
    }
    @Test
    public void login_test_3() {
        // this attempts to login to an account with the wrong password, and throws an error.
        try {
            User newUser9 = Database.createUser("newUser9", "12345678");
            newUser9 = null;
            newUser9 = Database.login("newUser9", "password");
            fail("Expected a LoginFailedException for incorrect password.");
        } catch (Exception e) {
            assertEquals("Incorrect password!",e.getMessage());
        }
    }
}
