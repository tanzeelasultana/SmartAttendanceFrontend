import java.io.FileWriter;

public class ApiService {

    // Login Check
    public static boolean login(
            String user,
            String pass) {

        if(user.equals("admin")
                && pass.equals("1234")) {

            return true;
        }

        return false;
    }

    // Save Attendance
    public static void saveAttendance() {

        try {

            FileWriter writer =
                    new FileWriter(
                            "attendance.txt",
                            true   // append mode
                    );

            writer.write(
                    "Date: 01-04-2026  Present\n"
            );

            writer.close();

        }

        catch(Exception e) {

            System.out.println(
                    "File Error"
            );

        }

    }

}