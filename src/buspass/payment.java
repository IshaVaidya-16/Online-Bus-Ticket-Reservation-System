package buspass;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class payment extends JPanel {
    private AppUI parentFrame;

    public payment(AppUI parentFrame) {
        this.parentFrame = parentFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        JPanel paymentPanel = createPayment();
        add(paymentPanel);
    }

    private JPanel createPayment() {

        JPanel paymentPanel = new JPanel(new GridBagLayout());
        paymentPanel.setBackground(new Color(255,240,219));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);

        JLabel title= new JLabel("Scan this QR for payment");
        title.setFont(new Font("Cambria", Font.PLAIN, 20));;
        constraints.gridx=0;
        constraints.gridy=0;
        paymentPanel.add(title,constraints);


        ImageIcon image = new ImageIcon("TYBUSS_FINAL1/bus/src/Bus Ticket QR.jpg");
        image.setImage(image.getImage().getScaledInstance(300, 280, Image.SCALE_DEFAULT));
        JLabel picture = new JLabel(image);
        constraints.gridx=0;
        constraints.gridy=2;
        paymentPanel.add(picture,constraints);

        constraints.gridx = 0;
        constraints.gridy = 9;
        constraints.gridwidth = 2; // Span across two columns
        JButton confirmBookingButton = new JButton("Confirm Booking");
        confirmBookingButton.setBackground(new Color(255,182,64));
        confirmBookingButton.setForeground(Color.WHITE);
        confirmBookingButton.setFocusPainted(false);
        confirmBookingButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        confirmBookingButton.setOpaque(true);
        confirmBookingButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        paymentPanel.add(confirmBookingButton, constraints);

        confirmBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               parentFrame.showHomeScreen();
            }
        });
        return paymentPanel;
    }

}