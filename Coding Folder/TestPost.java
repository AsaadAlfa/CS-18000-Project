import org.junit.Test;
import static org.junit.Assert.assertEquals;



// commentInterface test case

public class TestPost{
    @Test(timeout = 1000)
    public void TestGetUpVotes() {

        String comment = "</Poster> amrita";
        comment = comment + "</Text> Amrita commented: My Post testing!";
        comment = comment + "</Upvoters> TestUser1, TestUser2, TestUser3, TestUser4, TestUser5";


        // creating a new object
        TestComment postInterfaceTesting = new TestComment(comment);

        // Set the input
        // Separate each input with a newline (\n).
        String upvoteInput = "AmritaUser1\n";
        // old count for upvote
        int oldCountUP = postInterfaceTesting.getUpVotesPost();
        postInterfaceTesting.upvote(upvoteInput);
        // getting new upvote count
        int newUCountP = postInterfaceTesting.getUpVotesPost();
        assertEquals(newUCountP, (oldCountUP + 1));
    }

    @Test(timeout = 1000)
    public void TestGetDownVotesComment() {

        String comment = "</Poster> amrita";
        comment = comment + "</Text> Amrita commented: My Post testing!";
        comment = comment + "</Downvoters> TestUser6, TestUser7, TestUser8, TestUser9, TestUser10";

        // creating a new object
        TestComment postInterfaceTesting = new TestComment(comment);

        // Set the input
        // Separate each input with a newline (\n).

        String downvoteInput = "BobUser1\n";
        // old count for downvote
        int oldCountD = postInterfaceTesting.getDownVotesPost();
        postInterfaceTesting.downvote(downvoteInput);
        // getting new downvote count
        int newDCount = postInterfaceTesting.getDownVotesPost();
        assertEquals(newDCount, (oldCountD + 1));
    }

    @Test(timeout = 1000)
    public void TestGetPostUpVoters() {

        String comment = "</Poster> amrita";
        comment = comment + "</Text> Amrita commented: My Post testing!";
        comment = comment + "</Upvoters> TestUser6, TestUser7, TestUser8, TestUser9, TestUser10";

        // creating a new object
        TestComment postInterfaceTesting = new TestComment(comment);

        // Set the input
        // Separate each input with a newline (\n).

        String upvotePInput = "BobUser1\n";
        // old count for upvote
        String oldCountUpstr = String.join(", ", postInterfaceTesting.getPostUpVoters());
        postInterfaceTesting.upvote(upvotePInput);
        // getting new upvote count
        String newDCountUpStr = String.join(", ", postInterfaceTesting.getPostUpVoters());
        assertEquals(newDCountUpStr, (oldCountUpstr + "," + upvotePInput));

    }

    @Test(timeout = 1000)
    public void TestGetPostDownVoters() {

        String comment = "</Poster> amrita";
        comment = comment + "</Text> Amrita commented: My Post testing!";
        comment = comment + "</Downvoters> TestUser6, TestUser7, TestUser8, TestUser9, TestUser10";

        // creating a new object
        TestComment postInterfaceTesting = new TestComment(comment);

        // Set the input
        // Separate each input with a newline (\n).

        String downvotePInput = "BobUser1\n";
        // old count for upvote
        String oldCountDstr = String.join(", ", postInterfaceTesting.getPostDownVoters());
        postInterfaceTesting.downvote(downvotePInput);
        // getting new upvote count
        String newDCountDStr = String.join(", ", postInterfaceTesting.getPostDownVoters());
        assertEquals(newDCountDStr, (oldCountDstr + "," + downvotePInput));

    }



}
