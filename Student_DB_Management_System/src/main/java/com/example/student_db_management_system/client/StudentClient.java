package com.example.student_db_management_system.client;

import com.example.student_db_management_system.client.controllers.Controller;
import com.example.student_db_management_system.client.controllers.UiStructure;
import com.example.student_db_management_system.shared.NetworkUtil;
import com.example.student_db_management_system.shared.Student;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentClient extends Application {
    public Student student;
    public UiStructure ui;
    public NetworkUtil networkUtil;
    public ReadThreadClient readThreadClient;
    private Scene scene;

    public StudentClient() {
        ui = new UiStructure();
        connectToServer();
    }

    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            Controller controller = loader.getController();
            controller.setClient(this);

            this.scene = new Scene(root, 1000, 700);
            stage.setTitle("Student Database Management System");
            stage.setScene(this.scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void connectToServer() {
        String serverAddress = "127.0.0.1";
        int serverPort = 33334;
        try {
            networkUtil = new NetworkUtil(serverAddress, serverPort);
            readThreadClient = new ReadThreadClient(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            Controller controller = loader.getController();
            controller.setClient(this);
            controller.init();

            scene.setRoot(root);
            root.requestFocus();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
