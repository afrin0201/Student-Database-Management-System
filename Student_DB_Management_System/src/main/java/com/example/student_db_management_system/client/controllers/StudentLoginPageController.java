package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.client.LoginResponseListener;
import com.example.student_db_management_system.shared.Student;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class StudentLoginPageController extends Controller {
    @FXML
    private TextField textField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorMessage;

    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    public void Login(ActionEvent event) {
        String username = textField.getText();
        String password = passwordField.getText();

        // Set the login response listener
        client.readThreadClient.setLoginResponseListener(student -> {
            Platform.runLater(() -> {
                if (student != null) {
                    client.ui.next();
                    client.updateScene();
                } else {
                    errorMessage.setText("Invalid username or password!");
                }
            });
        });

        try {
            // 1. Identify yourself as a student
            client.networkUtil.write("student");

            // 2. Send the login request
            client.networkUtil.write(new LoginRequest(username, password));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void Reset(ActionEvent actionEvent) {
        textField.setText("");
        passwordField.setText("");
        errorMessage.setText("");
    }
}
