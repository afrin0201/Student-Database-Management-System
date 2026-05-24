package com.example.student_db_management_system.client.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class DeleteTypeChooserController extends AdminController {

    @FXML
    public void deleteStudent(ActionEvent actionEvent) throws IOException {
        client.ui.next(0); // index of DeleteStudent.fxml
        client.updateScene();
    }

    @FXML
    public void deleteTeacher(ActionEvent actionEvent) throws IOException {
        client.ui.next(1); // index of DeleteTeacher.fxml
        client.updateScene();
    }

    @FXML
    public void goBack(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
