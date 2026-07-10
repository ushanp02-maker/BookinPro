package bookingpro.view;

import bookingpro.controller.AuthController;
import javax.swing.*;
import java.awt.*;

public class SignUpForm extends JFrame {

    private final JTextField fullNameField = new JTextField();
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmPasswordField = new JPasswordField();

    public SignUpForm() {
        setTitle("BookingPro Sign Up");
        setSize(620, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.BACKGROUND);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(440, 530));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(7, 12, 7, 12);

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(UITheme.TEXT);
        g.gridy = 0;
        form.add(title, g);

        JLabel subtitle = new JLabel("New accounts are created as staff users");
        subtitle.setForeground(UITheme.MUTED);
        g.gridy = 1;
        form.add(subtitle, g);

        String[] labels = {"Full Name", "Username", "Password", "Confirm Password"};
        JComponent[] fields = {
            fullNameField, usernameField, passwordField, confirmPasswordField
        };

        int row = 2;
        for (int i = 0; i < labels.length; i++) {
            g.gridy = row++;
            form.add(new JLabel(labels[i]), g);
            fields[i].setPreferredSize(new Dimension(0, 40));
            g.gridy = row++;
            form.add(fields[i], g);
        }

        JButton createButton = UITheme.actionButton("Create Account", UITheme.ACCENT);
        createButton.setPreferredSize(new Dimension(0, 42));
        g.gridy = row++;
        g.insets = new Insets(18, 12, 7, 12);
        form.add(createButton, g);

        JButton backButton = new JButton("Back to login");
        backButton.setForeground(UITheme.DANGER);
        backButton.setBackground(UITheme.CARD);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        g.gridy = row;
        g.insets = new Insets(5, 12, 7, 12);
        form.add(backButton, g);

        AuthController controller = new AuthController();
        createButton.addActionListener(e -> controller.register(this));
        backButton.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        root.add(form);
        setContentPane(root);
    }

    public JTextField getFullNameField() { return fullNameField; }
    public JTextField getUsernameField() { return usernameField; }
    public JPasswordField getPasswordField() { return passwordField; }
    public JPasswordField getConfirmPasswordField() { return confirmPasswordField; }
}
