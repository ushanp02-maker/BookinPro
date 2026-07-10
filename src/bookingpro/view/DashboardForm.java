package bookingpro.view;

import bookingpro.controller.AuthController;
import bookingpro.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardForm extends JFrame {

    private final User loggedUser;
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final Map<String, JButton> navigationButtons = new LinkedHashMap<>();

    public DashboardForm(User loggedUser) {
        this.loggedUser = loggedUser;
        buildDashboardUI();
    }

    private void buildDashboardUI() {
        setTitle("BookingPro");
        setSize(1450, 900);
        setMinimumSize(new Dimension(1200, 740));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BACKGROUND);

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(UITheme.PRIMARY);
        sidebar.setBorder(BorderFactory.createEmptyBorder(24, 16, 20, 16));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(BorderFactory.createEmptyBorder(0, 12, 30, 12));

        JLabel logo = new JLabel("BookingPro");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Hospitality Management");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(Color.WHITE);

        brand.add(logo);
        brand.add(Box.createVerticalStrut(4));
        brand.add(subtitle);

        JPanel navigation = new JPanel();
        navigation.setOpaque(false);
        navigation.setLayout(new BoxLayout(navigation, BoxLayout.Y_AXIS));

        addNavigationButton(navigation, "Dashboard", "dashboard");
        addNavigationButton(navigation, "Rooms", "rooms");
        addNavigationButton(navigation, "Bookings", "bookings");
        addNavigationButton(navigation, "Customers", "customers");
        addNavigationButton(navigation, "Payments", "payments");
        addNavigationButton(navigation, "Reports", "reports");

        JPanel account = new JPanel();
        account.setOpaque(false);
        account.setLayout(new BoxLayout(account, BoxLayout.Y_AXIS));

        JLabel name = new JLabel(loggedUser.getFullName());
        name.setFont(new Font("Segoe UI", Font.BOLD, 13));
        name.setForeground(Color.WHITE);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel role = new JLabel(loggedUser.getRole());
        role.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        role.setForeground(Color.WHITE);
        role.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton logout = UITheme.navButton("Logout");
        logout.setBackground(UITheme.DANGER);
        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        logout.addActionListener(e -> new AuthController().logout(this));

        account.add(name);
        account.add(Box.createVerticalStrut(3));
        account.add(role);
        account.add(Box.createVerticalStrut(14));
        account.add(logout);

        sidebar.add(brand, BorderLayout.NORTH);
        sidebar.add(navigation, BorderLayout.CENTER);
        sidebar.add(account, BorderLayout.SOUTH);

        contentPanel.add(new DashboardPanel(), "dashboard");
        contentPanel.add(new RoomsPanel(), "rooms");
        contentPanel.add(new BookingsPanel(), "bookings");
        contentPanel.add(new CustomersPanel(), "customers");
        contentPanel.add(new PaymentsPanel(), "payments");
        contentPanel.add(new ReportsPanel(), "reports");

        root.add(sidebar, BorderLayout.WEST);
        root.add(contentPanel, BorderLayout.CENTER);
        setContentPane(root);

        showModule("dashboard");
    }

    private void addNavigationButton(JPanel navigation,
                                     String text, String cardName) {
        JButton button = UITheme.navButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.addActionListener(e -> showModule(cardName));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.getBackground().equals(UITheme.PRIMARY)) {
                    button.setBackground(new Color(174, 195, 204));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!button.getForeground().equals(UITheme.TEXT)) {
                    button.setBackground(UITheme.PRIMARY);
                }
            }
        });

        navigationButtons.put(cardName, button);
        navigation.add(button);
        navigation.add(Box.createVerticalStrut(7));
    }

    private void showModule(String cardName) {
        cardLayout.show(contentPanel, cardName);

        for (Map.Entry<String, JButton> entry : navigationButtons.entrySet()) {
            JButton button = entry.getValue();

            if (entry.getKey().equals(cardName)) {
                button.setBackground(UITheme.CARD);
                button.setForeground(UITheme.TEXT);
            } else {
                button.setBackground(UITheme.PRIMARY);
                button.setForeground(Color.WHITE);
            }
        }
    }
}
