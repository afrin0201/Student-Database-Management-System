package com.example.student_db_management_system.client.controllers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class AdminLoginPageController extends AdminController {

    @FXML
    private TextField textField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField visiblePasswordField;

    @FXML
    private CheckBox showPasswordCheckBox;

    @FXML
    private Label errorMessage;

    @FXML
    private void togglePasswordVisibility() {
        if (showPasswordCheckBox.isSelected()) {
            visiblePasswordField.setText(passwordField.getText());
            visiblePasswordField.setVisible(true);
            visiblePasswordField.setManaged(true);
            passwordField.setVisible(false);
            passwordField.setManaged(false);
        } else {
            passwordField.setText(visiblePasswordField.getText());
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            visiblePasswordField.setVisible(false);
            visiblePasswordField.setManaged(false);
        }
    }

    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    public void Login(ActionEvent actionEvent) throws IOException {
        String username = textField.getText();
        String password = showPasswordCheckBox.isSelected()
                ? visiblePasswordField.getText()
                : passwordField.getText();

        client.readThreadClientAdmin.setLoginResponseListener(admin -> {
            Platform.runLater(() -> {
                if (client.admin != null) {
                    client.ui.next();
                    client.updateScene();
                } else {
                    errorMessage.setText("Invalid username or password!");
                }
            });
        });
        try {
            // 1. Identify as admin
            client.networkUtil.write("admin");

            // 2. Send login credentials
            client.networkUtil.write(new LoginRequest(username, password));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void Reset(ActionEvent actionEvent) {
        textField.setText("");
        passwordField.setText("");
        visiblePasswordField.setText("");
        errorMessage.setText("");
    }
}