package bookingpro.view;

import bookingpro.dao.DashboardDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;

public class DashboardPanel extends JPanel {

    private final JLabel totalRooms = numberLabel();
    private final JLabel occupiedRooms = numberLabel();
    private final JLabel availableRooms = numberLabel();
    private final JLabel todayBookings = numberLabel();
    private final JLabel revenue = numberLabel();
    private final JLabel pendingBookings = numberLabel();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Booking ID", "Customer", "Room", "Check In",
                         "Check Out", "Amount", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public DashboardPanel() {
        buildUI();
        loadData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(0, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 26, 26));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(UITheme.TEXT);

        JButton refresh = UITheme.actionButton("Refresh", UITheme.PRIMARY);
        refresh.setPreferredSize(new Dimension(110, 38));
        refresh.addActionListener(e -> loadData());

        heading.add(title, BorderLayout.WEST);
        heading.add(refresh, BorderLayout.EAST);

        JPanel stats = new JPanel(new GridLayout(2, 3, 15, 15));
        stats.setOpaque(false);

        stats.add(statCard("Total Rooms", totalRooms));
        stats.add(statCard("Occupied Rooms", occupiedRooms));
        stats.add(statCard("Available Rooms", availableRooms));
        stats.add(statCard("Bookings Today", todayBookings));
        stats.add(statCard("Total Revenue", revenue));
        stats.add(statCard("Pending Bookings", pendingBookings));

        JPanel top = new JPanel(new BorderLayout(0, 18));
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        top.add(stats, BorderLayout.CENTER);

        JTable table = UITheme.table(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);

        JPanel tableCard = UITheme.card(new BorderLayout(0, 12));
        JLabel tableTitle = new JLabel("Recent Bookings");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tableTitle.setForeground(UITheme.TEXT);
        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(scroll, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(tableCard, BorderLayout.CENTER);
    }

    private JPanel statCard(String title, JLabel value) {
        JPanel card = UITheme.card(new BorderLayout());
        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(UITheme.MUTED);
        card.add(label, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private static JLabel numberLabel() {
        JLabel label = new JLabel("0");
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(UITheme.TEXT);
        return label;
    }

    public final void loadData() {
        DashboardDAO dao = new DashboardDAO();

        try {
            totalRooms.setText(String.valueOf(
                    dao.count("SELECT COUNT(*) FROM rooms")));
            occupiedRooms.setText(String.valueOf(
                    dao.count("SELECT COUNT(*) FROM rooms WHERE status='OCCUPIED'")));
            availableRooms.setText(String.valueOf(
                    dao.count("SELECT COUNT(*) FROM rooms WHERE status='AVAILABLE'")));
            todayBookings.setText(String.valueOf(
                    dao.count("SELECT COUNT(*) FROM bookings WHERE DATE(created_at)=CURDATE()")));
            pendingBookings.setText(String.valueOf(
                    dao.count("SELECT COUNT(*) FROM bookings WHERE status='PENDING'")));

            BigDecimal total = dao.totalRevenue();
            revenue.setText(String.format("LKR %,.2f", total));

            model.setRowCount(0);
            for (Object[] row : dao.recentBookings()) {
                model.addRow(row);
            }
        } catch (Exception exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "Dashboard data could not be loaded: "
                            + exception.getMessage()
            );
        }
    }
}
