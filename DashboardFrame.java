import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("AttendX Dashboard");

        // Full Screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        // Greeting
        JLabel greet =
                new JLabel("Good Morning, Tanzeela");

        greet.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        greet.setBounds(
                50, 30, 400, 40);

        add(greet);

        // Card 1 — Attendance
        JPanel card1 =
                createCard("Attendance", "82%");

        card1.setBounds(
                50, 100, 250, 120);

        add(card1);

        // Card 2 — Classes Today
        JPanel card2 =
                createCard("Classes Today", "4");

        card2.setBounds(
                320, 100, 250, 120);

        add(card2);

        // Card 3 — This Month
        JPanel card3 =
                createCard("This Month", "18 / 22");

        card3.setBounds(
                590, 100, 250, 120);

        add(card3);

        // Quick Actions Title
        JLabel quick =
                new JLabel("Quick Actions");

        quick.setFont(
                new Font("Arial",
                        Font.BOLD,
                        20));

        quick.setBounds(
                50, 260, 200, 40);

        add(quick);

        // Buttons

        JButton markBtn =
                new JButton("Mark Attendance");

        markBtn.setBounds(
                50, 320, 200, 80);

        add(markBtn);

        JButton viewBtn =
                new JButton("View Attendance");

        viewBtn.setBounds(
                270, 320, 200, 80);

        add(viewBtn);

        JButton registerBtn =
                new JButton("Register Student");

        registerBtn.setBounds(
                490, 320, 200, 80);

        add(registerBtn);

        JButton studentsBtn =
                new JButton("View Students");

        studentsBtn.setBounds(
                710, 320, 200, 80);

        add(studentsBtn);

        // Logout Button
        JButton logoutBtn =
                new JButton("Logout");

        logoutBtn.setBounds(
                1100, 30, 120, 35);

        add(logoutBtn);

        // Actions

        markBtn.addActionListener(
                e -> new QRScanFrame()
        );

        viewBtn.addActionListener(
                e -> new AttendanceFrame()
        );

        registerBtn.addActionListener(
                e -> new RegisterFrame()
        );

        studentsBtn.addActionListener(
                e -> new ViewStudentsFrame()
        );

        logoutBtn.addActionListener(e -> {

            dispose();

            new LoginFrame();

        });

        setVisible(true);
    }

    // Create Card Function
    JPanel createCard(
            String title,
            String value) {

        JPanel panel =
                new JPanel();

        panel.setLayout(null);

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY
                )
        );

        JLabel t =
                new JLabel(title);

        t.setFont(
                new Font("Arial",
                        Font.BOLD,
                        14));

        t.setBounds(
                20, 10, 200, 30);

        panel.add(t);

        JLabel v =
                new JLabel(value);

        v.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        v.setBounds(
                20, 50, 200, 40);

        panel.add(v);

        return panel;
    }

}
