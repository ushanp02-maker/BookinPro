package bookingpro.view;

import bookingpro.dao.PaymentDAO;
import bookingpro.model.Payment;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class PaymentsPanel extends JPanel {

    private final PaymentDAO dao = new PaymentDAO();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Payment ID","Booking ID","Customer","Amount",
                         "Date","Method","Status","Reference"},0) {
        @Override public boolean isCellEditable(int r,int c){return false;}
    };

    private final JTextField bookingId = new JTextField();
    private final JTextField amount = new JTextField();
    private final JTextField paymentDate = new JTextField();
    private final JComboBox<String> method =
            new JComboBox<>(new String[]{"CASH","CARD","BANK_TRANSFER","ONLINE"});
    private final JComboBox<String> status =
            new JComboBox<>(new String[]{"PAID","PENDING","REFUNDED"});
    private final JTextField reference = new JTextField();

    public PaymentsPanel() {
        buildUI();
        loadData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(18,18));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(24,26,26,26));

        JLabel title = new JLabel("Payments");
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        title.setForeground(UITheme.TEXT);
        add(title,BorderLayout.NORTH);

        JTable table = UITheme.table(model);
        JPanel tableCard = UITheme.card(new BorderLayout());
        tableCard.add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel form = UITheme.card(new GridBagLayout());
        form.setPreferredSize(new Dimension(350,0));
        GridBagConstraints g = new GridBagConstraints();
        g.gridx=0; g.weightx=1; g.fill=GridBagConstraints.HORIZONTAL;
        g.insets=new Insets(5,4,5,4);

        int row=0;
        row=addField(form,g,row,"Booking ID",bookingId);
        row=addField(form,g,row,"Amount",amount);
        row=addField(form,g,row,"Payment Date (YYYY-MM-DD)",paymentDate);
        row=addField(form,g,row,"Method",method);
        row=addField(form,g,row,"Status",status);
        row=addField(form,g,row,"Reference Number",reference);

        JButton record=UITheme.actionButton("Record Payment",UITheme.ACCENT);
        JButton refresh=UITheme.actionButton("Refresh",UITheme.PRIMARY);
        JPanel buttons=new JPanel(new GridLayout(1,2,8,0));
        buttons.setOpaque(false);
        buttons.add(record); buttons.add(refresh);
        g.gridy=row; g.insets=new Insets(14,4,4,4);
        form.add(buttons,g);

        record.addActionListener(e->recordPayment());
        refresh.addActionListener(e->loadData());

        JPanel center=new JPanel(new BorderLayout(18,0));
        center.setOpaque(false);
        center.add(tableCard,BorderLayout.CENTER);
        center.add(form,BorderLayout.EAST);
        add(center,BorderLayout.CENTER);
    }

    private int addField(JPanel p,GridBagConstraints g,int row,
                         String text,Component c){
        g.gridy=row++; p.add(new JLabel(text),g);
        c.setPreferredSize(new Dimension(0,36));
        g.gridy=row++; p.add(c,g);
        return row;
    }

    private void recordPayment(){
        try{
            Payment p=new Payment();
            p.setBookingId(Integer.parseInt(bookingId.getText().trim()));
            p.setAmount(new BigDecimal(amount.getText().trim()));
            p.setPaymentDate(LocalDate.parse(paymentDate.getText().trim()));
            p.setPaymentMethod(String.valueOf(method.getSelectedItem()));
            p.setPaymentStatus(String.valueOf(status.getSelectedItem()));
            p.setReferenceNumber(reference.getText().trim());

            if(dao.insert(p)){
                JOptionPane.showMessageDialog(this,"Payment recorded.");
                loadData();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,ex.getMessage(),
                    "Payment Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadData(){
        try{
            model.setRowCount(0);
            for(Object[] row:dao.findAllRows()) model.addRow(row);
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,ex.getMessage(),
                    "Payment Error",JOptionPane.ERROR_MESSAGE);
        }
    }
}
