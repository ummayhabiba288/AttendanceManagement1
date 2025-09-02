import javax.swing.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    public LoginForm() {
        setTitle("Login");
        setSize(350, 200);
        setLocation(500,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 100, 25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(130, 30, 150, 25);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(130, 70, 150, 25);
        add(passField);

        loginButton = new JButton("Login");
        loginButton.setBounds(130, 110, 100, 30);
        add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (username.equals("admin") && password.equals("1234")) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    dispose();
                    new AddStudentForm().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }
            }
        });
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}
