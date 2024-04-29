import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

/**
 * Test cases for persistence class
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */
public class PersistenceTest {
    @Test
    public void split_at_commas_test() {
        // tests Persistence.splitAtCommas();
        String severalMessages = "whatever,string2,in9pu8oaijsdfl89p2hl;asdfl;'./,sdajlfsadlf,";
        ArrayList<String> strings = Persistence.splitAtCommas(severalMessages);
        assertEquals("whatever", strings.get(0));
        assertEquals("string2", strings.get(1));
        assertEquals("in9pu8oaijsdfl89p2hl;asdfl;'./", strings.get(2));
        assertEquals("sdajlfsadlf", strings.get(3));
    }

    @Test
    public void split_comments_test() {
        // tests Persistence.splitComments();
        String commentOneString = "<Comment><Poster>jgilhart</Poster><Text>I love you!!</Text><Upvoters>dithi,prof_duinsmore,asijojfa,</Upvoters><Downvoters>obama,</Downvoters></Comment>";
        String commentTwoString = "<Comment><Poster>this_is_my_awesome_username</Poster><Text>I hate you!!</Text><Upvoters>joasif,ajdsoifjoa,asijojfa,</Upvoters><Downvoters>obama,</Downvoters></Comment>";
        String severalComments = "<Comments>";
        severalComments += commentOneString;
        severalComments += commentTwoString;
        severalComments += "</Comments>";
        ArrayList<Comment> comments = Persistence.splitComments(severalComments);
        assertEquals(commentOneString, comments.get(0).toString());
        assertEquals(commentTwoString, comments.get(1).toString());
    }

    @Test
    public void split_posts_test() {
        // tests Persistence.splitPosts();
        String postOneString = "<Post><Text>This is my first post!</Text><Upvoters>johnCena,taylorswift,obama,</Upvoters><Downvoters>rihanna,usera3,jsadfas,</Downvoters><Hidden></Hidden><Comments><Comment><Poster>taylors</Poster><Text>Congrats on your second post!</Text><Upvoters>taylorswift,</Upvoters><Downvoters></Downvoters></Comment></Comments></Post>";
        String postTwoString = "<Post><Text>This is my second post!</Text><Upvoters>johns,taylorswift,obama,</Upvoters><Downvoters>rihanna,usera3,jsadfas,</Downvoters><Hidden></Hidden><Comments><Comment><Poster>taylors</Poster><Text>Congrats on your second post!</Text><Upvoters>taylorswift,</Upvoters><Downvoters></Downvoters></Comment><Comment><Poster>this_is_my_username</Poster><Text>I hate you!!</Text><Upvoters>joasif,ajdsoifjoa,asijojfa,</Upvoters><Downvoters>obama,</Downvoters></Comment></Comments></Post>";
        String postThreeString = "<Post><Text>I love CS180!!!</Text><Upvoters>jgilhart,</Upvoters><Downvoters></Downvoters><Hidden></Hidden><Comments><Comment><Poster>jgilhart</Poster><Text>I do too, Prof D.</Text><Upvoters>Prof_DUNSMORE,</Upvoters><Downvoters></Downvoters></Comment></Comments></Post>";
        String severalPosts = "<Posts>";
        severalPosts += postOneString;
        severalPosts += postTwoString;
        severalPosts += "</Posts>";
        ArrayList<Post> posts = Persistence.splitPosts(severalPosts);
        assertEquals(postOneString, posts.get(0).toString());
        assertEquals(postTwoString, posts.get(1).toString());
    }
}
