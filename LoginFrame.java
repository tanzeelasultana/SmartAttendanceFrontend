import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("AttendX Login");

        // Full screen (Windows fix)
        setSize(
            Toolkit.getDefaultToolkit().getScreenSize()
        );

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel center
        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new GridBagLayout());

        add(mainPanel);

        // Login Card
        JPanel card = new JPanel();

        card.setPreferredSize(
                new Dimension(400, 320)
        );

        card.setLayout(null);

        card.setBorder(
                BorderFactory.createLineBorder(Color.GRAY)
        );

        mainPanel.add(card);

        // Title
        JLabel title =
                new JLabel("AttendX");

        title.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24)
        );

        title.setBounds(
                150, 20, 200, 30);

        card.add(title);

        // Welcome
        JLabel welcome =
                new JLabel("Welcome Back");

        welcome.setBounds(
                140, 50, 200, 30);

        card.add(welcome);

        // Email Label
        JLabel emailLabel =
                new JLabel("Email / Student ID");

        emailLabel.setBounds(
                50, 90, 200, 20);

        card.add(emailLabel);

        // Email Field
        JTextField emailField =
                new JTextField();

        emailField.setBounds(
                50, 110, 300, 30);

        card.add(emailField);

        // Password Label
        JLabel passLabel =
                new JLabel("Password");

        passLabel.setBounds(
                50, 150, 200, 20);

        card.add(passLabel);

        // Password Field
        JPasswordField passField =
                new JPasswordField();

        passField.setBounds(
                50, 170, 300, 30);

        card.add(passField);

        // Login Button
        JButton loginBtn =
                new JButton("Sign In");

        loginBtn.setBounds(
                50, 220, 300, 40);

        card.add(loginBtn);

        // Button Action
        loginBtn.addActionListener(e -> {

            dispose();

            new DashboardFrame();

        });

        setVisible(true);
    }
}




