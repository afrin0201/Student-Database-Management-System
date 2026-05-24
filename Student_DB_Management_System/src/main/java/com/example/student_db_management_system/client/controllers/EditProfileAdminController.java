package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Admin;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import java.io.IOException;

public class EditProfileAdminController extends AdminController {

    @FXML private Label usernameLabel;
    @FXML private Label nameLabel;
    @FXML private Label adminIdLabel;
    @FXML private Label genderLabel;

    @FXML private TextField emailTextField;
    @FXML private TextField phoneTextField;
    @FXML private TextField addressTextField;
    @FXML private TextField nationalIdTextField;
    //@FXML private TextField bloodGroupTextField;
    @FXML private DatePicker dobDatePicker;

    @FXML private Label designationLabel;
    @FXML private ImageView profileImageView;
    @FXML
    private ComboBox<String> bloodgroup;

    private Admin admin;

    public void init() {
        admin=client.admin;

        bloodgroup.getItems().addAll(
                "A+",
                "A-",
                "B+",
                "B-",
                "O+",
                "O-",
                "AB+",
                "AB-"
        );

            usernameLabel.setText("Username: " + admin.getName());
            nameLabel.setText(admin.getName());
            adminIdLabel.setText(admin.getAdminId());

            emailTextField.setText(admin.getEmail() != null ? admin.getEmail() : "");
            phoneTextField.setText(admin.getPhoneNumber() != null ? admin.getPhoneNumber() : "");
            addressTextField.setText(admin.getAddress() != null ? admin.getAddress() : "");
            nationalIdTextField.setText(admin.getNationalId() != null ? admin.getNationalId() : "");
            //bloodGroupTextField.setText(admin.getBloodGroup() != null ? admin.getBloodGroup() : "");
            bloodgroup.getSelectionModel().select(admin.getBloodGroup());
            genderLabel.setText(admin.getGender() != null ? admin.getGender() : "Not set");

            if (admin.getDateOfBirth() != null) {
                dobDatePicker.setValue(admin.getDateOfBirth());
            } else {
                dobDatePicker.setValue(null);
            }

            designationLabel.setText(admin.getDesignation() != null ? admin.getDesignation() : "Not set");

            if (admin.getPhotoUrl() != null && !admin.getPhotoUrl().isEmpty()) {
                profileImageView.setImage(new Image("file:" + admin.getPhotoUrl()));
            }


    }

    @FXML
    private void saveChanges(ActionEvent event) {
        admin.setEmail(emailTextField.getText());
        admin.setPhoneNumber(phoneTextField.getText());
        admin.setAddress(addressTextField.getText());
        admin.setNationalId(nationalIdTextField.getText());
        admin.setBloodGroup(bloodgroup.getSelectionModel().getSelectedItem());
        if (dobDatePicker.getValue() != null) {
            admin.setDateOfBirth(dobDatePicker.getValue());
        }
        try {
            client.networkUtil.write(admin);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void reset(ActionEvent event) {
        emailTextField.setText(admin.getEmail());
        phoneTextField.setText(admin.getPhoneNumber());
        addressTextField.setText(admin.getAddress());
        nationalIdTextField.setText(admin.getNationalId());
        //bloodGroupTextField.setText(admin.getBloodGroup());
        bloodgroup.getSelectionModel().select(admin.getBloodGroup());
        dobDatePicker.setValue(admin.getDateOfBirth());
    }

    @FXML
    public void back(ActionEvent event) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
