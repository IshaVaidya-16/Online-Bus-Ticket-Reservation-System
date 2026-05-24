package buspass;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class booking extends JPanel {

    public AppUI parentFrame;

    public int busId;
    public String busNo;
    public String from;
    public String to;
    public String time;
    public String price;

    private JComboBox<String> options;
    private JComboBox<String> tickets;

    public booking(AppUI parentFrame,
                   int busId,
                   String busNo,
                   String from,
                   String to,
                   String price,
                   String time) {

        this.parentFrame = parentFrame;
        this.busId = busId;
        this.busNo = busNo;
        this.from = from;
        this.to = to;
        this.price = price;
        this.time = time;

        setLayout(new GridBagLayout());
        setBackground(new Color(255, 240, 219));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);

        int y = 0;

        addLabel("BOOK TICKET", 1, y++, c, 22);
        addLabel("Bus No: " + busNo, 1, y++, c);
        addLabel("From: " + from, 1, y++, c);
        addLabel("To: " + to, 1, y++, c);
        addLabel("Time: " + time, 1, y++, c);
        addLabel("Price: " + price, 1, y++, c);

        tickets = new JComboBox<>(new String[]{"1","2","3","4","5","6"});
        options = new JComboBox<>(new String[]{"regular","pass"});

        c.gridx = 0; c.gridy = y;
        add(new JLabel("Tickets"), c);
        c.gridx = 1;
        add(tickets, c);
        y++;

        c.gridx = 0; c.gridy = y;
        add(new JLabel("Type"), c);
        c.gridx = 1;
        add(options, c);
        y++;

        JButton confirm = new JButton("Confirm");
        JButton payment = new JButton("Payment");

        c.gridx = 0; c.gridy = y;
        add(confirm, c);

        c.gridx = 1;
        add(payment, c);

        confirm.addActionListener(e -> {

            try {
                if (parentFrame.id == null) {
                    JOptionPane.showMessageDialog(this, "User not logged in!");
                    return;
                }

                Connection con = jdbc.getConnection();

                int passengerCount = Integer.parseInt(tickets.getSelectedItem().toString());
                String type = options.getSelectedItem().toString();

                // STEP 1: CREATE TICKET
                String ticketSql =
                        "INSERT INTO ticket(total_pasngr, tick_type, travel_date, user_id, bus_id) VALUES(?,?,?,?,?)";

                PreparedStatement ps1 = con.prepareStatement(ticketSql, Statement.RETURN_GENERATED_KEYS);

                ps1.setInt(1, passengerCount);
                ps1.setString(2, type);
                ps1.setDate(3, new java.sql.Date(System.currentTimeMillis()));
                ps1.setInt(4, Integer.parseInt(parentFrame.id));
                ps1.setInt(5, busId);

                ps1.executeUpdate();

                ResultSet rs = ps1.getGeneratedKeys();
                int tickId = -1;

                if (rs.next()) {
                    tickId = rs.getInt(1);
                }

                // STEP 2: INSERT BOOKING
                String bookingSql =
                        "INSERT INTO booking(bus_id, user_id, tick_id, date_time, status) VALUES(?,?,?,?,?)";

                PreparedStatement ps2 = con.prepareStatement(bookingSql);

                ps2.setInt(1, busId);
                ps2.setInt(2, Integer.parseInt(parentFrame.id));
                ps2.setInt(3, tickId);
                ps2.setDate(4, new java.sql.Date(System.currentTimeMillis()));
                ps2.setString(5, "active");

                ps2.executeUpdate();

                JOptionPane.showMessageDialog(this, "Booking Successful!");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Booking Failed!");
            }
        });

        payment.addActionListener(e -> parentFrame.showPaymentScreen());
    }

    private void addLabel(String text, int x, int y, GridBagConstraints c) {
        addLabel(text, x, y, c, 16);
    }

    private void addLabel(String text, int x, int y, GridBagConstraints c, int size) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Cambria", Font.PLAIN, size));
        c.gridx = x;
        c.gridy = y;
        add(l, c);
    }
}