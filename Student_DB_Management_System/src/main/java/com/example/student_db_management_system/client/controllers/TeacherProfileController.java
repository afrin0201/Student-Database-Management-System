package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Teacher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.IOException;
import java.util.Objects;
import java.time.format.DateTimeFormatter;

public class TeacherProfileController extends TeacherController {

    @FXML private Label nameLabel;
    @FXML private Label emailLabel;
    @FXML private Label departmentLabel;
    @FXML private Label designationLabel;
    @FXML private Label phoneLabel;
    @FXML private Label officeRoomLabel;
    @FXML private Label undergradSchoolLabel;
    @FXML private Label gradSchoolLabel;
    @FXML private Label researchInterestLabel;
    @FXML private Label genderLabel;
    @FXML private Label bloodGroupLabel;
    @FXML private Label nationalIdLabel;
    @FXML private Label addressLabel;
    @FXML private Label personalWebsiteLabel;
    @FXML private Label joiningDateLabel;
    @FXML private Label dobLabel;
    @FXML private ImageView profileImageView;

    private Teacher teacher;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");

    public void init() {
        teacher=client.teacher;

        nameLabel.setText(teacher.getName());
        emailLabel.setText(teacher.getEmail());
        departmentLabel.setText(teacher.getDepartment());
        designationLabel.setText(!Objects.equals(teacher.getDesignation(), "null") && !teacher.getDesignation().isEmpty() ? teacher.getDesignation() : "Not set");
        phoneLabel.setText(!Objects.equals(teacher.getPhoneNumber(), "null") && !teacher.getPhoneNumber().isEmpty() ? teacher.getPhoneNumber() : "Not set");
        officeRoomLabel.setText(!Objects.equals(teacher.getOfficeRoom(), "null") && !teacher.getOfficeRoom().isEmpty() ? teacher.getOfficeRoom() : "Not set");
        undergradSchoolLabel.setText(!Objects.equals(teacher.getUndergradSchool(), "null") && !teacher.getUndergradSchool().isEmpty() ? teacher.getUndergradSchool() : "Not set");
        gradSchoolLabel.setText(!Objects.equals(teacher.getGradSchool(), "null") && !teacher.getGradSchool().isEmpty() ? teacher.getGradSchool() : "Not set");
        researchInterestLabel.setText(!Objects.equals(teacher.getResearchInterest(), "null") && !teacher.getResearchInterest().isEmpty() ? teacher.getResearchInterest() : "Not set");
        genderLabel.setText(!Objects.equals(teacher.getGender(), "null") && !teacher.getGender().isEmpty() ? teacher.getGender() : "Not set");
        bloodGroupLabel.setText(!Objects.equals(teacher.getBloodGroup(), "null") && !teacher.getBloodGroup().isEmpty() ? teacher.getBloodGroup() : "Not set");
        nationalIdLabel.setText(!Objects.equals(teacher.getNationalId(), "null") && !teacher.getNationalId().isEmpty() ? teacher.getNationalId() : "Not set");
        addressLabel.setText(!Objects.equals(teacher.getAddress(), "null") && !teacher.getAddress().isEmpty() ? teacher.getAddress() : "Not set");
        personalWebsiteLabel.setText(!Objects.equals(teacher.getPersonalWebsite(), "null") && !teacher.getPersonalWebsite().isEmpty() ? teacher.getPersonalWebsite() : "Not set");

        joiningDateLabel.setText(teacher.getJoiningDate() != null ? teacher.getJoiningDate().format(formatter) : "Not set");
        dobLabel.setText(teacher.getDateOfBirth() != null ? teacher.getDateOfBirth().format(formatter) : "Not set");

        if (teacher.getProfilePictureUrl() != null && !teacher.getProfilePictureUrl().isEmpty()) {
            try {
                Image image = new Image("file:" + teacher.getProfilePictureUrl());
                profileImageView.setImage(image);
            } catch (Exception e) {
                System.out.println("Failed to load profile picture: " + e.getMessage());
            }
        }
    }

    @FXML
    private void back(ActionEvent event) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    @FXML
    private void editProfile(ActionEvent event) throws IOException {
        client.ui.next();
        client.updateScene();
    }
}
