import org.junit.Test;
import static org.junit.Assert.assertEquals;



// commentInterface test case

public class TestComment{
    @Test(timeout = 1000)
    public void TestGetUpVotesComment() {

        String post = "</Poster> amrita";
        post = post + "</Text> Amrita commented: My Post testing!";
        post = post + "</Upvoters> TestUser1, TestUser2, TestUser3, TestUser4, TestUser5";


        // creating a new object
        TestComment commentInterfaceTesting = new TestComment(post);

        // Set the input
        // Separate each input with a newline (\n).
        String upvoteInput = "AmritaUser1\n";
        // old count for upvote
        int oldCountU = commentInterfaceTesting.getUpVotesComment();
        commentInterfaceTesting.upvote(upvoteInput);
        // getting new upvote count
        int newUCount = commentInterfaceTesting.getUpVotesComment();
        assertEquals(newUCount, (oldCountU + 1));
}

    @Test(timeout = 1000)
    public void TestGetDownVotesComment() {

        String post = "</Poster> amrita";
        post = post + "</Text> Amrita commented: My Post testing!";
        post = post + "</Downvoters> TestUser6, TestUser7, TestUser8, TestUser9, TestUser10";

        // creating a new object
        TestComment commentInterfaceTesting = new TestComment(post);

        // Set the input
        // Separate each input with a newline (\n).

        String downvoteInput = "BobUser1\n";
        // old count for downvote
        int oldCountD = commentInterfaceTesting.getDownVotesComment();
        commentInterfaceTesting.downvote(downvoteInput);
        // getting new downvote count
        int newDCount = commentInterfaceTesting.getDownVotesComment();
        assertEquals(newDCount, (oldCountD + 1));
    }

}
