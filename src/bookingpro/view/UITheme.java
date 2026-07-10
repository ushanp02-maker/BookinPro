package bookingpro.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public final class UITheme {

    public static final Color PRIMARY = new Color(155, 180, 192);
    public static final Color BACKGROUND = new Color(225, 208, 179);
    public static final Color ACCENT = new Color(161, 141, 109);
    public static final Color DANGER = new Color(112, 59, 59);
    public static final Color CARD = new Color(247, 244, 238);
    public static final Color TEXT = new Color(49, 57, 61);
    public static final Color MUTED = new Color(101, 108, 111);
    public static final Color BORDER = new Color(207, 201, 189);

    private UITheme() {
    }

    public static JButton navButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(PRIMARY);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        button.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 10));
        return button;
    }

    public static JButton actionButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static JPanel card(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        return panel;
    }

    public static JTable table(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(38);
        table.setSelectionBackground(new Color(207, 219, 224));
        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(226, 222, 213));
        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));
        return table;
    }
}
