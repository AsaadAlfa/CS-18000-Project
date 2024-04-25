import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
/* TODO:    replace all command-line output {System.out.print...} with a GUI display.

   TODO:    replace all scanner input {scanner.nextLine()} with a GUI selection.
 */
public class ClientGUI implements Runnable {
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

    private final Socket socket = null;
    private final BufferedReader reader = null;
    private final PrintWriter writer = null;

    public int portNumber;

    public static void main(String[] args) {
        // this is to test the client on its own.
        Thread t2 = new Thread(new ClientGUI(4242));
        t2.start();
    }

    public ClientGUI(int portNumber) {
        this.portNumber = portNumber;

    }
    public void run() {
        try {
            // initialize server
            Socket socket = null;
            BufferedReader reader = null;
            PrintWriter writer = null;
            try {
                socket = new Socket("localhost", portNumber);
                reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                writer = new PrintWriter(socket.getOutputStream());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            writer.write("Beginning program.");
            writer.println();
            writer.flush();

            Scanner scanner = new Scanner(System.in);
            boolean loggedIn = false; // the user is not logged in.
            while (true) {
                // this runs as long as the program is running.
                if (!loggedIn) {
                    GUI gui = new GUI();
                    String loginReturnVal = gui.loginPage();
                    System.out.println("ReturnVal is " + loginReturnVal);
                    // this main menu prompt occurs as long as the user
                    // is not logged in.

                    String userInput = mainMenu(scanner);
                    // userInput is 1, 2, or 0.

                    if (loginReturnVal.equals("0")) {
                        // user wants to exit.
                        writer.write("EXIT");
                        writer.println();
                        writer.flush();

                        System.out.println(GOODBYE_MESSAGE);
                        return;

                    } else if (loginReturnVal.equals("1")) {
                        // user wants to log in.
                        System.out.println(USERNAME_PROMPT);
//                        String username = scanner.nextLine();
                        String username = gui.getUsernameEntered();

                        System.out.println(PASSWORD_PROMPT);
//                        String password = scanner.nextLine();
                        String password = gui.getPasswordEntered();

                        //done
                        // prompts user for password and username from server
                        writer.write("LOGIN");
                        writer.println();
                        writer.write(username);
                        writer.println();
                        writer.write(password);
                        writer.println();
                        writer.flush();


                        String serverResponse = reader.readLine(); //Receive from server "LOGIN_SUCCESS" or {error_message}

                        if (serverResponse.equals("LOGIN_SUCCESS")) {
                            System.out.println(LOGIN_SUCCESS_MESSAGE);
                            loggedIn = true;
                        } else {
                            // serverResponse looks like "Username does not exist" or "Incorrect password".
                            System.out.println(serverResponse);
                            System.out.println(LOGIN_FAILED_MESSAGE);
                        }

                    } else if (loginReturnVal.equals("2")) {
                        //user wants to create a new account.

                        // prompts user for password and username from server
                        System.out.println(USERNAME_PROMPT);
//                        String username = scanner.nextLine();
                        String username = gui.getUsernameEntered();

                        System.out.println(PASSWORD_PROMPT);
//                        String password = scanner.nextLine();
                        String password = gui.getPasswordEntered();

                        // send to server
                        writer.write("SIGNUP");
                        writer.println();
                        writer.write(username);
                        writer.println();
                        writer.write(password);
                        writer.println();
                        writer.flush();

                        //     String serverResponse = "SIGNUP_SUCCESS";
                        String serverResponse = reader.readLine(); // this is "SIGNUP_SUCCESS" or "{some error}"

                        if (serverResponse.equals("SIGNUP_SUCCESS")) {
                            System.out.println(SIGNUP_SUCCESS_MESSAGE);
                        } else {
                            // serverResponse looks like "Username already exists" or "invalid characters.".
                            System.out.println(serverResponse);
                            System.out.println(SIGNUP_FAILED_MESSAGE);
                        }
                    } else if (loginReturnVal.equals("3")) {
                        System.out.println(FILENAME_PROMPT);
                        String filename = scanner.nextLine();
                        writer.write("INPUT_DATABASE");
                        writer.println();
                        writer.write(filename);
                        writer.println();
                        writer.flush();

                        String serverResponse = reader.readLine();
                        if (serverResponse.equals("INPUT_DATABASE_SUCCESS")) {
                            System.out.println("Successfully imported database.");
                        } else {
                            System.out.println(serverResponse);
                        }
                    } else if (loginReturnVal.equals("4")) {
                        System.out.println(FILENAME_PROMPT);
                        String filename = scanner.nextLine();
                        writer.write("OUTPUT_DATABASE");
                        writer.println();
                        writer.write(filename);
                        writer.println();
                        writer.flush();

                        String serverResponse = reader.readLine();
                        if (serverResponse.equals("OUTPUT_DATABASE_SUCCESS")) {
                            System.out.println("Successfully saved database.");
                        } else {
                            System.out.println(serverResponse);
                        }
                    }
                } else {
                    // loggedIn is true!!!
                    String userInput = loggedInSelection(scanner);
                    if (userInput.equals("1")) {
                        // User wants to add a friend.

                        // prompts user addFriend from server
                        System.out.println(ADD_FRIEND_PROMPT);
                        String username = scanner.nextLine();


                        writer.write("ADD_FRIEND"); // Send to server "ADD_FRIEND", "{username}"
                        writer.println();
                        writer.write(username);
                        writer.println();
                        writer.flush();


                        String serverResponse = reader.readLine(); // Receive from server "ADD_FRIEND_SUCCESS" or {error_message}

                        if (serverResponse.equals("ADD_FRIEND_SUCCESS")) {
                            System.out.println(ADD_FRIEND_SUCCESS_MESSAGE);
                        } else {
                            // serverResponse looks like "Username does not exist" or "this user has blocked you!".
                            System.out.println(serverResponse);
                        }

                    } else if (userInput.equals("2")) {
                        // User wants to create a post.
                        System.out.println(CREATE_POST_PROMPT);
                        String postMessage = scanner.nextLine();

                        writer.write("CREATE_POST"); //Send to server "CREATE_POST", "{message}"
                        writer.println();
                        writer.write(postMessage);
                        writer.println();
                        writer.flush();


                        String serverResponse = reader.readLine(); // looks like "CREATE_POST_SUCCESS" or "{error message}"

                        if (serverResponse.equals("CREATE_POST_SUCCESS")) {
                            System.out.println(CREATE_POST_SUCCESS_MESSAGE);
                        } else {
                            // serverResponse looks like "error.".
                            System.out.println(serverResponse);
                        }

                    } else if (userInput.equals("3")) {
                        // User wants to view posts.
                        boolean viewPosts = true;
                        while (viewPosts) {

                            // Send to server "VIEW_POST"

                            writer.write("VIEW_POST");
                            writer.println();
                            writer.flush();

                            String message = reader.readLine();
                            if (!message.equals("VIEW_POST_SUCCESS")) {
                                System.out.println("Unable to find posts.");
                                System.out.println(message);
                                break;
                            }

                            String postMessage = reader.readLine(); // Receive from server "{postMessage}"
                            String poster = reader.readLine(); // Receive from server "{poster}" (the username who posted.)

                            boolean viewThisPost = true;
                            while (viewThisPost) {
                                System.out.printf("Post: %s%n", postMessage);
                                System.out.printf("User: %s%n", poster);
                                userInput = postSelection(scanner, false);
                                if (userInput.equals("0")) {
                                    viewPosts = false;
                                    viewThisPost = false;
                                } else if (userInput.equals("1")) {
                                    // user wants to see how many upvotes.
                                    writer.write("GET_POST_UPVOTES");
                                    writer.println();
                                    writer.flush();

                                    int upvotes = Integer.parseInt(reader.readLine());

                                    System.out.printf("Number of upvotes: %d\n", upvotes);


                                } else if (userInput.equals("2")) {
                                    // user wants to see how many downvotes.
                                    writer.write("GET_POST_DOWNVOTES");
                                    writer.println();
                                    writer.flush();

                                    int downvotes = Integer.parseInt(reader.readLine());

                                    System.out.printf("Number of downvotes: %d\n", downvotes);

                                } else if (userInput.equals("3")) {
                                    // user wants to upvote.
                                    writer.write("UPVOTE_POST");
                                    writer.println();
                                    writer.flush();

                                    System.out.println(UPVOTE_POST_SUCCESS_MESSAGE);

                                } else if (userInput.equals("4")) {
                                    // user wants to downvote.

                                    writer.write("DOWNVOTE_POST");
                                    writer.println();
                                    writer.flush();

                                    System.out.println(DOWNVOTE_POST_SUCCESS_MESSAGE);

                                } else if (userInput.equals("5")) {
                                    // user wants to view a comment.
                                    boolean viewComments = true;
                                    while (viewComments) {
                                        writer.write("VIEW_COMMENT");
                                        writer.println();
                                        writer.flush();

                                        String serverResponse = reader.readLine();
                                        if (!serverResponse.equals("VIEW_COMMENT_SUCCESS")) {
                                            System.out.println("There are no comments on this post.");
                                            break;
                                        }


                                        String commentMessage = reader.readLine(); // Receive from server "{commentMessage}"
                                        String commenter = reader.readLine(); // Receive from server "{commenter}"
                                        message = reader.readLine();
                                        boolean canDelete;
                                        if (message.equals("CAN_DELETE")) {
                                            canDelete = true;
                                        } else {
                                            canDelete = false;
                                        }
                                        boolean viewThisComment = true;
                                        while (viewThisComment) {
                                            System.out.println(String.format("Comment: %s", commentMessage));
                                            System.out.printf("commenter: %s%n", commenter);
                                            userInput = commentSelection(scanner, canDelete);
                                            if (userInput.equals("0")) {
                                                viewComments = false;
                                                viewThisComment = false;
                                            } else if (userInput.equals("1")) {
                                                // user wants to see how many upvotes.
                                                writer.write("GET_COMMENT_UPVOTES");
                                                writer.println();
                                                writer.flush();

                                                String upvotes = reader.readLine();
                                                System.out.printf("Upvotes: %s\n", upvotes);

                                            } else if (userInput.equals("2")) {
                                                // user wants to see how many downvotes.
                                                writer.write("GET_COMMENT_DOWNVOTES");
                                                writer.println();
                                                writer.flush();

                                                String downvotes = reader.readLine();
                                                System.out.printf("Downvotes: %s\n", downvotes);

                                            } else if (userInput.equals("3")) {
                                                // user wants to upvote.
                                                writer.write("UPVOTE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                System.out.println(UPVOTE_COMMENT_SUCCESS_MESSAGE);

                                            } else if (userInput.equals("4")) {
                                                // user wants to downvote.
                                                writer.write("DOWNVOTE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                System.out.println(DOWNVOTE_COMMENT_SUCCESS_MESSAGE);
                                            } else if (userInput.equals("5")) {
                                                // user wants to view another comment.
                                                viewThisComment = false;
                                            } else if (userInput.equals("6") && canDelete) {
                                                // user wants to delete comment
                                                writer.write("DELETE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                viewThisComment = false;
                                            }
                                        }
                                    }


                                } else if (userInput.equals("6")) {
                                    // user wants to create a comment
                                    System.out.println(CREATE_COMMENT_PROMPT);
                                    String commentMessage = scanner.nextLine();

                                    writer.write("CREATE_COMMENT"); //Send to server "CREATE_COMMENT", "{message}"
                                    writer.println();
                                    writer.write(commentMessage);
                                    writer.println();
                                    writer.flush();


                                    String serverResponse = reader.readLine(); // looks like "CREATE_COMMENT_SUCCESS" or "{error message}"

                                    if (serverResponse.equals("CREATE_COMMENT_SUCCESS")) {
                                        System.out.println(CREATE_COMMENT_SUCCESS_MESSAGE);
                                    } else {
                                        // serverResponse looks like "error.".
                                        System.out.println(serverResponse);
                                    }

                                } else if (userInput.equals("7")) {
                                    //user wants to view a different post.
                                    viewThisPost = false;
                                }
                            }
                        }
                    } else if (userInput.equals("4")) {
                        // User wants to block a user.

                        System.out.println(BLOCK_USER_PROMPT);
                        String username = scanner.nextLine();

                        writer.write("BLOCK_USER");
                        writer.println();
                        writer.write(username);
                        writer.println();
                        writer.flush();




                        String serverResponse = reader.readLine(); //Receive from server "BLOCK_USER_SUCCESS" or {error_message}

                        if (serverResponse.equals("BLOCK_USER_SUCCESS")) {
                            System.out.println(BLOCK_USER_SUCCESS_MESSAGE);
                        } else {
                            // serverResponse looks like "Username does not exist".
                            System.out.println(serverResponse);
                        }
                    } else if (userInput.equals("5")) {
                        // user wants to view their own posts.
                        // User wants to view posts.
                        boolean viewPosts = true;
                        while (viewPosts) {

                            // Send to server "VIEW_MY_POSTS"

                            writer.write("VIEW_MY_POSTS");
                            writer.println();
                            writer.flush();

                            String message = reader.readLine();
                            if (!message.equals("VIEW_MY_POSTS_SUCCESS")) {
                                System.out.println("Unable to find your posts.");
                                System.out.println(message);
                                break;
                            }

                            String postMessage = reader.readLine(); // Receive from server "{postMessage}"
                            String poster = reader.readLine(); // Receive from server "{poster}" (the username who posted.)

                            boolean viewThisPost = true;
                            while (viewThisPost) {
                                System.out.printf("Post: %s%n", postMessage);
                                System.out.printf("User: %s%n", poster);
                                userInput = postSelection(scanner, true); // delete option is flagged as available.
                                if (userInput.equals("0")) {
                                    viewPosts = false;
                                    viewThisPost = false;
                                } else if (userInput.equals("1")) {
                                    // user wants to see how many upvotes.
                                    writer.write("GET_POST_UPVOTES");
                                    writer.println();
                                    writer.flush();

                                    int upvotes = Integer.parseInt(reader.readLine());

                                    System.out.printf("Number of upvotes: %d\n", upvotes);


                                } else if (userInput.equals("2")) {
                                    // user wants to see how many downvotes.
                                    writer.write("GET_POST_DOWNVOTES");
                                    writer.println();
                                    writer.flush();

                                    int downvotes = Integer.parseInt(reader.readLine());

                                    System.out.printf("Number of downvotes: %d\n", downvotes);

                                } else if (userInput.equals("3")) {
                                    // user wants to upvote.
                                    writer.write("UPVOTE_POST");
                                    writer.println();
                                    writer.flush();

                                    System.out.println(UPVOTE_POST_SUCCESS_MESSAGE);

                                } else if (userInput.equals("4")) {
                                    // user wants to downvote.

                                    writer.write("DOWNVOTE_POST");
                                    writer.println();
                                    writer.flush();

                                    System.out.println(DOWNVOTE_POST_SUCCESS_MESSAGE);

                                } else if (userInput.equals("5")) {
                                    // user wants to view a comment.
                                    boolean viewComments = true;
                                    while (viewComments) {
                                        writer.write("VIEW_COMMENT");
                                        writer.println();
                                        writer.flush();

                                        String serverResponse = reader.readLine();
                                        if (!serverResponse.equals("VIEW_COMMENT_SUCCESS")) {
                                            System.out.println("There are no comments on this post.");
                                            break;
                                        }


                                        String commentMessage = reader.readLine(); // Receive from server "{commentMessage}"
                                        String commenter = reader.readLine(); // Receive from server "{commenter}"
                                        message = reader.readLine();
                                        boolean canDelete;
                                        if (message.equals("CAN_DELETE")) {
                                            canDelete = true;
                                        } else {
                                            canDelete = false;
                                        }
                                        boolean viewThisComment = true;
                                        while (viewThisComment) {
                                            System.out.println(String.format("Comment: %s", commentMessage));
                                            System.out.printf("commenter: %s%n", commenter);
                                            userInput = commentSelection(scanner, canDelete);
                                            if (userInput.equals("0")) {
                                                viewComments = false;
                                                viewThisComment = false;
                                            } else if (userInput.equals("1")) {
                                                // user wants to see how many upvotes.
                                                writer.write("GET_COMMENT_UPVOTES");
                                                writer.println();
                                                writer.flush();

                                                String upvotes = reader.readLine();
                                                System.out.printf("Upvotes: %s\n", upvotes);

                                            } else if (userInput.equals("2")) {
                                                // user wants to see how many downvotes.
                                                writer.write("GET_COMMENT_DOWNVOTES");
                                                writer.println();
                                                writer.flush();

                                                String downvotes = reader.readLine();
                                                System.out.printf("Downvotes: %s\n", downvotes);

                                            } else if (userInput.equals("3")) {
                                                // user wants to upvote.
                                                writer.write("UPVOTE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                System.out.println(UPVOTE_COMMENT_SUCCESS_MESSAGE);

                                            } else if (userInput.equals("4")) {
                                                // user wants to downvote.
                                                writer.write("DOWNVOTE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                System.out.println(DOWNVOTE_COMMENT_SUCCESS_MESSAGE);
                                            } else if (userInput.equals("5")) {
                                                // user wants to view another comment.
                                                viewThisComment = false;
                                            } else if (userInput.equals("6") && canDelete) {
                                                // user wants to delete comment
                                                writer.write("DELETE_COMMENT");
                                                writer.println();
                                                writer.flush();
                                                viewThisComment = false;
                                            }
                                        }
                                    }


                                } else if (userInput.equals("6")) {
                                    // user wants to create a comment
                                    System.out.println(CREATE_COMMENT_PROMPT);
                                    String commentMessage = scanner.nextLine();

                                    writer.write("CREATE_COMMENT"); //Send to server "CREATE_COMMENT", "{message}"
                                    writer.println();
                                    writer.write(commentMessage);
                                    writer.println();
                                    writer.flush();


                                    String serverResponse = reader.readLine(); // looks like "CREATE_COMMENT_SUCCESS" or "{error message}"

                                    if (serverResponse.equals("CREATE_COMMENT_SUCCESS")) {
                                        System.out.println(CREATE_COMMENT_SUCCESS_MESSAGE);
                                    } else {
                                        // serverResponse looks like "error.".
                                        System.out.println(serverResponse);
                                    }

                                } else if (userInput.equals("7")) {
                                    //user wants to view a different post.
                                    viewThisPost = false;
                                } else if (userInput.equals("8")) {
                                    //user wants to delete this post.
                                    writer.write("DELETE_POST");
                                    writer.println();
                                    writer.flush();
                                    viewThisPost = false;
                                }
                            }
                        }

                    } else if (userInput.equals("0")) {
                        // User wants to log out.
                        System.out.println(LOGOUT_SUCCESS_MESSAGE);
                        loggedIn = false;
                    }

                }
            }


        } catch (Exception e) {

        }
    }

    private static String mainMenu(Scanner scanner) {
        // this should only be called from the Client method, therefore this is PRIVATE!!!
        String userInput = "";
        while (true) {
            System.out.println(MENU_OPTIONS);
            System.out.println(EXIT_OPTION);
            System.out.println(LOGIN_OPTION);
            System.out.println(SIGNUP_OPTION);
            System.out.println(INPUT_DATABASE_OPTION);
            System.out.println(OUTPUT_DATABASE_OPTION);
            userInput = scanner.nextLine();
            if (userInput.equals("1") || userInput.equals("2") || userInput.equals("3") || userInput.equals("4") || userInput.equals("0")) {
                return userInput;
            }
        }
    }

    private static String loggedInSelection(Scanner scanner) {
        // this should only be called from the Client method, which is why it is PRIVATE!!!
        // this allows users to choose from a list of actions they can take while logged in.
        String userInput = "";
        while (true) {
            System.out.println(ADD_FRIEND_OPTION);
            System.out.println(CREATE_POST_OPTION);
            System.out.println(VIEW_POST_OPTION);
            System.out.println(BLOCK_USER_OPTION);
            System.out.println(VIEW_MY_POSTS_OPTION);
            System.out.println(LOGOUT_OPTION);
            userInput = scanner.nextLine();
            switch (userInput) {
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "0":
                    return userInput;
            }
        }

    }

    private static String postSelection(Scanner scanner, boolean isMyPost) {
        // this should only be called from the Client method, which is why it is PRIVATE!!!
        // this allows users to choose from a list of actions they can take while logged in.
        String userInput = "";
        while (true) {
            System.out.println(VIEW_UPVOTES_OPTION);
            System.out.println(VIEW_DOWNVOTES_OPTION);
            System.out.println(POST_UPVOTE_OPTION);
            System.out.println(POST_DOWNVOTE_OPTION);
            System.out.println(VIEW_COMMENTS_OPTION);
            System.out.println(COMMENT_OPTION);
            System.out.println(VIEW_DIFFERENT_POST_OPTION);
            System.out.println(EXIT_OPTION);
            if (isMyPost) {
                System.out.println(DELETE_POST_OPTION);
            }
            userInput = scanner.nextLine();
            switch (userInput) {
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "6":
                case "7":
                case "0":
                    return userInput;
            }
            if (userInput.equals("8") && isMyPost) {
                return userInput;
            }
        }
    }

    private static String commentSelection(Scanner scanner, Boolean canDelete) {
        // this should only be called from the Client method, which is why it is PRIVATE!!!
        // this allows users to choose from a list of actions they can take while logged in.
        String userInput = "";
        while (true) {
            System.out.println(VIEW_UPVOTES_OPTION);
            System.out.println(VIEW_DOWNVOTES_OPTION);
            System.out.println(COMMENT_UPVOTE_OPTION);
            System.out.println(COMMENT_DOWNVOTE_OPTION);
            System.out.println(VIEW_DIFFERENT_COMMENT_OPTION);
            if (canDelete) {
                // the poster or commenter can delete this comment.
                System.out.println(DELETE_COMMENT_OPTION);
            }
            System.out.println(EXIT_OPTION);
            userInput = scanner.nextLine();
            switch (userInput) {
                case "1":
                case "2":
                case "3":
                case "4":
                case "5":
                case "0":
                    return userInput;
            }
            if (canDelete && userInput.equals("6")) {
                return userInput;
            }
        }
    }
}
