package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

public class TeacherDashboardController extends TeacherController {

    @FXML private Label name;

    @FXML private Label department;

    private Teacher teacher;

    public void init() {

        teacher=client.teacher;

        name.setText(teacher.getName());
        department.setText(teacher.getDepartment());

    }

    public void Logout(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    public void Profile(ActionEvent actionEvent) throws IOException {
        client.ui.next(0);
        client.updateScene();
    }

    public void changePassword(ActionEvent actionEvent) throws IOException {
        client.ui.next(1);
        client.updateScene();
    }
}