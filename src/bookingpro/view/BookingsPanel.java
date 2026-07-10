package bookingpro.view;

import bookingpro.dao.BookingDAO;
import bookingpro.model.Booking;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingsPanel extends JPanel {

    private final BookingDAO dao = new BookingDAO();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Customer", "Room", "Check In", "Check Out",
                         "Guests", "Amount", "Status"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    private final JTextField customerId = new JTextField();
    private final JTextField roomId = new JTextField();
    private final JTextField checkIn = new JTextField();
    private final JTextField checkOut = new JTextField();
    private final JSpinner guests = new JSpinner(new SpinnerNumberModel(1,1,100,1));
    private final JTextField amount = new JTextField();
    private final JComboBox<String> status =
            new JComboBox<>(new String[]{"PENDING","CONFIRMED","CHECKED_IN",
                                        "CHECKED_OUT","CANCELLED"});
    private final JTextArea request = new JTextArea(3, 10);

    public BookingsPanel() {
        buildUI();
        loadData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 26, 26));

        JLabel title = new JLabel("Bookings");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(UITheme.TEXT);
        add(title, BorderLayout.NORTH);

        JTable table = UITheme.table(model);
        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(350, 0));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5,4,5,4);

        int row = 0;
        row = addField(form,g,row,"Customer ID",customerId);
        row = addField(form,g,row,"Room ID",roomId);
        row = addField(form,g,row,"Check In (YYYY-MM-DD)",checkIn);
        row = addField(form,g,row,"Check Out (YYYY-MM-DD)",checkOut);
        row = addField(form,g,row,"Guest Count",guests);
        row = addField(form,g,row,"Total Amount",amount);
        row = addField(form,g,row,"Status",status);
        row = addField(form,g,row,"Special Request",new JScrollPane(request));

        JButton add = UITheme.actionButton("Create Booking", UITheme.ACCENT);
        JButton refresh = UITheme.actionButton("Refresh", UITheme.PRIMARY);
        JPanel buttons = new JPanel(new GridLayout(1,2,8,0));
        buttons.setOpaque(false);
        buttons.add(add); buttons.add(refresh);

        g.gridy = row;
        g.insets = new Insets(14,4,4,4);
        form.add(buttons,g);

        add.addActionListener(e -> createBooking());
        refresh.addActionListener(e -> loadData());

        JPanel center = new JPanel(new BorderLayout(18,0));
        center.setOpaque(false);
        center.add(tableCard, BorderLayout.CENTER);
        center.add(form, BorderLayout.EAST);
        add(center, BorderLayout.CENTER);
    }

    private int addField(JPanel panel, GridBagConstraints g, int row,
                         String text, Component component) {
        g.gridy = row++; panel.add(new JLabel(text),g);
        component.setPreferredSize(new Dimension(0,36));
        g.gridy = row++; panel.add(component,g);
        return row;
    }

    private void createBooking() {
        try {
            Booking b = new Booking();
            b.setCustomerId(Integer.parseInt(customerId.getText().trim()));
            b.setRoomId(Integer.parseInt(roomId.getText().trim()));
            b.setCheckInDate(LocalDate.parse(checkIn.getText().trim()));
            b.setCheckOutDate(LocalDate.parse(checkOut.getText().trim()));
            b.setGuestCount((Integer) guests.getValue());
            b.setTotalAmount(new BigDecimal(amount.getText().trim()));
            b.setStatus(String.valueOf(status.getSelectedItem()));
            b.setSpecialRequest(request.getText().trim());

            if (!b.getCheckOutDate().isAfter(b.getCheckInDate())) {
                throw new IllegalArgumentException("Check-out must be after check-in.");
            }

            if (dao.insert(b)) {
                JOptionPane.showMessageDialog(this, "Booking created.");
                loadData();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Booking Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData() {
        try {
            model.setRowCount(0);
            for (Object[] row : dao.findAllRows()) model.addRow(row);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Booking Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
