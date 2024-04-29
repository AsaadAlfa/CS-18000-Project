import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

/**
 * Test cases for User class
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class UserTest {

    @Test
    public void get_username_test() {
        // checks that getUsername() function works as expected
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            assertEquals("jgilhart", jeremy.getUsername());
        } catch (Exception e) {
            fail("Unexpected error!");
        }

    }

    @Test
    public void get_password_test() {
        // checks that getPassword() function works as expected
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            assertEquals("12345678", jeremy.getPassword());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void get_posts_test() {
        // checks that getPosts() function works as expected
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            Post postOne = jeremy.makePost("I love CS180.");
            Post postTwo = jeremy.makePost("The eclipse was crazy!!!");
            assertEquals(postOne, jeremy.getPosts().get(0));
            assertEquals(postTwo, jeremy.getPosts().get(1));
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void make_post_test() {
        // checks that making a post behaves as expected.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            Post postOne = jeremy.makePost("I love CS180.");
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters></Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void delete_post_test() {
        // checks that deleting a post behaves as expected.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            Post post_one = jeremy.makePost("I love CS180.");
            jeremy.deletePost(post_one);
            assertEquals(new ArrayList<Post>(), jeremy.getPosts());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void upvote_post_test() {
        // checks that upvoting a post behaves as expected.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            Post postOne = jeremy.makePost("I love CS180.");
            jeremy.upvote(postOne);
            assertEquals("jgilhart", postOne.getUpvoters().get(0));
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters>jgilhart,</Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());
            dunsmore.upvote(postOne);
            assertEquals("Prof_DUNSMORE", postOne.getUpvoters().get(1));
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters>jgilhart,Prof_DUNSMORE,</Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());

        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void downvote_post_test() {
        // checks that downvoting a post behaves as expected.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            Post postOne = jeremy.makePost("I love CS180.");
            jeremy.downvote(postOne);
            assertEquals("jgilhart", postOne.getDownvoters().get(0));
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters></Upvoters><Downvoters>jgilhart,</Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());
            dunsmore.downvote(postOne);
            assertEquals("Prof_DUNSMORE", postOne.getDownvoters().get(1));
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters></Upvoters><Downvoters>jgilhart,Prof_DUNSMORE,</Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());

        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void upvote_comment_test() {
        // checks that upvoting a comment behaves as expected.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            Post postOne = jeremy.makePost("I love CS180.");
            Comment commentOne = dunsmore.commentOnPost(postOne, "I am glad you enjoy the class!");
            jeremy.upvote(commentOne);
            assertEquals("jgilhart", commentOne.getUpvoters().get(0));
            assertEquals("<Comment><Poster>Prof_DUNSMORE</Poster><Text>I am glad you enjoy the class!</Text><Upvoters>jgilhart,</Upvoters><Downvoters></Downvoters></Comment>", commentOne.toString());
            dunsmore.upvote(commentOne);
            assertEquals("Prof_DUNSMORE", commentOne.getUpvoters().get(1));
            assertEquals("<Comment><Poster>Prof_DUNSMORE</Poster><Text>I am glad you enjoy the class!</Text><Upvoters>jgilhart,Prof_DUNSMORE,</Upvoters><Downvoters></Downvoters></Comment>", commentOne.toString());

        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void downvote_comment_test() {
        // checks that downvoting a comment behaves as expected
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            Post postOne = jeremy.makePost("I love CS180.");
            Comment commentOne = dunsmore.commentOnPost(postOne, "I am glad you enjoy the class!");
            jeremy.downvote(commentOne);
            assertEquals("jgilhart", commentOne.getDownvoters().get(0));
            assertEquals("<Comment><Poster>Prof_DUNSMORE</Poster><Text>I am glad you enjoy the class!</Text><Upvoters></Upvoters><Downvoters>jgilhart,</Downvoters></Comment>", commentOne.toString());
            dunsmore.downvote(commentOne);
            assertEquals("Prof_DUNSMORE", commentOne.getDownvoters().get(1));
            assertEquals("<Comment><Poster>Prof_DUNSMORE</Poster><Text>I am glad you enjoy the class!</Text><Upvoters></Upvoters><Downvoters>jgilhart,Prof_DUNSMORE,</Downvoters></Comment>", commentOne.toString());

        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void hide_post_test() {
        // this adds a user to a list of people who cannot see this post.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            Post postOne = jeremy.makePost("I love CS180.");
            dunsmore.hidePost(postOne);
            assertEquals("Prof_DUNSMORE", postOne.getHiddenUsers().get(0));
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void block_user_test_1() {
        // this attempts to block a user.
        Database database = new Database();
        User jeremy = null;
        try {
            jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            jeremy.blockUser("Prof_DUNSMORE");
            assertEquals("Prof_DUNSMORE", jeremy.getBlockedUsers().get(0));
        } catch (Exception e) {
            fail("Unexpected error!");
        }
        try {
            jeremy.blockUser("Dithi123");
        } catch (Exception e) {
            assertEquals("This user does not exist!", e.getMessage());
        }

    }


    @Test
    public void block_user_test_2() {
        // this attempts to block a user who is friends with me..
        Database database = new Database();
        User jeremy = null;
        try {
            jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            dunsmore.addFriend(jeremy.getUsername());
            jeremy.blockUser("Prof_DUNSMORE");
            assertEquals("Prof_DUNSMORE", jeremy.getBlockedUsers().get(0));
            assertEquals(0, dunsmore.getFriends().size());
        } catch (Exception e) {
            fail("Unexpected error!");
        }


    }

    @Test
    public void remove_friend_test_1() {
        // this attempts to remove a friend that exists.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            jeremy.addFriend("Prof_DUNSMORE");
            assertEquals("Prof_DUNSMORE", jeremy.getFriends().get(0));
            jeremy.removeFriend("Prof_DUNSMORE");
            assertEquals(new ArrayList<String>(), jeremy.getFriends());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }


    @Test
    public void add_friend_test_1() {
        // this attempts to add a friend from the database.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            jeremy.addFriend("Prof_DUNSMORE");
            assertEquals("Prof_DUNSMORE", jeremy.getFriends().get(0));
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void add_friend_test_2() {
        // this attempts to add a friend that does not exist.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            jeremy.addFriend("Prof_DUNSMORE");
            fail("Expected an error when adding a nonexistent username as friend!");
        } catch (Exception e) {
            assertEquals("This user does not exist!", e.getMessage());
        }
    }

    @Test
    public void add_friend_test_3() {
        // this attempts to add a friend that has blocked the original user.
        Database database = new Database();
        User jeremy = null;
        try {
            jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "IUSUCKS");
            dunsmore.blockUser("jgilhart");
            jeremy.addFriend("Prof_DUNSMORE");
            fail("Expected an error!");
        } catch (Exception e) {
            assertEquals("You cannot befriend \"Prof_DUNSMORE\", as they have blocked you!", e.getMessage());

        }
        assertEquals(new ArrayList<String>(), jeremy.getFriends());
    }
}
