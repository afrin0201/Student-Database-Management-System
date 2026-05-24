package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import java.io.IOException;

public class TeacherEditProfileController extends TeacherController {

    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label teacherIdLabel;
    @FXML private Label genderLabel;

    @FXML private TextField emailTextField;
    @FXML private TextField phoneTextField;
    @FXML private TextField addressTextField;
    @FXML private TextField nationalIdTextField;
    @FXML private TextField bloodGroupTextField;
    @FXML private TextField researchInterestTextField;
    @FXML private TextField personalWebsiteTextField;

    @FXML private DatePicker dobDatePicker;
    @FXML private DatePicker joiningDatePicker;

    @FXML private ImageView profileImageView;


    private Teacher teacher;

    public void init() {
        teacher=client.teacher;

        usernameLabel.setText("Username: " + teacher.getName());
        nameLabel.setText(teacher.getName());
        teacherIdLabel.setText(teacher.getId());

        emailTextField.setText(teacher.getEmail() != null ? teacher.getEmail() : "");
        phoneTextField.setText(teacher.getPhoneNumber() != null ? teacher.getPhoneNumber() : "");
        addressTextField.setText(teacher.getAddress() != null ? teacher.getAddress() : "");
        nationalIdTextField.setText(teacher.getNationalId() != null ? teacher.getNationalId() : "");
        bloodGroupTextField.setText(teacher.getBloodGroup() != null ? teacher.getBloodGroup() : "");

        // designationTextField.setText(teacher.getDesignation() != null ? teacher.getDesignation() : "");
        //officeRoomTextField.setText(teacher.getOfficeRoom() != null ? teacher.getOfficeRoom() : "");

        researchInterestTextField.setText(teacher.getResearchInterest() != null ? teacher.getResearchInterest() : "");
        personalWebsiteTextField.setText(teacher.getPersonalWebsite() != null ? teacher.getPersonalWebsite() : "");

        genderLabel.setText(teacher.getGender() != null ? teacher.getGender() : "Not set");

        dobDatePicker.setValue(teacher.getDateOfBirth());
        joiningDatePicker.setValue(teacher.getJoiningDate());

        if (teacher.getProfilePictureUrl() != null && !teacher.getProfilePictureUrl().isEmpty()) {
            profileImageView.setImage(new Image("file:" + teacher.getProfilePictureUrl()));
        }
    }

    @FXML
    private void saveChanges(ActionEvent event) {

        teacher.setEmail(emailTextField.getText());
        teacher.setPhoneNumber(phoneTextField.getText());
        teacher.setAddress(addressTextField.getText());
        teacher.setNationalId(nationalIdTextField.getText());
        teacher.setBloodGroup(bloodGroupTextField.getText());
        teacher.setResearchInterest(researchInterestTextField.getText());
        teacher.setPersonalWebsite(personalWebsiteTextField.getText());
        teacher.setDateOfBirth(dobDatePicker.getValue());
        teacher.setJoiningDate(joiningDatePicker.getValue());

        try {
            client.networkUtil.write(teacher);  // send updated teacher to server
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void reset(ActionEvent event) {
        emailTextField.setText(teacher.getEmail() != null ? teacher.getEmail() : "");
        phoneTextField.setText(teacher.getPhoneNumber() != null ? teacher.getPhoneNumber() : "");
        addressTextField.setText(teacher.getAddress() != null ? teacher.getAddress() : "");
        nationalIdTextField.setText(teacher.getNationalId() != null ? teacher.getNationalId() : "");
        bloodGroupTextField.setText(teacher.getBloodGroup() != null ? teacher.getBloodGroup() : "");
    }

    @FXML
    private void back(ActionEvent event) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}