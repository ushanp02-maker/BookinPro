package bookingpro.view;

import bookingpro.controller.AuthController;
import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();

    public LoginForm() {
        setTitle("BookingPro Login");
        setSize(980, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridLayout(1, 2));

        JPanel brand = new JPanel(new GridBagLayout());
        brand.setBackground(UITheme.PRIMARY);

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("BookingPro");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 38));
        logo.setForeground(Color.WHITE);

        JLabel message = new JLabel("Hospitality Management System");
        message.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        message.setForeground(Color.WHITE);

        brandText.add(logo);
        brandText.add(Box.createVerticalStrut(8));
        brandText.add(message);
        brand.add(brandText);

        JPanel formSide = new JPanel(new GridBagLayout());
        formSide.setBackground(UITheme.BACKGROUND);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(370, 410));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(8, 10, 8, 10);

        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(UITheme.TEXT);

        g.gridy = 0;
        form.add(title, g);

        JLabel subtitle = new JLabel("Sign in to continue");
        subtitle.setForeground(UITheme.MUTED);
        g.gridy = 1;
        form.add(subtitle, g);

        g.gridy = 2;
        form.add(new JLabel("Username"), g);

        usernameField.setPreferredSize(new Dimension(0, 40));
        g.gridy = 3;
        form.add(usernameField, g);

        g.gridy = 4;
        form.add(new JLabel("Password"), g);

        passwordField.setPreferredSize(new Dimension(0, 40));
        g.gridy = 5;
        form.add(passwordField, g);

        JButton loginButton = UITheme.actionButton("Login", UITheme.ACCENT);
        loginButton.setPreferredSize(new Dimension(0, 42));
        g.gridy = 6;
        g.insets = new Insets(18, 10, 8, 10);
        form.add(loginButton, g);

        JButton signUpButton = new JButton("Create an account");
        signUpButton.setForeground(UITheme.DANGER);
        signUpButton.setBackground(UITheme.CARD);
        signUpButton.setBorderPainted(false);
        signUpButton.setFocusPainted(false);
        g.gridy = 7;
        g.insets = new Insets(5, 10, 8, 10);
        form.add(signUpButton, g);

        AuthController controller = new AuthController();
        loginButton.addActionListener(e -> controller.login(this));
        passwordField.addActionListener(e -> controller.login(this));

        signUpButton.addActionListener(e -> {
            dispose();
            new SignUpForm().setVisible(true);
        });

        formSide.add(form);
        root.add(brand);
        root.add(formSide);
        setContentPane(root);
    }

    public JTextField getUsernameField() { return usernameField; }
    public JPasswordField getPasswordField() { return passwordField; }
}
