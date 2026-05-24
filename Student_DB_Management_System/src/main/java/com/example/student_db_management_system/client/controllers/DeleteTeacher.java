package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.DeleteTeacherRequest;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class DeleteTeacher extends AdminController {

    @FXML private TextField idField;
    @FXML private Label notification;

    public void init() {
        client.readThreadClientAdmin.setTeacherDeleteResponseListener(response -> {
            Platform.runLater(() -> {
                switch (response) {
                    case "success" -> {
                        notification.setText("Teacher deleted successfully.");
                        clearFields();
                    }
                    case "not_found" -> notification.setText("Teacher with this ID not found.");
                    default -> notification.setText("Unexpected server response.");
                }
            });
        });
    }

    @FXML
    public void handleDeleteTeacher(ActionEvent actionEvent) {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            notification.setText("Teacher ID is required.");
            return;
        }

        try {
            Integer.parseInt(id);  // Ensure ID is integer-like (optional, depends on your ID system)
        } catch (NumberFormatException e) {
            notification.setText("Teacher ID should be an integer.");
            return;
        }

        DeleteTeacherRequest request = new DeleteTeacherRequest(id);

        try {
            client.networkUtil.write(request);
            notification.setText("Deleting teacher...");
        } catch (IOException e) {
            notification.setText("Failed to communicate with server.");
            e.printStackTrace();
        }
    }

    private void clearFields() {
        idField.clear();
    }

    @FXML
    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
