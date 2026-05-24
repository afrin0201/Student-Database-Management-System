package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class AdminProfileController extends AdminController {

    @FXML private Label adminIdLabel;
    @FXML private Label nameLabel;
    @FXML private Label emailLabel;
    @FXML private Label phoneLabel;
    @FXML private Label addressLabel;
    @FXML private Label genderLabel;
    @FXML private Label dobLabel;
    @FXML private Label bloodGroupLabel;
    @FXML private Label nationalIdLabel;
    @FXML private Label joiningDateLabel;
    @FXML private Label designationLabel;
    @FXML private ImageView profileImageView;

    private Admin admin;

    public void init() {
        admin=client.admin;
        adminIdLabel.setText(admin.getAdminId());
        nameLabel.setText(admin.getName());
        emailLabel.setText(admin.getEmail());

        phoneLabel.setText(validField(admin.getPhoneNumber()));
        addressLabel.setText(validField(admin.getAddress()));
        genderLabel.setText(validField(admin.getGender()));
        dobLabel.setText(admin.getDateOfBirth() != null ? admin.getDateOfBirth().toString() : "Not set");
        bloodGroupLabel.setText(validField(admin.getBloodGroup()));
        nationalIdLabel.setText(validField(admin.getNationalId()));
        joiningDateLabel.setText(admin.getJoiningDate() != null ? admin.getJoiningDate().toString() : "Not set");
        designationLabel.setText(validField(admin.getDesignation()));
        if (admin.getPhotoUrl() != null && !admin.getPhotoUrl().isEmpty()) {
            Image img = new Image("file:" + admin.getPhotoUrl());
            profileImageView.setImage(img);
        }
    }



    private String validField(String value) {
        return value != null && !value.isEmpty() && !"null".equals(value) ? value : "Not set";
    }

    @FXML
    public void back(ActionEvent event) {
        client.ui.back();
        client.updateScene();
    }

    @FXML
    public void editProfile(ActionEvent actionEvent) {
        client.ui.next();
        client.updateScene();
    }
}

