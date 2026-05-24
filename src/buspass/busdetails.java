package buspass;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class busdetails extends JPanel {

    public AppUI parentFrame;
    private JTable table;

    public busdetails(AppUI parentFrame) {

        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Bus_id");
        model.addColumn("Bus_no");
        model.addColumn("Source");
        model.addColumn("Destination");
        model.addColumn("Time");
        model.addColumn("Price");

        try {
            ResultSet rs = new jdbc().getBusData();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("bus_id"),
                        rs.getInt("bus_no"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("timing"),
                        rs.getInt("price")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton bookButton = new JButton("Book Ticket");
        add(bookButton, BorderLayout.SOUTH);

        bookButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a bus");
                return;
            }

            int busId = Integer.parseInt(table.getValueAt(row, 0).toString());
            String busNo = table.getValueAt(row, 1).toString();
            String from = table.getValueAt(row, 2).toString();
            String to = table.getValueAt(row, 3).toString();
            String time = table.getValueAt(row, 4).toString();
            String price = table.getValueAt(row, 5).toString();

            parentFrame.ShowBookingScreen(busId, busNo, from, to, price, time);
        });
    }
}