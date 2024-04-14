import java.util.Scanner;  // Import the Scanner class
public class Client {
    public static final String MENU_OPTIONS = "Welcome to our program!";
    public static final String LOGIN_OPTION = "Type \"1\" to login.";
    public static final String SIGNUP_OPTION = "Type \"2\" to create a new account.";
    public static final String EXIT_OPTION = "Type \"0\" to exit.";
    public static final String GOODBYE_MESSAGE = "Thank you for using our program!";
    public static final String USERNAME_PROMPT = "Type your username: ";
    public static final String PASSWORD_PROMPT = "Type your password: ";
    public static final String LOGIN_SUCCESS_MESSAGE = "You have successfully logged in!";
    public static final String LOGIN_FAILED_MESSAGE = "Login failed! Returning to main menu.";
    public static final String SIGNUP_SUCCESS_MESSAGE = "You have successfully signed up!";
    public static final String SIGNUP_FAILED_MESSAGE = "Sign up failed! Returning to main menu.";
    public static final String ADD_FRIEND_OPTION = "Type \"1\" to add a friend.";
    public static final String CREATE_POST_OPTION = "Type \"2\" to create a post.";
    public static final String VIEW_POST_OPTION = "Type \"3\" to view your feed.";
    public static final String BLOCK_USER_OPTION = "Type \"4\" to block a user.";
    public static final String ADD_FRIEND_PROMPT = "Type the username you want to add as a friend: ";
    public static final String ADD_FRIEND_SUCCESS_MESSAGE = "Successfully added friend!";
    public static final String BLOCK_USER_PROMPT = "Type the username you want to block: ";
    public static final String BLOCK_USER_SUCCESS_MESSAGE = "Successfully blocked user!";

    public static final String CREATE_POST_PROMPT = "Type message here: ";
    public static final String CREATE_POST_SUCCESS_MESSAGE = "Successfully posted!";
    public static final String VIEW_UPVOTES_OPTION = "Type \"1\" to view the number of upvotes.";
    public static final String VIEW_DOWNVOTES_OPTION = "Type \"2\" to view the number of downvotes.";
    public static final String POST_UPVOTE_OPTION = "Type \"3\" to upvote this post.";
    public static final String POST_DOWNVOTE_OPTION = "Type \"4\" to downvote this post.";
    public static final String VIEW_COMMENTS_OPTION = "Type \"5\" to view a comment.";
    public static final String COMMENT_OPTION = "Type \"6\" to comment on this post.";
    public static final String VIEW_DIFFERENT_POST_OPTION = "Type \"7\" to view another post.";
    public static final String COMMENT_UPVOTE_OPTION = "Type \"3\" to upvote this comment.";
    public static final String COMMENT_DOWNVOTE_OPTION = "Type \"4\" to downvote this comment.";
    public static final String VIEW_DIFFERENT_COMMENT_OPTION = "Type \"5\" to view another comment.";
    public static final String UPVOTE_SUCCESS_MESSAGE = "Successfully upvoted post!"
    public static final String DOWNVOTE_SUCCESS_MESSAGE = "Successfully downvoted post!"

     
    public Socket socket = null;
    public BufferedReader reader = null;

    public PrintWriter writer = null;
    private String username; // the current user


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean loggedIn = false; // the user is not logged in.
        while (true) {
            // this runs as long as the program is running.
            if (!loggedIn) {
                // this main menu prompt occurs as long as the user
                // is not logged in.

                String userInput = mainMenu(scanner);
                // userInput is 1, 2, or 0.

                if (userInput.equals("0")) {
                    // user wants to exit.
                    System.out.println(GOODBYE_MESSAGE);
                    return;

                } else if (userInput.equals("1")) {
                    // user wants to log in.
                    System.out.println(USERNAME_PROMPT);
                    username = scanner.nextLine();

                    System.out.println(PASSWORD_PROMPT);
                    String password = scanner.nextLine();

                //done    // TODO Send to server "LOGIN", "{username}", "{password}" 
                    // prompts user for password and username from server
                    String response = "LOGIN" + "{" + username + "}" + "{" + password + "}";
                     writer.write(response);
                     writer.println();
                     writer.flush();
                    
            
                    String serverResponse = reader.nextLine();
                    // TODO Receive from server "LOGIN_SUCCESS" or {error_message}
                  //  String serverResponse = "LOGIN_SUCCESS"; // TODO Hard coded, connect to server/see above.

                    
                    if (serverResponse.equals("LOGIN_SUCCESS")) {
                        System.out.println(LOGIN_SUCCESS_MESSAGE);
                        loggedIn = true;
                    } else {
                        // serverResponse looks like "Username does not exist" or "Incorrect password".
                        System.out.println(serverResponse);
                        System.out.println(LOGIN_FAILED_MESSAGE);
                    }

                } else if (userInput.equals("2")) {
                    //user wants to create a new account.
                    System.out.println(USERNAME_PROMPT);
                    username = scanner.nextLine();

                    System.out.println(PASSWORD_PROMPT);
                    String password = scanner.nextLine();

                    // prompts user for password and username from server
                    String response = "SIGNUP" + "{" + username + "}" + "{" + password + "}";
                     writer.write(response);
                     writer.println();
                     writer.flush();
                    
               //     String serverResponse = "SIGNUP_SUCCESS"; // TODO Hard coded, connect to server/see above.
                    String serverResponse = reader.nextLine();; 

                    if (serverResponse.equals("SIGNUP_SUCCESS")) {
                        System.out.println(SIGNUP_SUCCESS_MESSAGE);
                    } else {
                        // serverResponse looks like "Username already exists" or "invalid characters.".
                        System.out.println(serverResponse);
                        System.out.println(SIGNUP_FAILED_MESSAGE);
                    }
                }
            } else {
                // loggedIn is true!!!
                String userInput = loggedInSelection(scanner);
                if (userInput.equals("1")) {
                    // User wants to add a friend.

                    System.out.println(ADD_FRIEND_PROMPT);
                    username = scanner.nextLine();

                    // TODO Send to server "ADD_FRIEND", "{username}"
                      // prompts user addFriend from server
                    String response = "ADD_FRIEND" + "{" + username + "}";
                     writer.write(response);
                     writer.println();
                     writer.flush();
                    
            
                    String serverResponse = reader.nextLine();
                    // TODO Receive from server "ADD_FRIEND_SUCCESS" or {error_message}
                  //  String serverResponse = "ADD_FRIEND_SUCCESS"; // TODO Hard coded, connect to server/see above.

                    if (serverResponse.equals("ADD_FRIEND_SUCCESS")) {
                        System.out.println(ADD_FRIEND_SUCCESS_MESSAGE);
                    } else {
                        // serverResponse looks like "Username does not exist" or "this user has blocked you!".
                        System.out.println(serverResponse);
                    }
                } else if (userInput.equals("2")) {
                    // User wants to create a post.
                    System.out.println(CREATE_POST_PROMPT);
                    String post_message = scanner.nextLine();

                    // TODO Send to server "CREATE_POST", "{message}"
                    // TODO Receive from server "CREATE_POST_SUCCESS" or {error_message}
                     String response = "CREATE_POST_SUCCESS" + "{" + message + "}";
                     writer.write(response);
                     writer.println();
                     writer.flush();
                    
            
                    String serverResponse = reader.nextLine();
                   // String serverResponse = "CREATE_POST_SUCCESS"; // TODO Hard coded, connect to server/see above.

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

                        // TODO Send to server "VIEW_POST"
                         String response = "VIEW" + "{" + message + "}";
                     writer.write(response);
                     writer.println();
                     writer.flush();
                    
            
                       String serverResponse = reader.nextLine();
                        // TODO Receive from server "{postMessage}", "{poster}"
                        String postMessage = "THIS IS A SAMPLE POST!"; // TODO Hard coded, connect to server/see above. 
                        // TODO Post object needed-- currently the name postObj is used 
                       String poster = "jgilhart";// TODO Hard coded, connect to server/see above.
                        boolean viewThisPost = true;
                        while (viewThisPost) {
                            System.out.println(String.format("Post: %s", postMessage));
                            System.out.println(String.format("User: %s", poster));
                            userInput = postSelection(scanner);
                            if (userInput.equals("0")) {
                                viewPosts = false;
                                viewThisPost = false;
                            } else if (userInput.equals("1")) {
                                // user wants to see how many upvotes.
                                int upvotes = postObj.getUpvotes(); // assuming that postObj is the post the user is currently looking at.
                                System.out.println("Number of upvotes: " + upvotes);

                            } else if (userInput.equals("2")) {
                                // user wants to see how many downvotes.
                                int downvotes = postObj.getDownvotes(); // assuming that postObj is the post the user is currently looking at.
                                System.out.println("Number of downvotes: " + downvotes);

                            } else if (userInput.equals("3")) {
                                // user wants to upvote.
                                this.postObj.upvote(this.username); // assuming that postObj is the post the user is currently looking at.
                                System.out.println(UPVOTE_SUCCESS_MESSAGE);

                            } else if (userInput.equals("4")) {
                                // user wants to downvote.
                                this.postObj.downvote(this.username); // assuming that postObj is the post the user is currently looking at.
                                System.out.println(DOWNVOTE_SUCCESS_MESSAGE);

                            } else if (userInput.equals("5")) {
                                // user wants to view a comment.
                                boolean viewComments = true;
                                while (viewComments) {
                                    // TODO Send to server "VIEW_COMMENT"
                                    String response = "VIEW_COMMENT" + "{" + commentMessage + "}";
                                    writer.write(response);
                                    writer.println();
                                    writer.flush();
                    
            
                                    String serverResponse = reader.nextLine();
                                    // TODO Receive from server "{commentMessage}", "{commenter}"
                                 //   String commentMessage = "THIS IS A SAMPLE COMMENT!"; // TODO Hard coded, connect to server/see above.
                                    String commenter = "dunsmore";// TODO Hard coded, connect to server/see above.
                                    boolean viewThisComment = true;
                                    while (viewThisComment) {
                                        System.out.println(String.format("Comment: %s", commentMessage));
                                        System.out.println(String.format("commenter: %s", commenter));
                                        userInput = commentSelection(scanner);
                                        if (userInput.equals("0")) {
                                            viewComments = false;
                                            viewThisComment = false;
                                        } else if (userInput.equals("1")) {
                                            // user wants to see how many upvotes.
                                            // TODO think of logic.

                                        } else if (userInput.equals("2")) {
                                            // user wants to see how many downvotes.
                                            // TODO think of logic.

                                        } else if (userInput.equals("3")) {
                                            // user wants to upvote.
                                            // TODO think of logic.

                                        } else if (userInput.equals("4")) {
                                            // user wants to downvote.
                                            // TODO think of logic.

                                        } else if (userInput.equals("5")) {
                                            // user wants to view another comment.
                                            viewThisComment = false;
                                        }
                                    }
                                }


                            } else if (userInput.equals("6")) {
                                // user wants to create a comment
                                // TODO think of logic.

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

                    // TODO Send to server "BLOCK_USER", "{username}"
                    // TODO Receive from server "BLOCK_USER_SUCCESS" or {error_message}
                    String response = "BLOCK_USER" + "{" + username + "}";
                                    writer.write(response);
                                    writer.println();
                                    writer.flush();
                    
            
                    String serverResponse = reader.nextLine();
                   // String serverResponse = "BLOCK_USER_SUCCESS"; // TODO Hard coded, connect to server/see above.

                    if (serverResponse.equals("BLOCK_USER_SUCCESS")) {
                        System.out.println(BLOCK_USER_SUCCESS_MESSAGE);
                    } else {
                        // serverResponse looks like "Username does not exist".
                        System.out.println(serverResponse);
                    }
                } else if (userInput.equals("0")) {
                    // User wants to exit.
                    System.out.println(GOODBYE_MESSAGE);
                    return;
                }

            }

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
            userInput = scanner.nextLine();
            if (userInput.equals("1") || userInput.equals("2") || userInput.equals("0")) {
                return userInput;
            }
        }
    }

    private static String loggedInSelection(Scanner scanner){
            // this should only be called from the Client method, which is why it is PRIVATE!!!
            // this allows users to choose from a list of actions they can take while logged in.
            String userInput = "";
            while (true) {
                System.out.println(ADD_FRIEND_OPTION);
                System.out.println(CREATE_POST_OPTION);
                System.out.println(VIEW_POST_OPTION);
                System.out.println(BLOCK_USER_OPTION);
                System.out.println(EXIT_OPTION);
                userInput = scanner.nextLine();
                switch (userInput) {
                    case "1":
                    case "2":
                    case "3":
                    case "4":
                    case "0":
                        return userInput;
                }
            }

        }
        private static String postSelection(Scanner scanner) {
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
            }
        }
    private static String commentSelection(Scanner scanner) {
        // this should only be called from the Client method, which is why it is PRIVATE!!!
        // this allows users to choose from a list of actions they can take while logged in.
        String userInput = "";
        while (true) {
            System.out.println(VIEW_UPVOTES_OPTION);
            System.out.println(VIEW_DOWNVOTES_OPTION);
            System.out.println(COMMENT_UPVOTE_OPTION);
            System.out.println(COMMENT_DOWNVOTE_OPTION);
            System.out.println(VIEW_DIFFERENT_COMMENT_OPTION);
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
        }
    }
    // getclientSocket establishes line of communication
        public Socket createServerConnection(int portNum) {
       
        this.socket = new Socket("localhost", ClientConnection.PORT_NUM);
        this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.writer = new PrintWriter(socket.getOutputStream());
    }
}
