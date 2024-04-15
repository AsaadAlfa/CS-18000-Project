import java.io.*;
import java.net.*;
/**
 * news feed
 *
 * @author L19 Team 1
 * @version April 15, 2024
 */

public class Server implements Runnable {

    // declaring variable
    private static final int PORT_NUM = 4242;
    private static final String PORT_ADDRESS = "localhost";

    boolean socketOpen = true;
    protected Thread runningThread = null;

    public void run() {
        // waiting for incoming requests after opening server connection
        synchronized (this) {
            this.runningThread = Thread.currentThread();
        }

        try {
            BufferedReader reader = null;
            PrintWriter writer = null;
            try {
                ServerSocket serverSocket = new ServerSocket(4242);
                System.out.println("Waiting for the client to connect...");
                Socket socket = serverSocket.accept(); // wait until the client connects
                System.out.println("Client connected!");
                // initialize reader and writer.
                socket = serverSocket.accept();
                reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                writer = new PrintWriter(socket.getOutputStream());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


            Database database = new Database();

            User loggedInUser = null;

            // this runs as long as the program is running.
            // this main menu prompt occurs as long as the user
            // is not logged in.

            String clientInput = reader.readLine();

            String posterUsername = "error.";
            Post postToView = new Post("ERROR!");
            String commenterUsername = "ERROR.";
            Comment commentToView = new Comment(commenterUsername, "ERROR");

            while (true) {
                if (clientInput.equals("EXIT")) {
                    return;
                } else if (clientInput.equals("LOGIN")) {
                    // user wants to log in.
                    String username = reader.readLine();
                    String password = reader.readLine();

                    try {
                        loggedInUser = database.login(username, password);
                        writer.write("LOGIN_SUCCESS");
                        writer.println();
                        writer.flush();
                    } catch (LoginFailedException e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }


                } else if (clientInput.equals("SIGNUP")) {
                    //user wants to create a new account.
                    String username = reader.readLine();
                    String password = reader.readLine();

                    try {
                        database.createUser(username, password);
                        writer.write("SIGNUP_SUCCESS");
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }
                } else if (clientInput.equals("ADD_FRIEND")) {
                    // User wants to add a friend.

                    String username = reader.readLine();
                    try {
                        loggedInUser.addFriend(username);
                        writer.write("ADD_FRIEND_SUCCESS");
                    } catch (Exception e) {
                        writer.write("e.getMessage");
                    }

                } else if (clientInput.equals("CREATE_POST")) {
                    // User wants to create a post.
                    String postMessage = reader.readLine();

                    loggedInUser.makePost(postMessage);
                    writer.write("CREATE_POST_SUCCESS");

                } else if (clientInput.equals("VIEW_POST")) {
                    posterUsername = loggedInUser.getRandomFriend();
                    User posterObj = database.searchUser(posterUsername);
                    postToView = new Post("ERROR!");
                    try {
                        postToView = posterObj.getRandomPost();
                    } catch (Exception e) {
                        postToView = new Post("An error has occurred. Your friend " + e.getMessage());
                    }

                    writer.write(postToView.getText());
                    writer.println();
                    writer.write(posterUsername);
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("GET_POST_UPVOTES")) {
                    writer.write(postToView.getUpvotes());
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("GET_POST_DOWNVOTES")) {
                    writer.write(postToView.getDownvotes());
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("UPVOTE_POST")) {
                    loggedInUser.upvote(postToView);

                } else if (clientInput.equals("DOWNVOTE_POST")) {
                    loggedInUser.downvote(postToView);

                } else if (clientInput.equals("VIEW_COMMENT")) {
                    try {
                        commentToView = postToView.getComment();
                        commenterUsername = commentToView.getPoster();

                    } catch (Exception e) {
                        commentToView = new Comment("INVALID COMMENT", e.getMessage());
                        commenterUsername = commentToView.getPoster();
                    }
                } else if (clientInput.equals("GET_COMMENT_UPVOTES")) {
                    writer.write(commentToView.getUpvotes());
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("GET_COMMENT_DOWNVOTES")) {
                    writer.write(commentToView.getDownvotes());
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("UPVOTE_COMMENT")) {
                    loggedInUser.upvote(commentToView);

                } else if (clientInput.equals("DOWNVOTE_COMMENT")) {
                    loggedInUser.downvote(commentToView);
                } else if (clientInput.equals("CREATE_COMMENT")) {
                    String commentMessage = reader.readLine();
                    loggedInUser.commentOnPost(postToView, commentMessage);
                    writer.write("CREATE_COMMENT_SUCCESS");
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("BLOCK_USER")) {
                    String username = reader.readLine();
                    try {
                        loggedInUser.blockUser(username);
                        writer.write("BLOCK_USER_SUCCESS");
                        writer.println();
                        writer.flush();
                    } catch (UserNotFoundException e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }

                }
            }
        } catch (Exception e) {
            return;
        }
    }
}
