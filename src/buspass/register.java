package buspass;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.*;

public class register extends JPanel {

    private AppUI parentFrame;

    private JTextField tname;
    private JTextField userfield;
    private JTextField pwdfield;
    private JTextField tage;
    private JTextField genderfield;
    private JTextArea tadd;
    private JTextField email;

    private JLabel alt;
    private JLabel text1;
    private JLabel text2;

    private JCheckBox term;

    Connection conn = null;

    public register(AppUI parentFrame) {
        this.parentFrame = parentFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        add(createRegister(), BorderLayout.CENTER);
    }

    private JPanel createRegister() {

        conn = jdbc.getConnection();

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(255, 240, 219));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 7, 7, 7);
        c.anchor = GridBagConstraints.WEST;

        JLabel title = new JLabel("Registration Form");
        title.setFont(new Font("Cambria", Font.BOLD, 26));
        c.gridx = 1;
        c.gridy = 0;
        panel.add(title, c);

        // NAME
        c.gridx = 0;
        c.gridy = 1;
        panel.add(new JLabel("Name:"), c);

        tname = new JTextField(15);
        c.gridx = 1;
        panel.add(tname, c);

        // EMAIL
        c.gridx = 0;
        c.gridy = 2;
        panel.add(new JLabel("Email:"), c);

        email = new JTextField(15);
        c.gridx = 1;
        panel.add(email, c);

        text2 = new JLabel();
        text2.setForeground(Color.RED);
        c.gridx = 2;
        panel.add(text2, c);

        // USERNAME
        c.gridx = 0;
        c.gridy = 3;
        panel.add(new JLabel("Username:"), c);

        userfield = new JTextField(15);
        c.gridx = 1;
        panel.add(userfield, c);

        alt = new JLabel("Username already taken");
        alt.setForeground(Color.RED);
        alt.setVisible(false);
        c.gridx = 2;
        panel.add(alt, c);

        text1 = new JLabel();
        text1.setForeground(Color.RED);
        c.gridx = 3;
        panel.add(text1, c);

        // PASSWORD
        c.gridx = 0;
        c.gridy = 4;
        panel.add(new JLabel("Password:"), c);

        pwdfield = new JTextField(15);
        c.gridx = 1;
        panel.add(pwdfield, c);

        // DOB
        c.gridx = 0;
        c.gridy = 5;
        panel.add(new JLabel("DOB:"), c);

        tage = new JTextField(15);
        c.gridx = 1;
        panel.add(tage, c);

        // GENDER
        c.gridx = 0;
        c.gridy = 6;
        panel.add(new JLabel("Gender:"), c);

        genderfield = new JTextField(15);
        c.gridx = 1;
        panel.add(genderfield, c);

        // ADDRESS
        c.gridx = 0;
        c.gridy = 7;
        panel.add(new JLabel("Address:"), c);

        tadd = new JTextArea(3, 15);
        c.gridx = 1;
        panel.add(tadd, c);

        // TERMS
        term = new JCheckBox("I agree to terms");
        c.gridx = 1;
        c.gridy = 8;
        panel.add(term, c);

        // BUTTONS
        JButton sub = new JButton("Submit");
        JButton reset = new JButton("Reset");

        c.gridx = 0;
        c.gridy = 9;
        panel.add(sub, c);

        c.gridx = 1;
        panel.add(reset, c);

        // ================= SUBMIT =================
        sub.addActionListener(e -> {

            String Name = tname.getText();
            String Uname = userfield.getText();
            String Pwd = pwdfield.getText();
            String Age = tage.getText();
            String Gender = genderfield.getText();
            String Address = tadd.getText();
            String Email = email.getText();

            if (Name.isEmpty() || Uname.isEmpty() || Pwd.isEmpty()
                    || Age.isEmpty() || Gender.isEmpty()
                    || Address.isEmpty() || Email.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            try {
                Statement s = jdbc.getConnection().createStatement();

                s.executeUpdate(
                        "INSERT INTO user(fullname,email,gender,dob,username,password,address) VALUES('"
                                + Name + "','" + Email + "','" + Gender + "','" + Age + "','"
                                + Uname + "','" + Pwd + "','" + Address + "')"
                );

                JOptionPane.showMessageDialog(this, "Account Created Successfully!");

                parentFrame.showLoginScreen();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ================= RESET =================
        reset.addActionListener(e -> {
            tname.setText("");
            userfield.setText("");
            pwdfield.setText("");
            tage.setText("");
            genderfield.setText("");
            tadd.setText("");
            email.setText("");
            term.setSelected(false);
        });

        // ================= EMAIL VALIDATION =================
        email.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {

                String pattern = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

                if (!Pattern.matches(pattern, email.getText())) {
                    text2.setText("Invalid Email");
                } else {
                    text2.setText("");
                }
            }
        });

        // ================= USERNAME CHECK =================
        userfield.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {

                try {
                    Statement s = jdbc.getConnection().createStatement();
                    ResultSet rs = s.executeQuery(
                            "SELECT * FROM user WHERE username='" + userfield.getText() + "'"
                    );

                    if (rs.next()) {
                        alt.setVisible(true);
                    } else {
                        alt.setVisible(false);
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        return panel;
    }
}