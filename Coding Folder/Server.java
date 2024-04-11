import java.io.*;
import java.net.*;
//import java.util.Scanner;
public class Server {

    // creating port num
    private static final int PORT_NUM = 4444;
    public class ServerCheck {

    }
    public static void main(String[] args) throws IOException {

       // Scanner scan = new Scanner(System.in);
        try {
            ServerSocket socketAccept = new ServerSocket(PORT_NUM);
            Socket accept = socketAccept.accept();
            System.out.println("Waiting for the client to connect...");

            DataInputStream userI = new DataInputStream(accept.getInputStream());
            DataOutputStream userO = new DataOutputStream(accept.getOutputStream());
            BufferedReader reader = new BufferedReader(new InputStreamReader(accept.getInputStream()));

            String userInputStr = "";
            String userInputStr2 = "";
          //  String userInput = scan.nextLine();
            //String userInput2 = scan.nextLine();

            while(true) {
                userInputStr = userI.readUTF();
                System.out.println("Waiting for users response" + userInputStr);
                userInputStr = reader.readLine();
                userO.flush();
                System.out.println("*add something*");

            }
/*
            System.out.println("Connection ended");
            userI.close();
            userO.close();
            accept.close();
*/
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
     //


        // Socket accepting = serverSocket.accept();

   /*     Socket socket = serverSocket.accept();
        System.out.println("Client connected!");

        PrintWriter writer = new PrintWriter(socket.getOutputStream());

        String message = reader.readLine();
        System.out.printf("Received from client:\n%s\n", message);

        String response = message.replaceAll(" ",",");

        writer.write(response);
        writer.println();
        writer.flush();
        System.out.printf("Sent to client:\n%s\n", response);

        writer.close();
      */  //reader.close();


    }
}
