import javax.swing.*;
import java.io.*;

public class ViewStudentsFrame extends JFrame {

    public ViewStudentsFrame() {

        setTitle("Registered Students");

        setSize(350,300);

        JTextArea area =
                new JTextArea();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("students.txt")
                    );

            String line;

            while((line = reader.readLine())
                    != null) {

                area.append(line + "\n");

            }

            reader.close();

        }

        catch(Exception e) {

            area.setText("No Students Found");

        }

        add(new JScrollPane(area));

        setVisible(true);
    }
}
