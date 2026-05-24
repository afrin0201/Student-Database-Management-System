package com.example.student_db_management_system.client.controllers;


import com.example.student_db_management_system.client.StudentClient;
import com.example.student_db_management_system.shared.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

public class EditProfileController extends Controller {
    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label studentIdLabel;
    @FXML private Label departmentLabel;
    @FXML private Label levelLabel;
    @FXML private Label termLabel;
    @FXML private Label sessionLabel;
    @FXML private Label nidLabel;

    @FXML private TextField emailTextField;
    @FXML private TextField presentAddressTextField;
    @FXML private Label permanentAddressLabel;
    @FXML private Label residenceStatusLabel;
    @FXML private TextField phoneTextField;
    @FXML private TextField bankAcTextField;
    @FXML private Label hallLabel;
    @FXML private DatePicker dobDatePicker;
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
        emailTextField.setText(student.getEmail());
        presentAddressTextField.setText(student.getPresentAddress());
        permanentAddressLabel.setText(student.getPermanentAddress());
        residenceStatusLabel.setText(student.isResident() ? "Resident" : "Attached");
        phoneTextField.setText(student.getPhoneNumber());
        bankAcTextField.setText(student.getBankAccountNo());
        hallLabel.setText(student.getHall());
        dobDatePicker.setValue(student.getDateOfBirth());

        if (student.getImage() != null && !student.getImage().isEmpty()) {
            String path = student.getImage();
            javafx.scene.image.Image img = new javafx.scene.image.Image("file:" + path);
            profileImageView.setImage(img);
        }
    }

    public void saveChanges(ActionEvent actionEvent) {
        student.setEmail(emailTextField.getText());
        student.setPresentAddress(presentAddressTextField.getText());
        student.setPhoneNumber(phoneTextField.getText());
        student.setBankAccountNo(bankAcTextField.getText());

        if (dobDatePicker.getValue() != null) {
            student.setDateOfBirth(dobDatePicker.getValue());
        }

        // new addition
        try {
            client.networkUtil.write(student);  // send updated student to server
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void reset(ActionEvent actionEvent) {
        // Optional: reset to original values if needed
        //var student = Client.map.get(username);
        emailTextField.setText(student.getEmail());
        presentAddressTextField.setText(student.getPresentAddress());
        phoneTextField.setText(student.getPhoneNumber());
        bankAcTextField.setText(student.getBankAccountNo());
        dobDatePicker.setValue(student.getDateOfBirth());
    }

    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
