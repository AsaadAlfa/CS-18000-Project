import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

/**
 * PostTest Class tests funcionality of Post.java
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class PostTest {
    @Test
    public void new_post_test_1() {
        // Create a post.
        Post post = new Post("This class is awesome!");
        assertEquals("<Post><Text>This class is awesome!</Text><Upvoters></Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", post.toString());
    }

    @Test
    public void new_post_test_2() {
        // Create a post from persistent data.
        Post post = new Post("<Post><Text>This class is awesome!</Text><Upvoters></Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", true);
        assertEquals("This class is awesome!", post.getText());
    }

    @Test
    public void new_post_test_3() {
        // Create a post from a user.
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
    public void new_post_test_4() {
        // tests that < and > are removed from posts.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            Post postOne = jeremy.makePost("This <m<es<sage< i<>s <har<><><d t<>o <re<><><>ad!");
            assertEquals("This message is hard to read!", postOne.getText());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void add_comment_test() {
        Post postOne = new Post("That basketball game was hard to watch.");
        Comment commentOne = new Comment("jgilhart", "I agree!");
        postOne.addComment(commentOne);
        assertEquals(String.format("<Post><Text>That basketball game was hard to watch.</Text><Upvoters></Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments>%s</Comments></Post>", commentOne), postOne.toString());

    }

    @Test
    public void upvote_test() {
        // checks upvote functionality on post using Post.upvote(String username) method directly,
        // and calling indirectly through user.upvote(Post post)
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = jeremy.makePost("I love CS180.");
            jeremy.upvote(postOne);
            postOne.upvote(dunsmore.getUsername());
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters>jgilhart,Prof_DUNSMORE,</Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());
            assertEquals(2, postOne.getUpvotes());
            ArrayList<String> expectedUpvoters = new ArrayList<>();
            expectedUpvoters.add("jgilhart");
            expectedUpvoters.add("Prof_DUNSMORE");
            assertEquals(expectedUpvoters, postOne.getUpvoters());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void get_upvotes_test() {
        // checks upvote functionality on post using Post.upvote(String username) method directly,
        // and calling indirectly through user.upvote(Post post)
        Database database = new Database();
        try {
            Post post = new Post("NEW POST TEXT!!");
            assertEquals(0, post.getUpvotes());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void downvote_test() {
        // checks upvote functionality on post using Post.upvote(String username) method directly,
        // and calling indirectly through user.upvote(Post post)
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = jeremy.makePost("I love CS180.");
            jeremy.downvote(postOne);
            postOne.downvote(dunsmore.getUsername());
            assertEquals("<Post><Text>I love CS180.</Text><Upvoters></Upvoters><Downvoters>jgilhart,Prof_DUNSMORE,</Downvoters><Hidden></Hidden><Comments></Comments></Post>", postOne.toString());
            assertEquals(2, postOne.getDownvotes());
            ArrayList<String> expectedDownvoters = new ArrayList<>();
            expectedDownvoters.add("jgilhart");
            expectedDownvoters.add("Prof_DUNSMORE");
            assertEquals(expectedDownvoters, postOne.getDownvoters());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void get_string_test() {
        Post postOne = new Post("I love CS180.");
        assertEquals("I love CS180.", postOne.getText());
    }

    @Test
    public void get_comments_test() {
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = jeremy.makePost("I love CS180.");
            dunsmore.commentOnPost(postOne, "I am glad you feel that way.");
            jeremy.commentOnPost(postOne, "I mean it!");
            Comment commentOne = new Comment("Prof_DUNSMORE", "I am glad you feel that way.");
            Comment commentTwo = new Comment("jgilhart", "I mean it!");
            assertEquals(commentOne.toString(), postOne.getComments().get(0).toString());
            assertEquals(commentTwo.toString(), postOne.getComments().get(1).toString());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void hidden_users_test() {
        // tests getHiddenUsers() and addHiddenuser() method.
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            User dithi = database.createUser("dithi", "boilerUP!");
            Post postOne = jeremy.makePost("I hate CS180!!!");
            dunsmore.hidePost(postOne);
            postOne.addHiddenUser(dithi.getUsername());
            assertEquals(dunsmore.getUsername(), postOne.getHiddenUsers().get(0));
            assertEquals(dithi.getUsername(), postOne.getHiddenUsers().get(1));
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }
}
