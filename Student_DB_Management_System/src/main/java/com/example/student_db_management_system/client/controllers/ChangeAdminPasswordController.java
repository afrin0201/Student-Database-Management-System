package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ChangeAdminPasswordController extends AdminController {

    @FXML private PasswordField currentPassword;
    @FXML private TextField visibleCurrentPassword;

    @FXML private PasswordField newPassword;
    @FXML private TextField visibleNewPassword;

    @FXML private PasswordField retypeNewPassword;
    @FXML private TextField visibleRetypeNewPassword;

    @FXML private CheckBox showPasswordCheckBox;

    @FXML private Label notification;

    private Admin admin; // 🔄 Removed username

    public void init() {
        admin = client.admin; // 🔄 Use client-admin
    }

    @FXML
    public void initialize() {
        visibleCurrentPassword.textProperty().bindBidirectional(currentPassword.textProperty());
        visibleNewPassword.textProperty().bindBidirectional(newPassword.textProperty());
        visibleRetypeNewPassword.textProperty().bindBidirectional(retypeNewPassword.textProperty());
    }

    @FXML
    private void togglePasswordVisibility() {
        boolean show = showPasswordCheckBox.isSelected();

        currentPassword.setVisible(!show);
        currentPassword.setManaged(!show);
        visibleCurrentPassword.setVisible(show);
        visibleCurrentPassword.setManaged(show);

        newPassword.setVisible(!show);
        newPassword.setManaged(!show);
        visibleNewPassword.setVisible(show);
        visibleNewPassword.setManaged(show);

        retypeNewPassword.setVisible(!show);
        retypeNewPassword.setManaged(show);
        visibleRetypeNewPassword.setVisible(show);
        visibleRetypeNewPassword.setManaged(show);
    }

    @FXML
    public void change(ActionEvent actionEvent) {
        String currentPass = currentPassword.getText();
        String newPass = newPassword.getText();
        String retypePass = retypeNewPassword.getText();

        if (admin != null && currentPass.equals(admin.getPassword())) { // 🔄 Changed logic
            if (!newPass.equals(retypePass)) {
                notification.setText("New password confirmation is wrong");
            } else {
                admin.setPassword(newPass); // 🔄 Update in memory

                try {
                    client.networkUtil.write(admin); // ✅ New: send updated admin to server
                } catch (IOException e) {
                    e.printStackTrace();
                }

                reset(actionEvent);
                notification.setText("Password changed successfully");
            }
        } else {
            notification.setText("Current password is wrong");
        }
    }

    @FXML
    public void reset(ActionEvent actionEvent) {
        currentPassword.setText("");
        visibleCurrentPassword.setText("");
        newPassword.setText("");
        visibleNewPassword.setText("");
        retypeNewPassword.setText("");
        visibleRetypeNewPassword.setText("");
        notification.setText("");
    }

    @FXML
    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back(); // 🔄 Unified with student version
        client.updateScene();
    }
}
