import javax.swing.*;
import java.io.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Register Student");

        setSize(300,250);

        setLayout(null);

        JLabel nameLabel =
                new JLabel("Name:");

        nameLabel.setBounds(30,40,80,25);

        add(nameLabel);

        JTextField nameField =
                new JTextField();

        nameField.setBounds(100,40,150,25);

        add(nameField);

        JLabel idLabel =
                new JLabel("ID:");

        idLabel.setBounds(30,80,80,25);

        add(idLabel);

        JTextField idField =
                new JTextField();

        idField.setBounds(100,80,150,25);

        add(idField);

        JButton registerBtn =
                new JButton("Register");

        registerBtn.setBounds(100,130,100,30);

        add(registerBtn);

        registerBtn.addActionListener(e -> {

            try {

                FileWriter writer =
                        new FileWriter(
                                "students.txt",
                                true
                        );

                writer.write(
                        nameField.getText()
                                + " - "
                                + idField.getText()
                                + "\n"
                );

                writer.close();

                JOptionPane.showMessageDialog(
                        null,
                        "Student Registered"
                );

            }

            catch(Exception ex) {

                System.out.println("Error");

            }

        });

        setVisible(true);
    }
}
