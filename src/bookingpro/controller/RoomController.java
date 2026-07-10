package bookingpro.controller;

import bookingpro.dao.RoomDAO;
import bookingpro.model.Room;
import bookingpro.view.RoomsPanel;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RoomController {

    private final RoomsPanel view;
    private final RoomDAO roomDAO = new RoomDAO();

    public RoomController(RoomsPanel view) {
        this.view = view;
        attachEvents();
        loadReferenceData();
        loadRooms();
    }

    private void attachEvents() {
        view.getRefreshButton().addActionListener(e -> loadRooms());
        view.getSearchButton().addActionListener(e -> searchRooms());
        view.getResetButton().addActionListener(e -> {
            view.getSearchField().setText("");
            view.getTypeFilter().setSelectedIndex(0);
            view.getStatusFilter().setSelectedIndex(0);
            loadRooms();
        });
        view.getAddButton().addActionListener(e -> addRoom());
        view.getUpdateButton().addActionListener(e -> updateRoom());
        view.getDeleteButton().addActionListener(e -> deleteRoom());
        view.getClearButton().addActionListener(e -> view.clearForm());
        view.getRoomsTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                populateFormFromSelection();
            }
        });
    }

    private void loadReferenceData() {
        try {
            view.getRoomTypeCombo().removeAllItems();
            view.getTypeFilter().removeAllItems();
            view.getTypeFilter().addItem("All");

            for (String type : roomDAO.findRoomTypes()) {
                view.getRoomTypeCombo().addItem(type);
                view.getTypeFilter().addItem(type);
            }
        } catch (Exception exception) {
            showError(exception);
        }
    }

    public void loadRooms() {
        try {
            fillTable(roomDAO.findAll());
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void searchRooms() {
        try {
            String keyword = view.getSearchField().getText().trim();
            String type = "All".equals(view.getTypeFilter().getSelectedItem())
                    ? "" : String.valueOf(view.getTypeFilter().getSelectedItem());
            String status = "All".equals(view.getStatusFilter().getSelectedItem())
                    ? "" : String.valueOf(view.getStatusFilter().getSelectedItem());

            fillTable(roomDAO.search(keyword, type, status));
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void fillTable(List<Room> rooms) {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        for (Room room : rooms) {
            model.addRow(new Object[]{
                room.getRoomId(),
                room.getRoomNumber(),
                room.getRoomType(),
                room.getFloorNumber(),
                room.getCapacity(),
                room.getPricePerNight(),
                room.getStatus()
            });
        }

        view.getRecordCountLabel().setText(rooms.size() + " records");
    }

    private Room readForm() {
        if (view.getRoomNumberField().getText().trim().isEmpty()
                || view.getRoomTypeCombo().getSelectedItem() == null
                || view.getPriceField().getText().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Room number, room type and price are required."
            );
        }

        Room room = new Room();

        if (!view.getRoomIdField().getText().isBlank()) {
            room.setRoomId(Integer.parseInt(view.getRoomIdField().getText()));
        }

        room.setRoomNumber(view.getRoomNumberField().getText().trim());
        room.setRoomType(String.valueOf(view.getRoomTypeCombo().getSelectedItem()));
        room.setFloorNumber((Integer) view.getFloorSpinner().getValue());
        room.setCapacity((Integer) view.getCapacitySpinner().getValue());
        room.setPricePerNight(
                new BigDecimal(view.getPriceField().getText().trim())
        );
        room.setStatus(String.valueOf(view.getStatusCombo().getSelectedItem()));
        room.setDescription(view.getDescriptionArea().getText().trim());

        return room;
    }

    private void addRoom() {
        try {
            if (roomDAO.insert(readForm())) {
                JOptionPane.showMessageDialog(view, "Room added.");
                view.clearForm();
                loadRooms();
            }
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void updateRoom() {
        try {
            if (view.getRoomIdField().getText().isBlank()) {
                throw new IllegalArgumentException("Select a room first.");
            }

            if (roomDAO.update(readForm())) {
                JOptionPane.showMessageDialog(view, "Room updated.");
                view.clearForm();
                loadRooms();
            }
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void deleteRoom() {
        try {
            if (view.getRoomIdField().getText().isBlank()) {
                throw new IllegalArgumentException("Select a room first.");
            }

            int answer = JOptionPane.showConfirmDialog(
                    view,
                    "Delete the selected room?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION
                    && roomDAO.delete(Integer.parseInt(
                            view.getRoomIdField().getText()))) {
                view.clearForm();
                loadRooms();
            }
        } catch (Exception exception) {
            showError(exception);
        }
    }

    private void populateFormFromSelection() {
        int row = view.getRoomsTable().getSelectedRow();
        if (row < 0) {
            return;
        }

        DefaultTableModel model = view.getTableModel();
        view.getRoomIdField().setText(String.valueOf(model.getValueAt(row, 0)));
        view.getRoomNumberField().setText(String.valueOf(model.getValueAt(row, 1)));
        view.getRoomTypeCombo().setSelectedItem(model.getValueAt(row, 2));
        view.getFloorSpinner().setValue(
                Integer.parseInt(String.valueOf(model.getValueAt(row, 3)))
        );
        view.getCapacitySpinner().setValue(
                Integer.parseInt(String.valueOf(model.getValueAt(row, 4)))
        );
        view.getPriceField().setText(String.valueOf(model.getValueAt(row, 5)));
        view.getStatusCombo().setSelectedItem(model.getValueAt(row, 6));
    }

    private void showError(Exception exception) {
        JOptionPane.showMessageDialog(
                view,
                exception.getMessage(),
                "Rooms Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
