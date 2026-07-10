package bookingpro.controller;

import bookingpro.dao.UserDAO;
import bookingpro.model.User;
import bookingpro.view.DashboardForm;
import bookingpro.view.LoginForm;
import bookingpro.view.SignUpForm;
import javax.swing.*;

public class AuthController {

    private final UserDAO userDAO = new UserDAO();

    public void login(LoginForm view) {
        String username = view.getUsernameField().getText().trim();
        String password = new String(view.getPasswordField().getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Enter username and password.");
            return;
        }

        try {
            User user = userDAO.login(username, password);

            if (user == null) {
                JOptionPane.showMessageDialog(
                        view,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            view.dispose();
            new DashboardForm(user).setVisible(true);

        } catch (Exception exception) {
            JOptionPane.showMessageDialog(
                    view,
                    "Database error: " + exception.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void register(SignUpForm view) {
        String fullName = view.getFullNameField().getText().trim();
        String username = view.getUsernameField().getText().trim();
        String password = new String(view.getPasswordField().getPassword());
        String confirm = new String(view.getConfirmPasswordField().getPassword());

        if (fullName.isEmpty() || username.isEmpty()
                || password.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete all fields.");
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(view, "Passwords do not match.");
            return;
        }

        try {
            if (userDAO.usernameExists(username)) {
                JOptionPane.showMessageDialog(view, "Username already exists.");
                return;
            }

            User user = new User();
            user.setFullName(fullName);
            user.setUsername(username);
            user.setPassword(password);

            if (userDAO.register(user)) {
                JOptionPane.showMessageDialog(view, "Account created successfully.");
                view.dispose();
                new LoginForm().setVisible(true);
            }
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(
                    view,
                    "Database error: " + exception.getMessage(),
                    "Registration Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void logout(JFrame currentFrame) {
        int answer = JOptionPane.showConfirmDialog(
                currentFrame,
                "Are you sure you want to log out?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {
            currentFrame.dispose();
            new LoginForm().setVisible(true);
        }
    }
}
