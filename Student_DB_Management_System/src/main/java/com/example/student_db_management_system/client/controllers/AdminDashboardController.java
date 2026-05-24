package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

public class AdminDashboardController extends AdminController {

    @FXML
    private Label name;

    @FXML
    private Label email;

    private Admin admin;

    public void init() {
        admin = client.admin;
        name.setText(admin.getAdminId());
        email.setText(admin.getEmail());
    }

    @FXML
    public void Logout(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    @FXML
    public void Profile(ActionEvent actionEvent) throws IOException {
        client.ui.next(0);
        client.updateScene();

        // Optionally set username in controller (if needed)
        // You must do it inside the next scene's controller init method
    }

    @FXML
    public void changePassword(ActionEvent actionEvent) throws IOException {
        client.ui.next(4);
        client.updateScene();

        // Set username in controller from client.admin if needed
    }

    @FXML
    public void addteacher(ActionEvent actionEvent) throws IOException {
        client.ui.next(2);
        client.updateScene();
    }

    @FXML
    public void addstudent(ActionEvent actionEvent) throws IOException {
        client.ui.next(3);
        client.updateScene();
    }

    public void courseApproval(ActionEvent actionEvent)  throws IOException{
        client.ui.next(5);
        client.updateScene();
    }

    @FXML
    public void deleteProfile(ActionEvent actionEvent) throws IOException {
        client.ui.next(6); // index of DeleteTypeChooser.fxml
        client.updateScene();
    }

    @FXML
    public void assignCourse(ActionEvent actionEvent) throws IOException {
        client.ui.next(7);  // Assuming index 7 corresponds to your AssignCourse.fxml scene
        client.updateScene();
    }



}
