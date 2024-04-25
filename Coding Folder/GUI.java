import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    JButton exitButton;
    JButton loginButton, createNewUserButton, importDatabaseButton, outputDatabaseButton;
    JTextField usernameText, passwordText;
    JLabel usernamePrompt, passwordPrompt;
    String loginReturnVal;

    public String loginPage() {

        JFrame frame;

        frame = new JFrame("News Feed APP");

        SpringLayout layout = new SpringLayout();
        Container content = frame.getContentPane();

        loginButton = new JButton("Log in");
        createNewUserButton = new JButton("Creat a new user");
        importDatabaseButton = new JButton("Import Database");
        outputDatabaseButton = new JButton("Output Database");
        exitButton = new JButton("Exit");

        usernameText = new JTextField(20);
        passwordText = new JTextField(20);

        usernamePrompt = new JLabel("Username: ");
        passwordPrompt = new JLabel("Password: ");

        JPanel panelLoginInfo = new JPanel();
        panelLoginInfo.add(usernamePrompt);
        panelLoginInfo.add(usernameText);
        panelLoginInfo.add(passwordPrompt);
        panelLoginInfo.add(passwordText);
        panelLoginInfo.add(loginButton);
        panelLoginInfo.add(createNewUserButton);
        panelLoginInfo.setLayout(new GridLayout(3, 2));
        content.add(panelLoginInfo, BorderLayout.NORTH);

        JPanel panelOtherOp = new JPanel();
        panelOtherOp.add(importDatabaseButton);
        panelOtherOp.add(outputDatabaseButton);
        panelOtherOp.add(exitButton);
        content.add(panelOtherOp, BorderLayout.SOUTH);


        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                String returnVal;
                loginReturnVal = "1";
            }
        });

        createNewUserButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                String returnVal;
                loginReturnVal = "2";
            }
        });

        importDatabaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                String returnVal;
                loginReturnVal = "3";
            }
        });

        outputDatabaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                String returnVal;
                loginReturnVal = "4";
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                String returnVal;
                loginReturnVal = "0";
            }
        });
        return loginReturnVal;
    }

    public String getUsernameEntered() {
        return usernameText.getText();
    }

    public String getPasswordEntered() {
        return passwordText.getText();
    }

    public static void main(String[] args) {
//        loginPage();
    }
}
