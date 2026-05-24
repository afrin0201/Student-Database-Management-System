package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.AddTeacherRequest;
import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.Teacher;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;

public class AddTeacher extends AdminController {

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField ugradField;
    @FXML private TextField gradField;
    @FXML private TextField researchField;
    @FXML private TextField passField;
    @FXML private ComboBox<String> departmentComboBox;
    @FXML private Label notification;

    private Admin admin;

    public void init() {
        admin = client.admin;

        if (departmentComboBox.getItems().isEmpty()) {
            departmentComboBox.getItems().addAll("Computer Science And Engineering");
        }


    }

    @FXML
    public void handleAddTeacher(ActionEvent actionEvent) {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dept = departmentComboBox.getSelectionModel().getSelectedItem();
        String email = emailField.getText().trim();
        String ugrad = ugradField.getText().trim();
        String grad = gradField.getText().trim();
        String research = researchField.getText().trim();
        String pass = passField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || dept==null || dept.isEmpty() || email.isEmpty() ||
                ugrad.isEmpty() || grad.isEmpty() || research.isEmpty() || pass.isEmpty()) {
            notification.setText("All fields are required.");
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            notification.setText("Invalid email format.");
            return;
        }

        try {
            Integer.parseInt(id);
        } catch (NumberFormatException e) {
            notification.setText("Teacher ID should be an integer.");
            return;
        }

        Teacher teacher=new Teacher();
        teacher.setId(id);
        teacher.setName(name);
        teacher.setDepartment(dept);
        teacher.setEmail(email);
        teacher.setUndergradSchool(ugrad);
        teacher.setGradSchool(grad);
        teacher.setResearchInterest(research);
        teacher.setPassword(pass);
        teacher.setDateOfBirth(LocalDate.of(2000, 1, 1));


        AddTeacherRequest request = new AddTeacherRequest(teacher);

        client.readThreadClientAdmin.setTeacherAddResponseListener(response -> {
            Platform.runLater(() -> {
                switch (response) {
                    case "exists" -> notification.setText("Teacher with this ID already exists.");
                    case "success" -> {
                        notification.setText("Teacher added successfully.");
                        clearFields();  // reset form
                    }
                    default -> notification.setText("Unexpected server response.");
                }
            });
        });

        try {
            client.networkUtil.write(request);
            notification.setText("Adding teacher...");
        } catch (Exception e) {
            notification.setText("Failed to communicate with server.");
            e.printStackTrace();
        }


    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        departmentComboBox.getSelectionModel().clearSelection();
        emailField.clear();
        passField.clear();
        ugradField.clear();
        gradField.clear();
        researchField.clear();
    }

    @FXML
    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
