package bookingpro.view;

import bookingpro.dao.CustomerDAO;
import bookingpro.model.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomersPanel extends JPanel {

    private final CustomerDAO dao = new CustomerDAO();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Full Name", "NIC / Passport",
                         "Phone", "Email", "Address"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    private final JTable table = UITheme.table(model);
    private final JTextField id = new JTextField();
    private final JTextField name = new JTextField();
    private final JTextField nic = new JTextField();
    private final JTextField phone = new JTextField();
    private final JTextField email = new JTextField();
    private final JTextArea address = new JTextArea(3, 10);

    public CustomersPanel() {
        buildUI();
        loadData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(18, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 26, 26));

        JLabel title = new JLabel("Customers");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(UITheme.TEXT);
        add(title, BorderLayout.NORTH);

        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(350, 0));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 4, 5, 4);

        id.setEditable(false);
        int row = 0;
        row = addField(form, g, row, "Customer ID", id);
        row = addField(form, g, row, "Full Name", name);
        row = addField(form, g, row, "NIC / Passport", nic);
        row = addField(form, g, row, "Phone", phone);
        row = addField(form, g, row, "Email", email);
        row = addField(form, g, row, "Address", new JScrollPane(address));

        JButton add = UITheme.actionButton("Add", UITheme.PRIMARY);
        JButton update = UITheme.actionButton("Update", UITheme.ACCENT);
        JButton delete = UITheme.actionButton("Delete", UITheme.DANGER);
        JButton clear = UITheme.actionButton("Clear", UITheme.PRIMARY);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 8, 8));
        buttons.setOpaque(false);
        buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(clear);

        g.gridy = row;
        g.insets = new Insets(14, 4, 4, 4);
        form.add(buttons, g);

        add.addActionListener(e -> addCustomer());
        update.addActionListener(e -> updateCustomer());
        delete.addActionListener(e -> deleteCustomer());
        clear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillForm();
        });

        JPanel center = new JPanel(new BorderLayout(18, 0));
        center.setOpaque(false);
        center.add(tableCard, BorderLayout.CENTER);
        center.add(form, BorderLayout.EAST);
        add(center, BorderLayout.CENTER);
    }

    private int addField(JPanel panel, GridBagConstraints g, int row,
                         String text, Component component) {
        g.gridy = row++;
        panel.add(new JLabel(text), g);
        component.setPreferredSize(new Dimension(0, 36));
        g.gridy = row++;
        panel.add(component, g);
        return row;
    }

    private Customer readForm() {
        if (name.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required.");
        }

        Customer c = new Customer();
        if (!id.getText().isBlank()) c.setCustomerId(Integer.parseInt(id.getText()));
        c.setFullName(name.getText().trim());
        c.setNicPassport(nic.getText().trim());
        c.setPhone(phone.getText().trim());
        c.setEmail(email.getText().trim());
        c.setAddress(address.getText().trim());
        return c;
    }

    private void addCustomer() {
        try {
            if (dao.insert(readForm())) {
                clearForm();
                loadData();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void updateCustomer() {
        try {
            if (id.getText().isBlank()) throw new IllegalArgumentException("Select a customer.");
            if (dao.update(readForm())) {
                clearForm();
                loadData();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void deleteCustomer() {
        try {
            if (id.getText().isBlank()) throw new IllegalArgumentException("Select a customer.");
            if (JOptionPane.showConfirmDialog(this, "Delete selected customer?",
                    "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                dao.delete(Integer.parseInt(id.getText()));
                clearForm();
                loadData();
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadData() {
        try {
            model.setRowCount(0);
            for (Customer c : dao.findAll()) {
                model.addRow(new Object[]{c.getCustomerId(), c.getFullName(),
                    c.getNicPassport(), c.getPhone(), c.getEmail(), c.getAddress()});
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        id.setText(String.valueOf(model.getValueAt(row, 0)));
        name.setText(String.valueOf(model.getValueAt(row, 1)));
        nic.setText(String.valueOf(model.getValueAt(row, 2)));
        phone.setText(String.valueOf(model.getValueAt(row, 3)));
        email.setText(String.valueOf(model.getValueAt(row, 4)));
        address.setText(String.valueOf(model.getValueAt(row, 5)));
    }

    private void clearForm() {
        id.setText(""); name.setText(""); nic.setText("");
        phone.setText(""); email.setText(""); address.setText("");
        table.clearSelection();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Customers Error", JOptionPane.ERROR_MESSAGE);
    }
}
