package bookingpro.view;

import java.awt.*;
import javax.swing.*;

public class ReportsPanel extends JPanel {

    private JComboBox<String> reportTypeCombo;
    private JButton previewButton;
    private JButton savePdfButton;
    private JPanel reportPreviewPanel;
    private JLabel statusLabel;

    public ReportsPanel() {
        buildUI();
        new bookingpro.controller.ReportController(this);
    }

    private void buildUI() {

        setLayout(new BorderLayout(0, 18));
        setBackground(UITheme.BACKGROUND);
        setBorder(
                BorderFactory.createEmptyBorder(
                        24,
                        26,
                        26,
                        26
                )
        );

        // =====================================================
        // PAGE HEADER
        // =====================================================

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JPanel headerTextPanel = new JPanel();
        headerTextPanel.setOpaque(false);
        headerTextPanel.setLayout(
                new BoxLayout(
                        headerTextPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel = new JLabel("Reports");

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        titleLabel.setForeground(UITheme.TEXT);

        JLabel subtitleLabel = new JLabel(
                "Generate, preview and export business reports"
        );

        subtitleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        subtitleLabel.setForeground(UITheme.MUTED);

        headerTextPanel.add(titleLabel);
        headerTextPanel.add(
                Box.createVerticalStrut(4)
        );
        headerTextPanel.add(subtitleLabel);

        headerPanel.add(
                headerTextPanel,
                BorderLayout.WEST
        );

        add(
                headerPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // MAIN REPORT AREA
        // =====================================================

        JPanel mainPanel = new JPanel(
                new BorderLayout(0, 16)
        );

        mainPanel.setOpaque(false);

        // =====================================================
        // REPORT CONTROLS CARD
        // =====================================================

        JPanel controlsCard = UITheme.card(
                new GridBagLayout()
        );

        GridBagConstraints g =
                new GridBagConstraints();

        g.gridy = 0;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel reportTypeLabel =
                new JLabel("Report Type");

        reportTypeLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        reportTypeLabel.setForeground(
                UITheme.TEXT
        );

        g.gridx = 0;
        g.weightx = 0;
        g.insets = new Insets(
                0,
                0,
                0,
                12
        );

        controlsCard.add(
                reportTypeLabel,
                g
        );

        reportTypeCombo =
                new JComboBox<>();

        reportTypeCombo.addItem(
                "Revenue Report"
        );

        reportTypeCombo.addItem(
                "Booking Report"
        );

        reportTypeCombo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        reportTypeCombo.setBackground(
                Color.WHITE
        );

        reportTypeCombo.setPreferredSize(
                new Dimension(
                        240,
                        40
                )
        );

        g.gridx = 1;
        g.weightx = 1;
        g.insets = new Insets(
                0,
                0,
                0,
                14
        );

        controlsCard.add(
                reportTypeCombo,
                g
        );

        previewButton =
                UITheme.actionButton(
                        "Generate Preview",
                        UITheme.ACCENT
                );

        previewButton.setPreferredSize(
                new Dimension(
                        165,
                        40
                )
        );

        previewButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        previewButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        g.gridx = 2;
        g.weightx = 0;
        g.insets = new Insets(
                0,
                0,
                0,
                10
        );

        controlsCard.add(
                previewButton,
                g
        );

        savePdfButton =
                UITheme.actionButton(
                        "Save as PDF",
                        UITheme.PRIMARY
                );

        savePdfButton.setPreferredSize(
                new Dimension(
                        135,
                        40
                )
        );

        savePdfButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        savePdfButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        /*
         * The user should generate a preview before saving.
         * The controller will enable this button after the
         * JasperPrint object has been created.
         */

        savePdfButton.setEnabled(false);

        g.gridx = 3;
        g.insets = new Insets(
                0,
                0,
                0,
                0
        );

        controlsCard.add(
                savePdfButton,
                g
        );

        mainPanel.add(
                controlsCard,
                BorderLayout.NORTH
        );

        // =====================================================
        // JASPER REPORT PREVIEW CARD
        // =====================================================

        JPanel previewCard = UITheme.card(
                new BorderLayout()
        );

        JPanel previewHeader =
                new JPanel(
                        new BorderLayout()
                );

        previewHeader.setOpaque(false);
        previewHeader.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        0,
                        14,
                        0
                )
        );

        JLabel previewTitle =
                new JLabel(
                        "Report Preview"
                );

        previewTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        previewTitle.setForeground(
                UITheme.TEXT
        );

        JLabel previewDescription =
                new JLabel(
                        "Select a report and generate a preview"
                );

        previewDescription.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        previewDescription.setForeground(
                UITheme.MUTED
        );

        JPanel previewHeaderText =
                new JPanel();

        previewHeaderText.setOpaque(false);
        previewHeaderText.setLayout(
                new BoxLayout(
                        previewHeaderText,
                        BoxLayout.Y_AXIS
                )
        );

        previewHeaderText.add(
                previewTitle
        );

        previewHeaderText.add(
                Box.createVerticalStrut(3)
        );

        previewHeaderText.add(
                previewDescription
        );

        previewHeader.add(
                previewHeaderText,
                BorderLayout.WEST
        );

        previewCard.add(
                previewHeader,
                BorderLayout.NORTH
        );

        // This panel will later contain JRViewer.

        reportPreviewPanel =
                new JPanel(
                        new BorderLayout()
                );

        reportPreviewPanel.setBackground(
                new Color(
                        238,
                        234,
                        226
                )
        );

        reportPreviewPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        JPanel emptyPreviewPanel =
                new JPanel(
                        new GridBagLayout()
                );

        emptyPreviewPanel.setBackground(
                new Color(
                        238,
                        234,
                        226
                )
        );

        JPanel emptyMessagePanel =
                new JPanel();

        emptyMessagePanel.setOpaque(false);
        emptyMessagePanel.setLayout(
                new BoxLayout(
                        emptyMessagePanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel emptyTitle =
                new JLabel(
                        "No report generated",
                        SwingConstants.CENTER
                );

        emptyTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        emptyTitle.setForeground(
                UITheme.TEXT
        );

        emptyTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel emptyMessage =
                new JLabel(
                        "Choose a report type and click Generate Preview.",
                        SwingConstants.CENTER
                );

        emptyMessage.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        13
                )
        );

        emptyMessage.setForeground(
                UITheme.MUTED
        );

        emptyMessage.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        emptyMessagePanel.add(
                emptyTitle
        );

        emptyMessagePanel.add(
                Box.createVerticalStrut(8)
        );

        emptyMessagePanel.add(
                emptyMessage
        );

        emptyPreviewPanel.add(
                emptyMessagePanel
        );

        reportPreviewPanel.add(
                emptyPreviewPanel,
                BorderLayout.CENTER
        );

        previewCard.add(
                reportPreviewPanel,
                BorderLayout.CENTER
        );

        // =====================================================
        // STATUS AREA
        // =====================================================

        JPanel statusPanel =
                new JPanel(
                        new BorderLayout()
                );

        statusPanel.setOpaque(false);
        statusPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        12,
                        2,
                        0,
                        2
                )
        );

        statusLabel =
                new JLabel(
                        "Ready"
                );

        statusLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        statusLabel.setForeground(
                UITheme.DANGER
        );

        JLabel helpLabel =
                new JLabel(
                        "Generate a preview before saving the PDF"
                );

        helpLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        helpLabel.setForeground(
                UITheme.MUTED
        );

        statusPanel.add(
                statusLabel,
                BorderLayout.WEST
        );

        statusPanel.add(
                helpLabel,
                BorderLayout.EAST
        );

        previewCard.add(
                statusPanel,
                BorderLayout.SOUTH
        );

        mainPanel.add(
                previewCard,
                BorderLayout.CENTER
        );

        add(
                mainPanel,
                BorderLayout.CENTER
        );
    }

    // =========================================================
    // GETTERS USED BY REPORT CONTROLLER
    // =========================================================

    public JComboBox<String> getReportTypeCombo() {
        return reportTypeCombo;
    }

    public JButton getPreviewButton() {
        return previewButton;
    }

    public JButton getSavePdfButton() {
        return savePdfButton;
    }

    public JPanel getReportPreviewPanel() {
        return reportPreviewPanel;
    }

    public JLabel getStatusLabel() {
        return statusLabel;
    }
}