import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;

/**
 * Client class communicates with the Server Class, and
 * handles input and output through GUI's built with JComponent.
 *
 * @author L19 Team 1
 * @version April 29, 2024
 */

public class ClientGUI extends JComponent implements ClientGUIInterface, Runnable {
    private final int portNumber; // port number, default is 4242

    private static final String MENU_OPTIONS = "\nWelcome to our program!";
    private static final String LOGIN_OPTION = "Type \"1\" to login.";
    private static final String SIGNUP_OPTION = "Type \"2\" to create a new account.";
    private static final String INPUT_DATABASE_OPTION = "Type \"3\" to import database.";
    private static final String OUTPUT_DATABASE_OPTION = "Type \"4\" to output database.";
    private static final String EXIT_OPTION = "Type \"0\" to exit.";
    private static final String GOODBYE_MESSAGE = "Thank you for using our program!";
    private static final String USERNAME_PROMPT = "Type your username: ";
    private static final String PASSWORD_PROMPT = "Type your password: ";
    private static final String LOGIN_SUCCESS_MESSAGE = "You have successfully logged in!";
    private static final String LOGIN_FAILED_MESSAGE = "Login failed! Returning to main menu.";
    private static final String SIGNUP_SUCCESS_MESSAGE = "You have successfully signed up!";
    private static final String SIGNUP_FAILED_MESSAGE = "Sign up failed! Returning to main menu.";
    private static final String ADD_FRIEND_OPTION = "Type \"1\" to add a friend.";
    private static final String CREATE_POST_OPTION = "Type \"2\" to create a post.";
    private static final String VIEW_POST_OPTION = "Type \"3\" to view your feed (your friends posts).";
    private static final String BLOCK_USER_OPTION = "Type \"4\" to block a user.";
    private static final String VIEW_MY_POSTS_OPTION = "Type \"5\" to view your own posts.";
    private static final String FILENAME_PROMPT = "Type the database filename.";
    private static final String ADD_FRIEND_PROMPT = "Type the username you want to add as a friend: ";
    private static final String ADD_FRIEND_SUCCESS_MESSAGE = "Successfully added friend!";
    private static final String BLOCK_USER_PROMPT = "Type the username you want to block: ";
    private static final String BLOCK_USER_SUCCESS_MESSAGE = "Successfully blocked user!";
    private static final String CREATE_POST_PROMPT = "Type message here: ";
    private static final String CREATE_POST_SUCCESS_MESSAGE = "Successfully posted!";
    private static final String VIEW_UPVOTES_OPTION = "Type \"1\" to view the number of upvotes.";
    private static final String VIEW_DOWNVOTES_OPTION = "Type \"2\" to view the number of downvotes.";
    private static final String POST_UPVOTE_OPTION = "Type \"3\" to upvote this post.";
    private static final String POST_DOWNVOTE_OPTION = "Type \"4\" to downvote this post.";
    private static final String VIEW_COMMENTS_OPTION = "Type \"5\" to view a comment.";
    private static final String COMMENT_OPTION = "Type \"6\" to comment on this post.";
    private static final String VIEW_DIFFERENT_POST_OPTION = "Type \"7\" to view another post.";
    private static final String DELETE_POST_OPTION = "Type \"8\" to delete this post.";
    private static final String LOGOUT_OPTION = "Type \"0\" to log out.";
    private static final String LOGOUT_SUCCESS_MESSAGE = "Successfully logged out.";
    private static final String COMMENT_UPVOTE_OPTION = "Type \"3\" to upvote this comment.";
    private static final String COMMENT_DOWNVOTE_OPTION = "Type \"4\" to downvote this comment.";
    private static final String VIEW_DIFFERENT_COMMENT_OPTION = "Type \"5\" to view another comment.";
    private static final String DELETE_COMMENT_OPTION = "Type \"6\" to delete this comment.";
    private static final String UPVOTE_POST_SUCCESS_MESSAGE = "Successfully upvoted post!";
    private static final String DOWNVOTE_POST_SUCCESS_MESSAGE = "Successfully downvoted post!";
    private static final String UPVOTE_COMMENT_SUCCESS_MESSAGE = "Successfully upvoted comment!";
    private static final String DOWNVOTE_COMMENT_SUCCESS_MESSAGE = "Successfully downvoted comment!";
    private static final String CREATE_COMMENT_SUCCESS_MESSAGE = "Successfully commented.";
    private static final String CREATE_COMMENT_PROMPT = "Type message here: ";

    private Image image; // the canvas
    private JTextField usernameField;
    private JTextField passwordField;
    private JButton loginButton;
    private JButton signupButton;
    private JLabel messageLabel;
    private JTextField fileNameField;
    private JButton inputDatabaseButton;
    private JButton outputDatabaseButton;
    private ClientGUI client;
    private JFrame frame;
    private PrintWriter writer;
    private BufferedReader reader;

    private JTextField frame2UsernameField;
    private JButton frame2AddFriendButton;
    private JButton frame2BlockUserButton;
    private JTextField frame2PostField;
    private JButton frame2CreatePostButton;
    private JButton frame2ViewFeedButton;
    private JButton frame2ViewMyPostsButton;
    private JButton frame2LogoutButton;
    private JLabel frame2MessageLabel;
    private JLabel frame3PostContent;
    private JLabel frame3Poster;
    private JLabel frame3Upvotes;
    private JLabel frame3Downvotes;

    private JButton frame3UpvoteButton;
    private JButton frame3DownvoteButton;
    private JButton frame3CommentButton;
    private JTextField frame3CommentField;
    private JButton frame3DeleteButton;
    private JButton frame3ViewNextPostButton;
    private JButton frame3ViewCommentButton;
    private JButton frame3HideButton;
    private JButton frame3BackButton;


    private JLabel frame4Upvotes;
    private JLabel frame4Downvotes;

    private JButton frame4UpvoteButton;
    private JButton frame4DownvoteButton;
    private JButton frame4DeleteButton;
    private JButton frame4ViewNextCommentButton;
    private JButton frame4BackButton;

    private boolean viewingMyPosts = false; // if the user is trying to view their own posts, this is is true
    // when they are viewing friend's posts, this is false.

    ActionListener actionListener = new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent ae) {
            if (ae.getSource() == loginButton) {
                String username = usernameField.getText().toLowerCase();
                String password = passwordField.getText();

                writer.write("LOGIN");
                writer.println();
                writer.write(username);
                writer.println();
                writer.write(password);
                writer.println();
                writer.flush();
                try {
                    String serverResponse = reader.readLine(); //Receive from server "LOGIN_SUCCESS" or {error_message}
                    if (serverResponse.equals("LOGIN_SUCCESS")) {
                        frame.setVisible(false);
                        frame = createFrame2();
                    } else {
                        // serverResponse looks like "Username does not exist" or "Incorrect password".
                        //System.out.println(serverResponse);
                        ClientGUI.this.messageLabel.setText(serverResponse);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == signupButton) {
                String username = usernameField.getText().toLowerCase();
                String password = passwordField.getText();

                writer.write("SIGNUP");
                writer.println();
                writer.write(username);
                writer.println();
                writer.write(password);
                writer.println();
                writer.flush();
                try {

                    //     String serverResponse = "SIGNUP_SUCCESS";
                    String serverResponse = reader.readLine(); // this is "SIGNUP_SUCCESS" or "{some error}"

                    ClientGUI.this.messageLabel.setText(serverResponse);
                    // serverResponse could be "Username already exists" or "invalid characters.".
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (ae.getSource() == inputDatabaseButton) {
                String filename = fileNameField.getText();
                writer.write("INPUT_DATABASE");
                writer.println();
                writer.write(filename);
                writer.println();
                writer.flush();
                try {
                    String serverResponse = reader.readLine();
                    ClientGUI.this.messageLabel.setText(serverResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == outputDatabaseButton) {
                String filename = fileNameField.getText();
                writer.write("OUTPUT_DATABASE");
                writer.println();
                writer.write(filename);
                writer.println();
                writer.flush();
                try {
                    String serverResponse = reader.readLine();
                    ClientGUI.this.messageLabel.setText(serverResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame2AddFriendButton) {
                String username = ClientGUI.this.frame2UsernameField.getText().toLowerCase();
                writer.write("ADD_FRIEND"); // Send to server "ADD_FRIEND", "{username}"
                writer.println();
                writer.write(username);
                writer.println();
                writer.flush();

                try {
                    String serverResponse = reader.readLine(); // Receive from server "ADD_FRIEND_SUCCESS" or {error_message}

                    ClientGUI.this.frame2MessageLabel.setText(serverResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame2BlockUserButton) {
                String username = ClientGUI.this.frame2UsernameField.getText().toLowerCase();
                writer.write("BLOCK_USER"); // Send to server "BLOCK_USER", "{username}"
                writer.println();
                writer.write(username);
                writer.println();
                writer.flush();

                try {
                    String serverResponse = reader.readLine(); // Receive from server "BLOCK_USER_SUCCESS" or {error_message}

                    ClientGUI.this.frame2MessageLabel.setText(serverResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame2CreatePostButton) {
                String postText = ClientGUI.this.frame2PostField.getText();
                writer.write("CREATE_POST"); //Send to server "CREATE_POST", "{message}"
                writer.println();
                writer.write(postText);
                writer.println();
                writer.flush();

                try {
                    String serverResponse = reader.readLine(); // Receive from server "ADD_FRIEND_SUCCESS" or {error_message}

                    ClientGUI.this.frame2MessageLabel.setText(serverResponse);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame2ViewFeedButton || ae.getSource() == frame2ViewMyPostsButton ||
                    ae.getSource() == frame3ViewNextPostButton || ae.getSource() == frame4BackButton ||
                    ae.getSource() == frame4DeleteButton) {
                if (ae.getSource() == frame2ViewFeedButton) {
                    viewingMyPosts = false;
                } else if (ae.getSource() == frame2ViewMyPostsButton) {
                    viewingMyPosts = true;
                } else if (ae.getSource() == frame4DeleteButton) {
                    writer.write("DELETE_COMMENT");
                    writer.println();
                    writer.flush();
                    frame.setVisible(false);
                    frame = createFrame2();
                }

                if (viewingMyPosts) {
                    writer.write("VIEW_MY_POSTS");
                    writer.println();
                    writer.flush();

                } else {
                    writer.write("VIEW_POST");
                    writer.println();
                    writer.flush();
                }

                try {
                    String serverResponse = reader.readLine();
                    if (serverResponse.equals("VIEW_POST_SUCCESS") || serverResponse.equals("VIEW_MY_POSTS_SUCCESS")) {
                        frame.setVisible(false);
                        String postMessage = reader.readLine(); // Receive from server "{postMessage}"
                        String poster = reader.readLine(); // Receive from server "{poster}" (the username who posted.)

                        writer.write("GET_POST_UPVOTES");
                        writer.println();
                        writer.flush();

                        //int upvotes = Integer.parseInt(reader.readLine());
                        String upvotes = reader.readLine();

                        writer.write("GET_POST_DOWNVOTES");
                        writer.println();
                        writer.flush();
                        String downvotes = reader.readLine();

                        frame = createFrame3(postMessage, poster, upvotes, downvotes, viewingMyPosts);
                    } else {
                        frame2MessageLabel.setText(serverResponse);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }


            } else if (ae.getSource() == frame3CommentButton) {

                String postText = ClientGUI.this.frame3CommentField.getText();
                writer.write("CREATE_COMMENT"); //Send to server "CREATE_POST", "{message}"
                writer.println();
                String commentMessage = frame3CommentField.getText();
                writer.write(commentMessage);
                writer.println();
                writer.flush();

                try {
                    String serverResponse = reader.readLine(); // Receive from server "CREATE_COMMENT_SUCCESS" or {error_message}

                    // ClientGUI.this.frame3MessageLabel.setText(serverResponse); // there is no place to store this info at the moment.
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame3UpvoteButton) {

                writer.write("UPVOTE_POST");
                writer.println();
                writer.flush();


                writer.write("GET_POST_UPVOTES");

                writer.println();
                writer.flush();

                try {
                    String upvotes = reader.readLine();
                    frame3Upvotes.setText(upvotes);
                } catch (Exception e) {
                    e.printStackTrace();
                }


            } else if (ae.getSource() == frame3DownvoteButton) {

                writer.write("DOWNVOTE_POST");
                writer.println();
                writer.flush();


                writer.write("GET_POST_DOWNVOTES");

                writer.println();
                writer.flush();

                try {
                    String downvotes = reader.readLine();
                    frame3Downvotes.setText(downvotes);
                } catch (Exception e) {
                    e.printStackTrace();
                }


            } else if (ae.getSource() == frame3ViewCommentButton || ae.getSource() == frame4ViewNextCommentButton) {
                writer.write("VIEW_COMMENT");
                writer.println();
                writer.flush();

                try {
                    String serverResponse = reader.readLine();
                    if (!serverResponse.equals("VIEW_COMMENT_SUCCESS")) {
                        System.out.println("There are no comments on this post.");
                    } else {

                        String commentMessage = reader.readLine(); // Receive from server "{commentMessage}"
                        String commenter = reader.readLine(); // Receive from server "{commenter}"
                        serverResponse = reader.readLine();
                        boolean canDelete;
                        canDelete = serverResponse.equals("CAN_DELETE");

                        // get Downvotes
                        writer.write("GET_COMMENT_UPVOTES");
                        writer.println();
                        writer.flush();

                        String upvotes = reader.readLine();
                        System.out.printf("Upvotes: %s\n", upvotes);

                        // get Downvotes
                        writer.write("GET_COMMENT_DOWNVOTES");
                        writer.println();
                        writer.flush();

                        String downvotes = reader.readLine();
                        System.out.printf("Downvotes: %s\n", downvotes);

                        frame.setVisible(false);
                        frame = createFrame4(commentMessage, commenter, upvotes, downvotes, canDelete);

                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else if (ae.getSource() == frame3DeleteButton) {

                writer.write("DELETE_POST");
                writer.println();
                writer.flush();
                frame.setVisible(false);
                frame = createFrame2();

            } else if (ae.getSource() == frame3HideButton) {

                writer.write("HIDE_POST");
                writer.println();
                writer.flush();
                frame.setVisible(false);
                frame = createFrame2();

            } else if (ae.getSource() == frame3BackButton) {
                frame.setVisible(false);
                frame = createFrame2();
            } else if (ae.getSource() == frame2LogoutButton) {
                frame.setVisible(false);
                frame = createFrame1();
            } else if (ae.getSource() == frame4UpvoteButton) {

                writer.write("UPVOTE_COMMENT");
                writer.println();
                writer.flush();


                writer.write("GET_COMMENT_UPVOTES");

                writer.println();
                writer.flush();

                try {
                    String upvotes = reader.readLine();
                    frame4Upvotes.setText(upvotes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (ae.getSource() == frame4DownvoteButton) {

                writer.write("DOWNVOTE_COMMENT");
                writer.println();
                writer.flush();


                writer.write("GET_COMMENT_DOWNVOTES");

                writer.println();
                writer.flush();

                try {
                    String downvotes = reader.readLine();
                    frame4Downvotes.setText(downvotes);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.printf("Error. Action from %s is not caught!\n", ae.getSource());
            }
        }
    };

    public ClientGUI(int portNumber) {
        this.portNumber = portNumber;
    }


    public void run() {

        // initialize server
        Socket socket = null;
        reader = null;
        writer = null;
        try {
            socket = new Socket("localhost", portNumber);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        writer.write("Beginning program.");
        writer.println();
        writer.flush();

        // Construct and display GUI 1.
        this.frame = createFrame1();
    }

    public JFrame createFrame1() {
        /*
        Gui representation fo the following actions:
        Welcome to our program!
        Type "0" to exit.
        Type "1" to login.
        Type "2" to create a new account.
        Type "3" to import database.
        Type "4" to output database.
         */
        JFrame frame = new JFrame("GUI Frame 1");

        Container content = frame.getContentPane();
        content.setLayout(new BorderLayout());

        loginButton = new JButton("Log in");
        loginButton.addActionListener(actionListener);
        signupButton = new JButton("Create a new user");
        signupButton.addActionListener(actionListener);
        inputDatabaseButton = new JButton("Import Database");
        inputDatabaseButton.addActionListener(actionListener);
        outputDatabaseButton = new JButton("Output Database");
        outputDatabaseButton.addActionListener(actionListener);


        usernameField = new JTextField(20);
        passwordField = new JTextField(20);

        JLabel usernameLabel = new JLabel("Username: ");
        JLabel passwordLabel = new JLabel("Password: ");

        JLabel fileNameLabel = new JLabel("Database File Name: ");
        fileNameField = new JTextField(20);

        JPanel panelLoginInfo = new JPanel();
        panelLoginInfo.add(usernameLabel);
        panelLoginInfo.add(usernameField);
        panelLoginInfo.add(passwordLabel);
        panelLoginInfo.add(passwordField);
        panelLoginInfo.add(loginButton);
        panelLoginInfo.add(signupButton);
        panelLoginInfo.setLayout(new GridLayout(3, 2));
        content.add(panelLoginInfo, BorderLayout.NORTH);

        messageLabel = new JLabel("");


        JPanel bottomRowPanel = new JPanel();
        bottomRowPanel.add(inputDatabaseButton);
        bottomRowPanel.add(outputDatabaseButton);


        JPanel fileNamePanel = new JPanel();
        fileNamePanel.add(fileNameLabel);
        fileNamePanel.add(fileNameField);


        JPanel bottomPanel = new JPanel();
        bottomPanel.add(messageLabel);
        bottomPanel.add(fileNamePanel);
        bottomPanel.add(bottomRowPanel);

        bottomPanel.setLayout(new GridLayout(3, 1));

        content.add(bottomPanel, BorderLayout.SOUTH);


        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        return frame;
    }

    public JFrame createFrame2() {
        /*
        Type "1" to add a friend.
        Type "2" to create a post.
        Type "3" to view your feed (your friends posts).
        Type "4" to block a user.
        Type "5" to view your own posts.
        Type "0" to log out.
         */

        JFrame frame = new JFrame("GUI Frame 2");
        Container content = frame.getContentPane();
        content.setLayout(new BorderLayout());

        JLabel frame2UsernameLabel = new JLabel("Username: ");
        frame2UsernameField = new JTextField(20);
        frame2AddFriendButton = new JButton("Add Friend");
        frame2AddFriendButton.addActionListener(actionListener);
        frame2BlockUserButton = new JButton("Block User");
        frame2BlockUserButton.addActionListener(actionListener);

        JPanel frame2UsernameActions = new JPanel();
        frame2UsernameActions.add(frame2AddFriendButton);
        frame2UsernameActions.add(frame2BlockUserButton);

        JLabel frame2PostLabel = new JLabel("Post: ");
        frame2PostField = new JTextField(20);
        frame2CreatePostButton = new JButton("Create Post");
        frame2CreatePostButton.addActionListener(actionListener);

        frame2ViewFeedButton = new JButton("View Feed");
        frame2ViewFeedButton.addActionListener(actionListener);
        frame2ViewMyPostsButton = new JButton("My Posts");
        frame2ViewMyPostsButton.addActionListener(actionListener);
        frame2LogoutButton = new JButton("Log Out");
        frame2LogoutButton.addActionListener(actionListener);


        JPanel frame2Row1 = new JPanel();
        frame2Row1.add(frame2UsernameLabel);
        frame2Row1.add(frame2UsernameField);
        frame2Row1.add(frame2UsernameActions);
        frame2Row1.setLayout(new GridLayout(1, 3));


        JPanel frame2Row2 = new JPanel();
        frame2Row2.add(frame2PostLabel);
        frame2Row2.add(frame2PostField);
        frame2Row2.add(frame2CreatePostButton);

        frame2Row2.setLayout(new GridLayout(1, 3));

        frame2MessageLabel = new JLabel("");

        JPanel frame2Row4 = new JPanel();
        frame2Row4.add(frame2ViewFeedButton);
        frame2Row4.add(frame2ViewMyPostsButton);
        frame2Row4.add(frame2LogoutButton);

        JPanel frame2Panel = new JPanel();

        frame2Panel.add(frame2Row1);
        frame2Panel.add(frame2Row2);
        frame2Panel.add(frame2MessageLabel);
        frame2Panel.add(frame2Row4);


        frame2Panel.setLayout(new GridLayout(4, 1));

        content.add(frame2Panel, BorderLayout.CENTER);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        return frame;
    }

    public JFrame createFrame3(String postMessage, String poster, String upvotes, String downvotes, boolean isMyPost) {
        JFrame frame;

        frame = new JFrame("Frame 3 - View Post");

        Container content = frame.getContentPane();

        frame3CommentButton = new JButton("Add New Comment");
        frame3UpvoteButton = new JButton("╱╲");
        frame3DownvoteButton = new JButton("╲╱");
        frame3ViewCommentButton = new JButton("View A Comment");
        frame3DeleteButton = new JButton("Delete");
        frame3HideButton = new JButton("Hide");
        frame3ViewNextPostButton = new JButton("View Next Post");
        frame3BackButton = new JButton("Back to Profile");


        frame3CommentButton.addActionListener(actionListener);
        frame3UpvoteButton.addActionListener(actionListener);
        frame3DownvoteButton.addActionListener(actionListener);
        frame3ViewCommentButton.addActionListener(actionListener);
        frame3DeleteButton.addActionListener(actionListener);
        frame3HideButton.addActionListener(actionListener);
        frame3ViewNextPostButton.addActionListener(actionListener);
        frame3BackButton.addActionListener(actionListener);


        frame3PostContent = new JLabel(postMessage);
        JLabel frame3PosterLabel = new JLabel("Username:");
        frame3Poster = new JLabel(poster);
        JLabel frame3UpvotesLabel = new JLabel("Upvotes:");
        frame3Upvotes = new JLabel(upvotes);
        JLabel frame3DownvotesLabel = new JLabel("Downvotes:");
        frame3Downvotes = new JLabel(downvotes);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1));

        JPanel descriptionPanel = new JPanel();
        descriptionPanel.add(frame3PosterLabel);
        descriptionPanel.add(frame3UpvotesLabel);
        descriptionPanel.add(frame3DownvotesLabel);
        descriptionPanel.add(frame3Poster);
        descriptionPanel.add(frame3Upvotes);
        descriptionPanel.add(frame3Downvotes);
        descriptionPanel.setLayout(new GridLayout(2, 3));

        JPanel backPanel = new JPanel();
        backPanel.add(frame3BackButton);
        backPanel.add(new JLabel(""));
        backPanel.add(new JLabel(""));
        backPanel.setLayout(new GridLayout(1, 3));
        topPanel.add(backPanel);
        topPanel.add(frame3PostContent);

        content.add(topPanel, BorderLayout.NORTH);

        JPanel actionsPanel = new JPanel();
        actionsPanel.add(new JLabel(""));
        actionsPanel.add(frame3UpvoteButton);
        actionsPanel.add(frame3DownvoteButton);
        actionsPanel.add(frame3ViewCommentButton);
        if (isMyPost) {
            actionsPanel.add(frame3DeleteButton);
        } else {
            actionsPanel.add(frame3HideButton);
        }
        actionsPanel.add(frame3ViewNextPostButton);
        actionsPanel.setLayout(new GridLayout(2, 3));


        JPanel commentPanel = new JPanel();

        JLabel frame3CommentLabel = new JLabel("Comment: ");
        frame3CommentField = new JTextField(20);

        commentPanel.add(frame3CommentLabel);
        commentPanel.add(frame3CommentField);
        commentPanel.add(frame3CommentButton);
        commentPanel.setLayout(new GridLayout(1, 3));


        JPanel bottomPanel = new JPanel();
        bottomPanel.add(descriptionPanel);
        bottomPanel.add(actionsPanel);
        bottomPanel.add(commentPanel);
        bottomPanel.setLayout(new GridLayout(3, 1));

        content.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
        return frame;
    }

    public JFrame createFrame4(String commentMessage, String commenter, String upvotes, String downvotes, boolean canDelete) {

        JFrame frame;

        frame = new JFrame("News Feed APP");

        Container content = frame.getContentPane();


        frame4ViewNextCommentButton = new JButton("View Next Comment");
        frame4UpvoteButton = new JButton("╱╲");
        frame4DownvoteButton = new JButton("╲╱");
        frame4DeleteButton = new JButton("Delete Comment");
        frame4BackButton = new JButton("Back to Posts");

        frame4UpvoteButton.addActionListener(actionListener);
        frame4DownvoteButton.addActionListener(actionListener);
        frame4DeleteButton.addActionListener(actionListener);
        frame4ViewNextCommentButton.addActionListener(actionListener);
        frame4BackButton.addActionListener(actionListener);


        JLabel frame4CommentContent = new JLabel(commentMessage);
        JLabel frame4CommenterLabel = new JLabel("Username:");
        JLabel frame4Commenter = new JLabel(commenter);
        JLabel frame4UpvotesLabel = new JLabel("Upvotes:");
        frame4Upvotes = new JLabel(upvotes);
        JLabel frame4DownvotesLabel = new JLabel("Downvotes:");
        frame4Downvotes = new JLabel(downvotes);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1));

        JPanel descriptionPanel = new JPanel();
        descriptionPanel.add(frame4CommenterLabel);
        descriptionPanel.add(frame4UpvotesLabel);
        descriptionPanel.add(frame4DownvotesLabel);
        descriptionPanel.add(frame4Commenter);
        descriptionPanel.add(frame4Upvotes);
        descriptionPanel.add(frame4Downvotes);
        descriptionPanel.setLayout(new GridLayout(2, 3));

        JPanel exitPanel = new JPanel();
        exitPanel.add(frame4BackButton);
        exitPanel.add(new JLabel(""));
        if (canDelete) {
            exitPanel.add(frame4DeleteButton);
        } else {
            exitPanel.add(new JLabel(""));
        }
        exitPanel.setLayout(new GridLayout(1, 3));
        topPanel.add(exitPanel);
        topPanel.add(frame4CommentContent);

        content.add(topPanel, BorderLayout.NORTH);

        JPanel actionsPanel = new JPanel();
        actionsPanel.add(frame4ViewNextCommentButton);
        actionsPanel.add(frame4UpvoteButton);
        actionsPanel.add(frame4DownvoteButton);
        actionsPanel.setLayout(new GridLayout(1, 3));


        JPanel bottomPanel = new JPanel();
        bottomPanel.add(descriptionPanel);
        bottomPanel.add(actionsPanel);
        bottomPanel.setLayout(new GridLayout(3, 1));

        content.add(bottomPanel, BorderLayout.SOUTH);

        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);

        return frame;
    }

    public static void main(String[] args) {
        // this is to test the client on its own.
        try {
            Thread t2 = new Thread(new ClientGUI(4242));
            t2.start();
        } catch (Exception e) {
            System.out.println("Server is not running!");
        }
    }
}
