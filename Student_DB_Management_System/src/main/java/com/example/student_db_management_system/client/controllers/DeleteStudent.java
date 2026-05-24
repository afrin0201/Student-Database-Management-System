package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.DeleteStudentRequest;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class DeleteStudent extends AdminController {

    @FXML private TextField idField;
    @FXML private Label notification;

    public void init() {
        client.readThreadClientAdmin.setStudentDeleteResponseListener(response -> {
            Platform.runLater(() -> {
                switch (response) {
                    case "success" -> {
                        notification.setText("Student deleted successfully.");
                        clearFields();
                    }
                    case "not_found" -> notification.setText("Student with this ID not found.");
                    default -> notification.setText("Unexpected server response.");
                }
            });
        });
    }

    @FXML
    public void handleDeleteStudent(ActionEvent actionEvent) {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            notification.setText("Student ID is required.");
            return;
        }

        try {
            Integer.parseInt(id);  // Optional validation
        } catch (NumberFormatException e) {
            notification.setText("Student ID should be an integer.");
            return;
        }

        DeleteStudentRequest request = new DeleteStudentRequest(id);

        try {
            client.networkUtil.write(request);
            notification.setText("Deleting student...");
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