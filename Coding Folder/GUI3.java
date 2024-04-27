import javax.swing.*;
import java.awt.*;

public class GUI3 {

    public static void gui3() {

        JButton upvoteButton, downvoteButton, commentButton, deleteButton, hideButton, exitButton;
        JLabel postContent, poster, numberOfUpvote, numberOfDownvote, comment;

        JFrame frame;

        frame = new JFrame("News Feed APP");

        Container content = frame.getContentPane();

        upvoteButton = new JButton("upvote");
        downvoteButton = new JButton("downvote");
        commentButton = new JButton("add new comment");
        deleteButton = new JButton("delete");
        hideButton = new JButton("hide");
        exitButton = new JButton("exit");

        postContent = new JLabel("Need post here");
        poster = new JLabel("Need poster here");
        numberOfUpvote = new JLabel("Need number of upvote here");
        numberOfDownvote = new JLabel("Need number of downvote here");
        comment = new JLabel("Need to show exist comments here");

        JPanel panel1 = new JPanel();
        panel1.add(poster);
        panel1.add(postContent);
        panel1.add(numberOfUpvote);
        panel1.add(numberOfDownvote);
        panel1.setLayout(new GridLayout(2, 2));
        content.add(panel1, BorderLayout.NORTH);

        JPanel panel2 = new JPanel();
        panel2.add(comment);
        content.add(panel2, BorderLayout.CENTER);

        JPanel panel3 = new JPanel();
        panel3.add(upvoteButton);
        panel3.add(downvoteButton);
        panel3.add(commentButton);
        panel3.add(deleteButton);
        panel3.add(hideButton);
        panel3.add(exitButton);
        panel3.setLayout(new GridLayout(2, 3));
        content.add(panel3, BorderLayout.SOUTH);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        gui3();
    }

}
