package bookingpro.view;

import bookingpro.controller.RoomController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RoomsPanel extends JPanel {

    private final JTextField searchField = new JTextField();
    private final JComboBox<String> typeFilter = new JComboBox<>();
    private final JComboBox<String> statusFilter =
            new JComboBox<>(new String[]{"All", "AVAILABLE", "OCCUPIED",
                                        "RESERVED", "MAINTENANCE", "INACTIVE"});

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Room Number", "Room Type", "Floor",
                         "Capacity", "Price Per Night", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable roomsTable = UITheme.table(tableModel);
    private final JLabel recordCountLabel = new JLabel("0 records");

    private final JTextField roomIdField = new JTextField();
    private final JTextField roomNumberField = new JTextField();
    private final JComboBox<String> roomTypeCombo = new JComboBox<>();
    private final JSpinner floorSpinner =
            new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
    private final JSpinner capacitySpinner =
            new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JTextField priceField = new JTextField();
    private final JComboBox<String> statusCombo =
            new JComboBox<>(new String[]{"AVAILABLE", "OCCUPIED",
                                        "RESERVED", "MAINTENANCE", "INACTIVE"});
    private final JTextArea descriptionArea = new JTextArea(4, 10);

    private final JButton searchButton =
            UITheme.actionButton("Search", UITheme.ACCENT);
    private final JButton resetButton =
            UITheme.actionButton("Reset", UITheme.PRIMARY);
    private final JButton refreshButton =
            UITheme.actionButton("Refresh", UITheme.PRIMARY);
    private final JButton addButton =
            UITheme.actionButton("Add Room", UITheme.PRIMARY);
    private final JButton updateButton =
            UITheme.actionButton("Update", UITheme.ACCENT);
    private final JButton deleteButton =
            UITheme.actionButton("Delete", UITheme.DANGER);
    private final JButton clearButton =
            UITheme.actionButton("Clear", UITheme.PRIMARY);

    public RoomsPanel() {
        buildUI();
        new RoomController(this);
    }

    private void buildUI() {
        setLayout(new BorderLayout(0, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 26, 26));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);

        JLabel title = new JLabel("Rooms");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(UITheme.TEXT);

        heading.add(title, BorderLayout.WEST);
        heading.add(refreshButton, BorderLayout.EAST);

        JPanel filters = UITheme.card(new FlowLayout(FlowLayout.LEFT, 12, 0));
        searchField.setPreferredSize(new Dimension(220, 38));
        typeFilter.setPreferredSize(new Dimension(150, 38));
        statusFilter.setPreferredSize(new Dimension(150, 38));
        searchButton.setPreferredSize(new Dimension(95, 38));
        resetButton.setPreferredSize(new Dimension(95, 38));

        filters.add(new JLabel("Room Number"));
        filters.add(searchField);
        filters.add(new JLabel("Room Type"));
        filters.add(typeFilter);
        filters.add(new JLabel("Status"));
        filters.add(statusFilter);
        filters.add(searchButton);
        filters.add(resetButton);

        JPanel north = new JPanel(new BorderLayout(0, 15));
        north.setOpaque(false);
        north.add(heading, BorderLayout.NORTH);
        north.add(filters, BorderLayout.CENTER);

        JPanel tableCard = UITheme.card(new BorderLayout(0, 12));
        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);

        JLabel recordsTitle = new JLabel("Room Records");
        recordsTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        recordsTitle.setForeground(UITheme.TEXT);

        tableHeader.add(recordsTitle, BorderLayout.WEST);
        tableHeader.add(recordCountLabel, BorderLayout.EAST);

        tableCard.add(tableHeader, BorderLayout.NORTH);
        tableCard.add(new JScrollPane(roomsTable), BorderLayout.CENTER);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(340, 0));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 4, 5, 4);

        int row = 0;
        JLabel formTitle = new JLabel("Room Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridy = row++;
        form.add(formTitle, g);

        roomIdField.setEditable(false);
        row = addField(form, g, row, "Room ID", roomIdField);
        row = addField(form, g, row, "Room Number", roomNumberField);
        row = addField(form, g, row, "Room Type", roomTypeCombo);
        row = addField(form, g, row, "Floor", floorSpinner);
        row = addField(form, g, row, "Capacity", capacitySpinner);
        row = addField(form, g, row, "Price Per Night", priceField);
        row = addField(form, g, row, "Status", statusCombo);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        row = addField(form, g, row, "Description",
                new JScrollPane(descriptionArea));

        JPanel buttons = new JPanel(new GridLayout(2, 2, 8, 8));
        buttons.setOpaque(false);
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        g.gridy = row;
        g.insets = new Insets(14, 4, 4, 4);
        form.add(buttons, g);

        JPanel center = new JPanel(new BorderLayout(18, 0));
        center.setOpaque(false);
        center.add(tableCard, BorderLayout.CENTER);
        center.add(form, BorderLayout.EAST);

        add(north, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }

    private int addField(JPanel panel, GridBagConstraints g, int row,
                         String label, Component component) {
        g.gridy = row++;
        panel.add(new JLabel(label), g);
        component.setPreferredSize(new Dimension(0, 36));
        g.gridy = row++;
        panel.add(component, g);
        return row;
    }

    public void clearForm() {
        roomIdField.setText("");
        roomNumberField.setText("");
        floorSpinner.setValue(0);
        capacitySpinner.setValue(1);
        priceField.setText("");
        descriptionArea.setText("");
        if (roomTypeCombo.getItemCount() > 0) roomTypeCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        roomsTable.clearSelection();
    }

    public JTextField getSearchField() { return searchField; }
    public JComboBox<String> getTypeFilter() { return typeFilter; }
    public JComboBox<String> getStatusFilter() { return statusFilter; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTable getRoomsTable() { return roomsTable; }
    public JLabel getRecordCountLabel() { return recordCountLabel; }
    public JTextField getRoomIdField() { return roomIdField; }
    public JTextField getRoomNumberField() { return roomNumberField; }
    public JComboBox<String> getRoomTypeCombo() { return roomTypeCombo; }
    public JSpinner getFloorSpinner() { return floorSpinner; }
    public JSpinner getCapacitySpinner() { return capacitySpinner; }
    public JTextField getPriceField() { return priceField; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JTextArea getDescriptionArea() { return descriptionArea; }
    public JButton getSearchButton() { return searchButton; }
    public JButton getResetButton() { return resetButton; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getAddButton() { return addButton; }
    public JButton getUpdateButton() { return updateButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getClearButton() { return clearButton; }
}
