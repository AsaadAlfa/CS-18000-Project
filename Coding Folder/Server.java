import java.io.*;
import java.net.*;

/**
 * Server class receives input from either client or clientGUI class, and manages
 * datbase objects such as datbase, posts, users, and comments.
 *
 * @author L19 Team 1
 * @version April 15, 2024
 */


public class Server implements Runnable {

    // declaring variable
    private static int portNumber = 4242;
    //private static final String PORT_ADDRESS = "localhost";

    boolean socketOpen = true;
    protected Thread runningThread = null;

    public Server(int portNumber) {
        Server.portNumber = portNumber;
    }

    public static void main(String[] args) {
        // this is to test the server on its own.
        Thread t1 = new Thread(new Server(4242));
        t1.start();
    }

    public void run() {
        // waiting for incoming requests after opening server connection
        synchronized (this) {
            this.runningThread = Thread.currentThread();
        }

        try {
            BufferedReader reader = null;
            PrintWriter writer = null;
            try {
                ServerSocket serverSocket = new ServerSocket(portNumber);
                System.out.println("Waiting for the client to connect...");
                Socket socket = serverSocket.accept(); // wait until the client connects
                System.out.println("Client connected!");
                // initialize reader and writer.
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


            String posterUsername = "error.";
            Post postToView = new Post("ERROR!");
            String commenterUsername = "ERROR.";
            Comment commentToView = new Comment(commenterUsername, "ERROR");

            while (true) {
                String clientInput = reader.readLine();
                System.out.println(clientInput);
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
                } else if (clientInput.equals("INPUT_DATABASE")) {
                    String filename = reader.readLine();
                    try {
                        database = new Database();
                        database.readFile(filename);
                        writer.write("INPUT_DATABASE_SUCCESS");
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }


                } else if (clientInput.equals("OUTPUT_DATABASE")) {
                    String filename = reader.readLine();
                    try {
                        database.writeFile(filename);
                        writer.write("OUTPUT_DATABASE_SUCCESS");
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
                        loggedInUser.setDatabase(database);
                        loggedInUser.addFriend(username);
                        writer.write("ADD_FRIEND_SUCCESS");
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        e.printStackTrace();
                        writer.write(String.format("Failed to add %s as a friend. Does that user exist?", username));
                        writer.println();
                        writer.flush();
                    }

                } else if (clientInput.equals("CREATE_POST")) {
                    // User wants to create a post.
                    String postMessage = reader.readLine();

                    loggedInUser.makePost(postMessage);
                    writer.write("CREATE_POST_SUCCESS");
                    writer.println();
                    writer.flush();

                } else if (clientInput.equals("VIEW_POST")) {


                    try {
                        assert loggedInUser != null;
                        postToView = loggedInUser.getRandomPost(database);
                        posterUsername = postToView.getPoster();
                        writer.write("VIEW_POST_SUCCESS");
                        writer.println();
                        writer.write(postToView.getText());
                        writer.println();
                        writer.write(posterUsername);
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }
                    System.out.println("EXITING THIS SELECTION!");
                } else if (clientInput.equals("VIEW_MY_POSTS")) {

                    try {
                        assert loggedInUser != null;
                        postToView = loggedInUser.getRandomMyPost();
                        posterUsername = postToView.getPoster();
                        writer.write("VIEW_MY_POSTS_SUCCESS");
                        writer.println();
                        writer.write(postToView.getText());
                        writer.println();
                        writer.write(posterUsername);
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }
                    System.out.println("EXITING THIS SELECTION!");
                } else if (clientInput.equals("GET_POST_UPVOTES")) {
                    int upvotes = postToView.getUpvotes();
                    String upvotesString = Integer.toString(upvotes);
                    System.out.println("THIS is running.");
                    System.out.printf("Upvotes: %s\n", upvotesString);
                    writer.write(upvotesString);
                    writer.println();
                    writer.flush();
                } else if (clientInput.equals("GET_POST_DOWNVOTES")) {
                    writer.write(String.valueOf(postToView.getDownvotes()));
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
                        writer.write("VIEW_COMMENT_SUCCESS");
                        writer.println();
                        writer.write(commentToView.getText());
                        writer.println();
                        writer.write(commenterUsername);
                        writer.println();
                        writer.flush();
                        if (loggedInUser.getUsername().equals(commenterUsername) || loggedInUser.getUsername().equals(posterUsername)) {
                            // sends CAN_DELETE
                            writer.write("CAN_DELETE");
                        } else {
                            writer.write("user_cannot_delete_this_comment");
                        }
                        writer.println();
                        writer.flush();
                    } catch (Exception e) {
                        writer.write(e.getMessage());
                        writer.println();
                        writer.flush();
                    }
                } else if (clientInput.equals("GET_COMMENT_UPVOTES")) {
                    writer.write(String.valueOf(commentToView.getUpvotes()));
                    writer.println();
                    writer.flush();

                } else if (clientInput.equals("GET_COMMENT_DOWNVOTES")) {
                    writer.write(String.valueOf(commentToView.getDownvotes()));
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
                } else if (clientInput.equals("DELETE_COMMENT")) {
                    postToView.removeComment(commentToView);
                } else if (clientInput.equals("DELETE_POST")) {
                    loggedInUser.deletePost(postToView);
                } else if (clientInput.equals("HIDE_POST")) {
                    postToView.addHiddenUser(loggedInUser.getUsername());
                }
            }
        } catch (Exception e) {
        }
    }
}
