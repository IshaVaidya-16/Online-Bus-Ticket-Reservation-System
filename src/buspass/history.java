package buspass;

import javax.swing.*;
import java.awt.*;

public class history extends JFrame {

    private JTextArea bookingarea;

    public history(String id, String busDetails, String ticket, String type) {

        setTitle("Show Bookings");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        bookingarea = new JTextArea();
        bookingarea.setEditable(false);
        bookingarea.setFont(new Font("Cambria", Font.PLAIN, 14));

        String text =
                "===== BOOKING DETAILS =====\n\n" +
                        "Passenger ID : " + (id != null ? id : "N/A") + "\n" +
                        "Bus Details  : " + busDetails + "\n" +
                        "Passengers   : " + ticket + "\n" +
                        "Type         : " + type + "\n";

        bookingarea.setText(text);

        JScrollPane scrollPane = new JScrollPane(bookingarea);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }
}