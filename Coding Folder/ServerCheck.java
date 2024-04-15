import java.io.*;
import java.net.*;


public class ServerCheck implements Runnable {

    // declaring variable
    private static final int PORT_NUM = 4242;

    private static final String PORT_ADDRESS = "local host";
    //public static void main(String[] args) throws IOException {

    boolean socketOpen = true;
    protected Thread runningThread= null;
    public void run() {
        // waiting for incoming requests after opening server connection
        synchronized(this) {
            this.runningThread = Thread.currentThread();
        }
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(PORT_NUM);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        while (socketOpen) {


            System.out.println("Waiting for the client to connect...");
            // accept = received connection request
            Socket socket = null;
            try {
                socket = serverSocket.accept();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Client connected!");

            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            PrintWriter writer = null;
            try {
                writer = new PrintWriter(socket.getOutputStream());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            String message = null;
            try {
                message = reader.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            writer.close();
            try {
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if (message.indexOf("STOP") > 0) {
                try {
                    socket.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                socketOpen = false;

            }
            if (message.indexOf("SIGNUP") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    User user = amritaDatabase.createUser(username, password);

                    serverResponse = "SIGNUP_SUCCESS";


                } catch (InvalidCharactersException e) {
                    serverResponse = e.getMessage();

                } catch (UsernameAlreadyExistsException e) {

                    serverResponse = e.getMessage();
                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }
            // System.out.printf("Received from client:\n%s\n", message);
            if (message.indexOf("LOGIN") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    User user = amritaDatabase.login(username, password);

                    serverResponse = "LOGIN_SUCCESS";


                } catch (LoginFailedException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }
            if (message.indexOf("ADD_FRIEND") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
              //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {

                    Database amritaDatabase = new Database();
                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "ADD FRIEND", which I didn't find in the code
                    User user = amritaDatabase.createFriend(username);

                    serverResponse = "ADD_FRIEND_SUCCESS";

// change exception
                } catch (InvalidFriendException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }

            if (message.indexOf("CREATE_POST") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "create post", which I didn't find in the code
                    Post createPost = amritaDatabase.createPost(message);

                    serverResponse = "CREATE_POST_SUCCESS";

// change exception
                } catch (InvalidPostException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }

            if (message.indexOf("VIEW_POST") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "view post", which I didn't find in the code
                    Post viewPost = amritaDatabase.viewPost(postMessage);

                    serverResponse = "CREATE_POST_SUCCESS";

// change exception
                } catch (InvalidPostException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }

            if (message.indexOf("CREATE_POST") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "create post", which I didn't find in the code
                    Post createPost = amritaDatabase.createPost(message);

                    serverResponse = "CREATE_POST_SUCCESS";

// change exception
                } catch (InvalidPostException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }

            if (message.indexOf("VIEW_COMMENT") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {


                    Database amritaDatabase = new Database();
                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "view comment", which I didn't find in the code
                    Comment viewComment = amritaDatabase.viewComment(commentMessage);

                    serverResponse = "VIEW_COMMENT_SUCCESS";

// change exception
                } catch (InvalidCommentException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }

            if (message.indexOf("BLOCK_USER") > 0) {
                int start = message.indexOf("{");
                int end = message.indexOf("}");

                String username = message.substring(start, end);
                //  String password = message.substring(message.indexOf("{", start + 1), message.indexOf("}", end + 1));
                String serverResponse = "";
                try {

                    // Should be User(object).addFriend(String username)
                    // There should be a existing user who make the command "block user", which I didn't find in the code
                    Database amritaDatabase = new Database();
                    User block = amritaDatabase.blockUser(username); //Changed from USER type to User

                    serverResponse = "BLOCK_USER_SUCCESS";

// change exception
                } catch (InvalidUserException e) {
                    serverResponse = e.getMessage();

                }
                writer.write(serverResponse);
                writer.println();
                writer.flush();
                System.out.printf("Sent to client:\n%s\n", serverResponse);
            }
            // writer.close();
            //  reader.close();

           // new Thread(this.(socket, "Multithreaded Server")).start();
            new Thread(this).start();
        }
    }

}
