package bookingpro;

import bookingpro.view.LoginForm;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class BookingPro {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}