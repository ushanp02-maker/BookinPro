package bookingpro.controller;

import bookingpro.database.DatabaseConnection;
import bookingpro.view.ReportsPanel;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.swing.JRViewer;

public class ReportController {

    private final ReportsPanel view;
    private JasperPrint jasperPrint;

    public ReportController(ReportsPanel view) {
        this.view = view;

        view.getPreviewButton().addActionListener(this::previewReport);
        view.getSavePdfButton().addActionListener(this::savePdf);
    }

    private void previewReport(ActionEvent event) {

        view.getPreviewButton().setEnabled(false);
        view.getSavePdfButton().setEnabled(false);
        view.getStatusLabel().setText("Generating report preview...");

        try {

            Object selectedItem =
                    view.getReportTypeCombo().getSelectedItem();

            if (selectedItem == null) {
                throw new IllegalArgumentException(
                        "Please select a report type."
                );
            }

            String selectedReport = selectedItem.toString();
            String reportPath;

            if ("Revenue Report".equals(selectedReport)) {

                reportPath =
                        "/bookingpro/reports/RevenueReport.jasper";

            } else if ("Booking Report".equals(selectedReport)) {

                reportPath =
                        "/bookingpro/reports/BookingReport.jasper";

            } else {

                throw new IllegalArgumentException(
                        "Unsupported report type: " + selectedReport
                );
            }

            try (
                InputStream reportStream =
                        ReportController.class.getResourceAsStream(
                                reportPath
                        )
            ) {

                if (reportStream == null) {
                    throw new JRException(
                            "Could not find the compiled report:\n"
                            + reportPath
                            + "\n\nMake sure the .jasper file is inside "
                            + "src/bookingpro/reports."
                    );
                }

                JasperReport report =
                        (JasperReport) JRLoader.loadObject(
                                reportStream
                        );

                Map<String, Object> parameters =
                        new HashMap<>();

                try (
                    Connection connection =
                            DatabaseConnection.getConnection()
                ) {

                    if (connection == null) {
                        throw new JRException(
                                "The database connection could not be created."
                        );
                    }

                    jasperPrint =
                            JasperFillManager.fillReport(
                                    report,
                                    parameters,
                                    connection
                            );
                }
            }

            JRViewer viewer =
                    new JRViewer(jasperPrint);

            view.getReportPreviewPanel().removeAll();

            view.getReportPreviewPanel().setLayout(
                    new BorderLayout()
            );

            view.getReportPreviewPanel().add(
                    viewer,
                    BorderLayout.CENTER
            );

            view.getReportPreviewPanel().revalidate();
            view.getReportPreviewPanel().repaint();

            view.getSavePdfButton().setEnabled(true);

            view.getStatusLabel().setText(
                    "Preview generated successfully."
            );

        } catch (JRException exception) {

            jasperPrint = null;

            view.getStatusLabel().setText(
                    "Could not generate the report."
            );

            JOptionPane.showMessageDialog(
                    view,
                    "Could not generate the report.\n\n"
                    + getErrorMessage(exception),
                    "Jasper Report Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception exception) {

            jasperPrint = null;

            view.getStatusLabel().setText(
                    "An unexpected error occurred."
            );

            JOptionPane.showMessageDialog(
                    view,
                    getErrorMessage(exception),
                    "Report Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            view.getPreviewButton().setEnabled(true);
        }
    }

    private void savePdf(ActionEvent event) {

        if (jasperPrint == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please generate a report preview first.",
                    "No Report Generated",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String selectedReport =
                String.valueOf(
                        view.getReportTypeCombo().getSelectedItem()
                );

        String defaultFileName =
                selectedReport.replace(" ", "_") + ".pdf";

        JFileChooser chooser =
                new JFileChooser();

        chooser.setDialogTitle("Save Report as PDF");

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "PDF Documents (*.pdf)",
                        "pdf"
                )
        );

        chooser.setSelectedFile(
                new File(defaultFileName)
        );

        int option =
                chooser.showSaveDialog(view);

        if (option != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile =
                chooser.getSelectedFile();

        String filePath =
                selectedFile.getAbsolutePath();

        if (!filePath.toLowerCase().endsWith(".pdf")) {
            filePath += ".pdf";
        }

        File pdfFile =
                new File(filePath);

        if (pdfFile.exists()) {

            int overwrite =
                    JOptionPane.showConfirmDialog(
                            view,
                            "This file already exists.\n"
                            + "Do you want to replace it?",
                            "Replace Existing File",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {

            view.getSavePdfButton().setEnabled(false);
            view.getStatusLabel().setText(
                    "Saving PDF..."
            );

            JasperExportManager.exportReportToPdfFile(
                    jasperPrint,
                    filePath
            );

            view.getStatusLabel().setText(
                    "PDF saved successfully."
            );

            JOptionPane.showMessageDialog(
                    view,
                    "Report saved successfully.\n\n"
                    + filePath,
                    "PDF Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (JRException exception) {

            view.getStatusLabel().setText(
                    "Could not save the PDF."
            );

            JOptionPane.showMessageDialog(
                    view,
                    "Could not save the PDF.\n\n"
                    + getErrorMessage(exception),
                    "PDF Export Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {

            view.getSavePdfButton().setEnabled(
                    jasperPrint != null
            );
        }
    }

    private String getErrorMessage(Throwable exception) {

        Throwable current = exception;
        String message = null;

        while (current != null) {

            if (
                current.getMessage() != null
                && !current.getMessage().isBlank()
            ) {
                message = current.getMessage();
            }

            current = current.getCause();
        }

        if (message == null || message.isBlank()) {
            return exception.getClass().getSimpleName();
        }

        return message;
    }
}