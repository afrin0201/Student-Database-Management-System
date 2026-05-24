package com.example.student_db_management_system.client.controllers;


import com.example.student_db_management_system.shared.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class PaymentController extends Controller {
    @FXML private Label currentBalance;
    @FXML private Label AC;
    private String username;
    private Student student;
    public void init() {
        student=client.student;
    }
    public void Dinning(ActionEvent actionEvent) throws IOException {
        client.ui.next(0);
        client.updateScene();
    }
    public void Hall(ActionEvent actionEvent) throws IOException {
        client.ui.next(1);
        client.updateScene();
    }
    public void Tuition(ActionEvent actionEvent) throws IOException {
        client.ui.next(2);
        client.updateScene();
    }
    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
