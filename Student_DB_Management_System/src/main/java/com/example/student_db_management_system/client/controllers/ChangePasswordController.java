package com.example.student_db_management_system.client.controllers;


import com.example.student_db_management_system.shared.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class ChangePasswordController extends Controller {
    @FXML private TextField currentPassword;
    @FXML private TextField newPassword;
    @FXML private TextField retypeNewPassword;
    @FXML private Label notification;
    private Student student;
    public void init() {
        student=client.student;
    }
    public void change(ActionEvent actionEvent) {
        if(currentPassword.getText().equals(student.getPassword())) {
            if(!newPassword.getText().equals(retypeNewPassword.getText())) {
                notification.setText("New password confirmation is wrong");
            }
            else {
                student.setPassword(newPassword.getText());
                reset(actionEvent);
                notification.setText("Password changing process is successful");

                try {
                client.networkUtil.write(student);  // send updated student to server
                } catch (IOException e) {
                    e.printStackTrace();
                }

            }
        }
        else {
            notification.setText("Current password is wrong");
        }
    }
    public void reset(ActionEvent actionEvent) {
        currentPassword.setText("");
        newPassword.setText("");
        retypeNewPassword.setText("");
        notification.setText("");
    }
    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
