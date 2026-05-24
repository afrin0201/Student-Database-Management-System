package com.example.student_db_management_system.client;

import com.example.student_db_management_system.client.controllers.AdminController;
import com.example.student_db_management_system.client.controllers.UiStructureAdmin;
import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.NetworkUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdminClient extends Application {
    public Admin admin;
    public UiStructureAdmin ui;
    public NetworkUtil networkUtil;
    public ReadThreadClientAdmin readThreadClientAdmin;
    private Scene scene;
    public AdminClient() {
        ui=new UiStructureAdmin();
        connectToServer();
    }
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            AdminController controller = loader.getController();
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
            readThreadClientAdmin=new ReadThreadClientAdmin(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            AdminController controller = loader.getController();
            controller.setClient(this);
            controller.init();

            scene.setRoot(root);
            root.requestFocus();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
