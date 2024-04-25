import java.util.Scanner;

public interface ClientInterface {

    static final String MENU_OPTIONS = "\nWelcome to our program!";
    static final String LOGIN_OPTION = "Type \"1\" to login.";
    static final String SIGNUP_OPTION = "Type \"2\" to create a new account.";
    static final String INPUT_DATABASE_OPTION = "Type \"3\" to import database.";
    static final String OUTPUT_DATABASE_OPTION = "Type \"4\" to output database.";
    static final String EXIT_OPTION = "Type \"0\" to exit.";
    static final String GOODBYE_MESSAGE = "Thank you for using our program!";
    static final String USERNAME_PROMPT = "Type your username: ";
    static final String PASSWORD_PROMPT = "Type your password: ";
    static final String LOGIN_SUCCESS_MESSAGE = "You have successfully logged in!";
    static final String LOGIN_FAILED_MESSAGE = "Login failed! Returning to main menu.";
    static final String SIGNUP_SUCCESS_MESSAGE = "You have successfully signed up!";
    static final String SIGNUP_FAILED_MESSAGE = "Sign up failed! Returning to main menu.";
    static final String ADD_FRIEND_OPTION = "Type \"1\" to add a friend.";
    static final String CREATE_POST_OPTION = "Type \"2\" to create a post.";
    static final String VIEW_POST_OPTION = "Type \"3\" to view your feed (your friends posts).";
    static final String BLOCK_USER_OPTION = "Type \"4\" to block a user.";
    static final String VIEW_MY_POSTS_OPTION = "Type \"5\" to view your own posts.";
    static final String FILENAME_PROMPT = "Type the database filename.";
    static final String ADD_FRIEND_PROMPT = "Type the username you want to add as a friend: ";
    static final String ADD_FRIEND_SUCCESS_MESSAGE = "Successfully added friend!";
    static final String BLOCK_USER_PROMPT = "Type the username you want to block: ";
    static final String BLOCK_USER_SUCCESS_MESSAGE = "Successfully blocked user!";
    static final String CREATE_POST_PROMPT = "Type message here: ";
    static final String CREATE_POST_SUCCESS_MESSAGE = "Successfully posted!";
    static final String VIEW_UPVOTES_OPTION = "Type \"1\" to view the number of upvotes.";
    static final String VIEW_DOWNVOTES_OPTION = "Type \"2\" to view the number of downvotes.";
    static final String POST_UPVOTE_OPTION = "Type \"3\" to upvote this post.";
    static final String POST_DOWNVOTE_OPTION = "Type \"4\" to downvote this post.";
    static final String VIEW_COMMENTS_OPTION = "Type \"5\" to view a comment.";
    static final String COMMENT_OPTION = "Type \"6\" to comment on this post.";
    static final String VIEW_DIFFERENT_POST_OPTION = "Type \"7\" to view another post.";
    static final String DELETE_POST_OPTION = "Type \"8\" to delete this post.";
    static final String LOGOUT_OPTION = "Type \"0\" to log out.";
    static final String LOGOUT_SUCCESS_MESSAGE = "Successfully logged out.";
    static final String COMMENT_UPVOTE_OPTION = "Type \"3\" to upvote this comment.";
    static final String COMMENT_DOWNVOTE_OPTION = "Type \"4\" to downvote this comment.";
    static final String VIEW_DIFFERENT_COMMENT_OPTION = "Type \"5\" to view another comment.";
    static final String DELETE_COMMENT_OPTION = "Type \"6\" to delete this comment.";
    static final String UPVOTE_POST_SUCCESS_MESSAGE = "Successfully upvoted post!";
    static final String DOWNVOTE_POST_SUCCESS_MESSAGE = "Successfully downvoted post!";
    static final String UPVOTE_COMMENT_SUCCESS_MESSAGE = "Successfully upvoted comment!";
    static final String DOWNVOTE_COMMENT_SUCCESS_MESSAGE = "Successfully downvoted comment!";
    static final String CREATE_COMMENT_SUCCESS_MESSAGE = "Successfully commented.";
    static final String CREATE_COMMENT_PROMPT = "Type message here: ";

    static String mainMenu(Scanner scanner) {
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

    static String loggedInSelection(Scanner scanner) {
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

    static String postSelection(Scanner scanner, boolean isMyPost) {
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

    static String commentSelection(Scanner scanner, Boolean canDelete) {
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
