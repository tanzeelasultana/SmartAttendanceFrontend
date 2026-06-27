import javax.swing.*;

public class QRScanFrame extends JFrame {

    public QRScanFrame() {

        setTitle("QR Scan");

        setSize(300,200);

        setLayout(null);

        JButton scanBtn =
                new JButton("Scan QR");

        scanBtn.setBounds(
                80,60,120,40);

        add(scanBtn);

        scanBtn.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "QR Scanned\nAttendance Marked"
            );

        });

        setVisible(true);
    }
}
