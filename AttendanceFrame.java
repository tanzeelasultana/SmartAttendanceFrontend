import javax.swing.*;
import java.io.*;

public class AttendanceFrame extends JFrame {

    public AttendanceFrame() {

        setTitle("Attendance Records");

        setSize(350,300);

        JTextArea area =
                new JTextArea();

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("attendance.txt")
                    );

            String line;

            while((line = reader.readLine())
                    != null) {

                area.append(line + "\n");

            }

            reader.close();

        }

        catch(Exception e) {

            area.setText("No Attendance Found");

        }

        add(new JScrollPane(area));

        setVisible(true);
    }
}
