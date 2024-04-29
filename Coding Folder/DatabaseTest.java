import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test cases for database
 *
 * @author L19 Team 1
 * @version April 15, 2024
 */
public class DatabaseTest {
    @Test
    public void create_user_test_1() {
        // this attempts to create a user that already exists, and catch the error.
        Database database = new Database();
        try {
            database.createUser("jgilhart", "12345678");
            database.createUser("Prof_DUNSMORE", "IUSUCKS");
            database.createUser("jgilhart", "myPassword");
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
        Database database = new Database();
        try {
            User newUser1 = database.createUser("newUser1", "12345678");
            User newUser2 = database.createUser("newUser2", "IUSUCKS");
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
        Database database = new Database();
        try {
            database.createUser("<>myUsername<>", "12345678");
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
        Database database = new Database();
        try {
            database.createUser("myUsername", ",,,,");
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
        Database database = new Database();
        try {
            database.createUser("newUser6", "12345678");
            User newUser6 = database.login("newUser6", "12345678");
            assertEquals("<User><Username>newUser6</Username><Password>12345678</Password><Friends></Friends><Blocked></Blocked><Posts></Posts></User>", newUser6.toString());
        } catch (Exception e) {
            fail("Unexpected exception.");
        }
    }

    @Test
    public void login_test_2() {
        // this attempts to login to an account that does not exist, and throws an error.
        Database database = new Database();
        try {
            database.createUser("newUser7", "12345678");
            database.login("newUser8", "IUsucks");
            fail("Expected a LoginFailedException for incorrect username.");
        } catch (Exception e) {
            assertEquals("An account with the username \"newUser8\" does not exist!", e.getMessage());
        }
    }

    @Test
    public void login_test_3() {
        // this attempts to login to an account with the wrong password, and throws an error.
        Database database = new Database();
        try {
            database.createUser("newUser9", "12345678");
            database.login("newUser9", "password");
            fail("Expected a LoginFailedException for incorrect password.");
        } catch (Exception e) {
            assertEquals("Incorrect password!", e.getMessage());
        }
    }

    @Test
    public void search_test_1() {
        // searches for an existing user and returns that user's profile.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            assertEquals(jeremy, database.searchUser("jgilhart"));
        } catch (Exception e) {
            String message = String.format("Unexpected exception thrown! %s", e.getMessage());
            fail(message);
        }
    }

    @Test
    public void search_test_2() {
        // searches for a does-not-exist user and returns null.
        Database database = new Database();
        try {
            database.createUser("jgilhart", "12345678");
            assertNull(database.searchUser("professor_dunsmore"));
        } catch (Exception e) {
            String message = String.format("Unexpected exception thrown! %s", e.getMessage());
            fail(message);
        }
    }

    @Test
    public void read_write_test_1() {
        // writes and reads from the database.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");

            //Comment myComment = new Comment("Me too, Prof Dunsmore!");
            jeremy.addFriend("Prof_DUNSMORE");
            Post newPost = dunsmore.makePost("I love CS180!!!");
            jeremy.upvote(newPost);
            Comment jeremyComment = jeremy.commentOnPost(newPost, "I do too, Prof D.");
            dunsmore.upvote(jeremyComment);
            database.writeFile("test_output.txt");
            database.readFile("test_output.txt");
            User jeremy_new_session = database.login("jgilhart", "12345678");
            User dunsmore_new_session = database.login("Prof_DUNSMORE", "IUSUCKS");
            assertEquals(jeremy, jeremy_new_session);
            assertEquals(dunsmore, dunsmore_new_session);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    @Test
    public void full_database_test_1() {
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            User dithi = database.createUser("dithi", "boilerUP!");

            jeremy.addFriend("Prof_DUNSMORE");
            Post newPost = dunsmore.makePost("I love CS180!!!");
            jeremy.upvote(newPost);
            dithi.upvote(newPost);
            Comment jeremyComment = jeremy.commentOnPost(newPost, "I do <>too, Prof D.");
            dunsmore.downvote(jeremyComment);
            dithi.downvote(jeremyComment);
            Comment dithiComment = dithi.commentOnPost(newPost, "I am the<><><>< TA, of course I>>>> love it!");
            dunsmore.upvote(dithiComment);
            dithi.upvote(dithiComment);
            jeremy.downvote(dithiComment);
            dithi.hidePost(newPost);

            newPost = dunsmore.makePost("Class is cancelled<><><><><>!!!");
            dunsmore.upvote(newPost);
            jeremy.upvote(newPost);
            dithiComment = dithi.commentOnPost(newPost, "NOOOO! I a<><><><><>m so sad :(");
            jeremyComment = jeremy.commentOnPost(newPost, "I'll take a day off!");
            dithi.upvote(dithiComment);
            jeremy.upvote(jeremyComment);
            dunsmore.upvote(dithiComment);
            jeremy.upvote(jeremyComment);
            dunsmore.downvote(jeremyComment);

            database.writeFile("output.txt");
            database.readFile("output.txt");

            User jeremy_new_session = database.login("jgilhart", "12345678");
            User dunsmore_new_session = database.login("Prof_DUNSMORE", "IUSUCKS");
            User dithi_new_session = database.login("dithi", "boilerUP!");
            assertEquals(jeremy.toString(), jeremy_new_session.toString());
            assertEquals(dithi.toString(), dithi_new_session.toString());
            assertEquals(dunsmore.toString(), dunsmore_new_session.toString());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
