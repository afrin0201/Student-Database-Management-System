package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentDashboardController extends Controller {

    @FXML private Label name;
    @FXML private Label studentNo;
    @FXML private Label department;
    @FXML private Label level;
    @FXML private Label term;
    @FXML private Label session;
    @FXML private Label hall;
    @FXML private ImageView image;

    private Student student;

    public void init() {


        student=client.student;

        name.setText(student.getName());
        studentNo.setText(String.valueOf(student.getStudentId()));
        department.setText(student.getDepartment());
        level.setText(String.valueOf(student.getLevel()));
        term.setText(String.valueOf(student.getTerm()));
        session.setText(student.getSession());
        if (student.isResident()) {
            hall.setText(student.getHall() + " (Resident)");
        } else {
            hall.setText(student.getHall() + " (Attached)");
        }

        if (student.getImage() != null && !student.getImage().isEmpty()) {
            String path = student.getImage();
            javafx.scene.image.Image img = new javafx.scene.image.Image("file:" + path);
            image.setImage(img);
        }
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
        client.ui.next(3);
        client.updateScene();
    }

    public void result(ActionEvent actionEvent) throws  IOException {
        client.ui.next(2);
        client.updateScene();
    }

    public void course(ActionEvent actionEvent) throws IOException {
        client.ui.next(1);
        client.updateScene();
    }
    public void payment(ActionEvent actionEvent) throws IOException {
        client.ui.next(4);
        client.updateScene();
    }
}
