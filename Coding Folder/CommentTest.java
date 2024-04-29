import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

/**
 * Test cases for Comment.java
 *
 * @author L19 Team 1
 * @version April 15, 2024
 */
public class CommentTest {
    @Test
    public void new_comment_test_1() {
        // tests creating new comment and comment to string.
        Comment commentOne = new Comment("jgilhart", "I agree with this post!");
        assertEquals("<Comment><Poster>jgilhart</Poster><Text>I agree with this post!</Text><Upvoters></Upvoters><Downvoters></Downvoters></Comment>", commentOne.toString());
    }

    @Test
    public void new_comment_test_2() {
        // tests creating a comment on a post.
        Comment commentOne = new Comment("jgilhart", "I agree with this post!");
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = dunsmore.makePost("I have an opinion!");
            Comment commentTwo = jeremy.commentOnPost(postOne, "I agree with this post!");
            assertEquals(commentOne.toString(), commentTwo.toString());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void new_comment_test_3() {
        // tests that < and > are removed from comments.
        Comment commentOne = new Comment("jgilhart", "This <m<es<sage< i<>s <har<><><d t<>o <re<><><>ad!");
        Comment commentTwo = new Comment("jgilhart", "This message is hard to read!");
        assertEquals(commentOne.toString(), commentTwo.toString());

    }

    @Test
    public void comment_persistence_test() {
        try {
            String commentAsString = "<Comment><Poster>jgilhart</Poster><Text>I agree with this post!</Text><Upvoters>Prof_DUNSMORE,</Upvoters><Downvoters>dithi,</Downvoters></Comment>";
            Comment commentOne = new Comment(commentAsString);
            assertEquals(commentAsString, commentOne.toString());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void upvote_test() {
        // tests direct and indirect calls to add upvote to comment.
        // also checks getUpvoters() and getUpvotes()
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = dunsmore.makePost("I have an opinion!");
            Comment commentOne = jeremy.commentOnPost(postOne, "I agree with this post!");
            commentOne.upvote("Prof_DUNSMORE");
            jeremy.upvote(commentOne);
            assertEquals("Prof_DUNSMORE", commentOne.getUpvoters().get(0));
            assertEquals("jgilhart", commentOne.getUpvoters().get(1));
            assertEquals(2, commentOne.getUpvotes());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }

    @Test
    public void downvote_test() {
        // tests direct and indirect calls to add downvote to comment.
        // also checks getDownvoters() and getDownvotes()
        Database database = new Database();
        try {
            User jeremy = database.createUser("jgilhart", "12345678");
            User dunsmore = database.createUser("Prof_DUNSMORE", "boilerUP!");
            Post postOne = dunsmore.makePost("I have an opinion!");
            Comment commentOne = jeremy.commentOnPost(postOne, "I agree with this post!");
            dunsmore.downvote(commentOne);
            commentOne.downvote(jeremy.getUsername());
            assertEquals("Prof_DUNSMORE", commentOne.getDownvoters().get(0));
            assertEquals("jgilhart", commentOne.getDownvoters().get(1));
            assertEquals(2, commentOne.getDownvotes());
        } catch (Exception e) {
            fail("Unexpected error!");
        }
    }
}
