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

public class ProfileController extends Controller {
    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label studentIdLabel;
    @FXML private Label departmentLabel;
    @FXML private Label levelLabel;
    @FXML private Label termLabel;
    @FXML private Label sessionLabel;
    @FXML private Label nidLabel;
    @FXML private Label emailLabel;
    @FXML private Label presentAddressLabel;
    @FXML private Label permanentAddressLabel;
    @FXML private Label residenceStatusLabel;
    @FXML private Label phoneLabel;
    @FXML private Label bankAcLabel;
    @FXML private Label hallLabel;
    @FXML private Label dobLabel;
    @FXML private ImageView profileImageView;


    private Student student;

    public void init() {
        student=client.student;

        usernameLabel.setText("Username: " + student.getUsername());
        nameLabel.setText(student.getName());
        studentIdLabel.setText(String.valueOf(student.getStudentId()));
        departmentLabel.setText(student.getDepartment());
        levelLabel.setText(String.valueOf(student.getLevel()));
        termLabel.setText(String.valueOf(student.getTerm()));
        sessionLabel.setText(student.getSession());
        nidLabel.setText(student.getNid());
        emailLabel.setText(student.getEmail());
        presentAddressLabel.setText(student.getPresentAddress());
        permanentAddressLabel.setText(student.getPermanentAddress());
        residenceStatusLabel.setText(student.isResident() ? "Resident" : "Attached");
        phoneLabel.setText(student.getPhoneNumber());
        bankAcLabel.setText(student.getBankAccountNo());
        hallLabel.setText(student.getHall());
        dobLabel.setText((student.getDateOfBirth()).toString());

        if (student.getImage() != null && !student.getImage().isEmpty()) {
            String path = student.getImage();
            javafx.scene.image.Image img = new javafx.scene.image.Image("file:" + path);
            profileImageView.setImage(img);
        }
    }
    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
    public void editProfile(ActionEvent actionEvent) throws IOException {
        client.ui.next();
        client.updateScene();
    }

}
