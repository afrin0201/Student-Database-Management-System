package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.AddStudentRequest;
import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.Student;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AddStudent extends AdminController {

    @FXML
    private TextField idField, nameField, emailField, passField, adviserField;
    @FXML
    private ComboBox<String> levelComboBox, termComboBox, hallComboBox, sessionComboBox, departmentComboBox;
    @FXML
    private CheckBox residentCheckBox;
    @FXML
    private Label notification;

    private Admin admin;

    public void init() {
        admin = client.admin;

        // Initialize ComboBoxes here (in case FXML doesn't set items)
        if(departmentComboBox.getItems().isEmpty()) {
            departmentComboBox.getItems().addAll("Computer Science And Engineering");
        }
        if (levelComboBox.getItems().isEmpty()) {
            levelComboBox.getItems().addAll("1", "2", "3", "4");
        }
        if (termComboBox.getItems().isEmpty()) {
            termComboBox.getItems().addAll("1", "2");
        }
        if (hallComboBox.getItems().isEmpty()) {
            hallComboBox.getItems().addAll(
                    "Titumir Hall",
                    "Shere Bangla Hall",
                    "Dr. M.A Rashid Hall",
                    "Shrawardy Hall",
                    "Ahsanullah Hall",
                    "Kazi Nazrul Islam Hall",
                    "Sony Hall",
                    "Sadhinata Hall"
            );
        }
        if (sessionComboBox.getItems().isEmpty()) {
            List<String> sessions = new ArrayList<>();
            for (int year = 2020; year <= 2030; year++) {
                sessions.add(year + "-" + (year + 1) % 100);
            }
            // Format example: 2020-21, 2021-22, ...
            // Actually the above adds "2020-21" as "2020-21" but (year+1)%100 gives 21, etc.
            // Let's format with leading zeros:
            sessionComboBox.getItems().clear();
            for (int y = 2020; y <= 2030; y++) {
                String sessionStr = String.format("%d-%02d", y, (y + 1) % 100);
                sessionComboBox.getItems().add(sessionStr);
            }
        }


    }

    @FXML
    private void handleAddStudent(javafx.event.ActionEvent actionEvent) {
        String id = idField.getText();
        String name = nameField.getText();
        String dept = departmentComboBox.getSelectionModel().getSelectedItem();
        String email = emailField.getText();
        String pass = passField.getText();
        String adviser = adviserField.getText();
        String hall = hallComboBox.getSelectionModel().getSelectedItem();
        String levelText = levelComboBox.getSelectionModel().getSelectedItem();
        String termText = termComboBox.getSelectionModel().getSelectedItem();
        String session = sessionComboBox.getSelectionModel().getSelectedItem();
        boolean isResident = residentCheckBox.isSelected();

        if (id == null || id.trim().isEmpty() ||
                name == null || name.trim().isEmpty() ||
                pass == null || pass.trim().isEmpty() ||
                adviser == null || adviser.trim().isEmpty() ||
                levelText == null || termText == null || hall == null || session == null || dept ==null) {
            notification.setText("Please fill all required fields.");
            return;
        }


        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            notification.setText("Invalid email format.");
            return;
        }

        try {
            Integer.parseInt(id);
        } catch(NumberFormatException e) {
            notification.setText("Student ID should be an integer.");
            return;
        }

        int level, term;
        try {
            level = Integer.parseInt(levelText);
            term = Integer.parseInt(termText);
        } catch (NumberFormatException e) {
            notification.setText("Level and Term must be valid numbers.");
            return;
        }

        Student student = new Student();
        student.setUsername(id);
        student.setPassword(pass);
        student.setName(name);
        student.setDepartment(dept);
        student.setEmail(email);
        student.setSession(session);
        student.setHall(hall);
        student.setAdviser(adviser);
        student.setLevel(level);
        student.setTerm(term);
        student.setResident(isResident);
        student.setDateOfBirth(LocalDate.of(2000, 1, 1));
        student.setStudentId(Integer.parseInt(id));

        AddStudentRequest request=new AddStudentRequest(student);

        // Register listener for async server response about student addition
        client.readThreadClientAdmin.setStudentAddResponseListener(response -> {
            Platform.runLater(() -> {
                switch (response) {
                    case "exists" -> notification.setText("Student with this ID already exists.");
                    case "success" -> {
                        notification.setText("Student added successfully.");
                        clearFields();  // reset form
                    }
                    default -> notification.setText("Unexpected server response.");
                }
            });
        });

        try {
            client.networkUtil.write(request);
            notification.setText("Adding student...");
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
        adviserField.clear();
        levelComboBox.getSelectionModel().clearSelection();
        termComboBox.getSelectionModel().clearSelection();
        hallComboBox.getSelectionModel().clearSelection();
        sessionComboBox.getSelectionModel().clearSelection();
        residentCheckBox.setSelected(false);
    }

    @FXML
    public void back(javafx.event.ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
