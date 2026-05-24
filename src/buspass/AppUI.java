package buspass;

import javax.swing.*;

public class AppUI {

    private JFrame frame;
    private JPanel currentPanel;
    private JMenuBar menuBar;

    public String id;   // user_id from login

    // store last booking (for history)
    public String lastBusNo;
    public String lastFrom;
    public String lastTo;
    public String lastTime;
    public String lastPrice;
    public String lastTicket;
    public String lastType;

    public AppUI() {

        frame = new JFrame("Bus Reservation System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 500);
        frame.setLocationRelativeTo(null);

        menuBar = new JMenuBar();

        JMenu ticketmenu = new JMenu("Ticket");

        JMenuItem historyItem = new JMenuItem("History");

        historyItem.addActionListener(e -> {

            String busDetails =
                    "Bus: " + lastBusNo +
                            ", From: " + lastFrom +
                            ", To: " + lastTo +
                            ", Time: " + lastTime +
                            ", Price: " + lastPrice;

            history h = new history(this.id,busDetails, lastTicket, lastType);
            h.setVisible(true);
        });

        ticketmenu.add(historyItem);

        frame.setJMenuBar(menuBar);
        menuBar.add(ticketmenu);

        showMainScreen();
    }

    public void setLastBooking(String busNo, String from, String to,
                               String time, String price,
                               String ticket, String type) {

        this.lastBusNo = busNo;
        this.lastFrom = from;
        this.lastTo = to;
        this.lastTime = time;
        this.lastPrice = price;
        this.lastTicket = ticket;
        this.lastType = type;
    }

    public void showMainScreen() {
        switchPanel(new MainPanel(this));
    }

    public void showLoginScreen() {
        switchPanel(new login(this));
    }

    public void showRegisterScreen() {
        switchPanel(new register(this));
    }

    public void showHomeScreen() {
        switchPanel(new homepage(this));
    }

    public void showPaymentScreen() {
        switchPanel(new payment(this));
    }

    public void ShowBookingScreen(int busId, String busNo, String from, String to, String price, String time) {
        switchPanel(new booking(this, busId, busNo, from, to, price, time));
    }


    public void showDetailsScreen() {
        switchPanel(new busdetails(this));
    }

    private void switchPanel(JPanel panel) {

        if (currentPanel != null) {
            frame.getContentPane().remove(currentPanel);
        }

        currentPanel = panel;
        frame.getContentPane().add(currentPanel);

        frame.revalidate();
        frame.repaint();
    }

    public void start() {
        frame.setVisible(true);
    }
}