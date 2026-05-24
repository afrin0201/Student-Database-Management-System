package com.example.student_db_management_system.client;

import com.example.student_db_management_system.client.controllers.TeacherController;
import com.example.student_db_management_system.client.controllers.UiStructureTeacher;
import com.example.student_db_management_system.shared.NetworkUtil;
import com.example.student_db_management_system.shared.Teacher;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TeacherClient extends Application {
    public Teacher teacher;
    public UiStructureTeacher ui;
    public NetworkUtil networkUtil;
    public ReadThreadClientTeacher readThreadClientTeacher;
    private Scene scene;

    public TeacherClient() {
        ui = new UiStructureTeacher();
        connectToServer();
    }

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            TeacherController controller = loader.getController();
            controller.setClient(this);

            this.scene = new Scene(root, 1000, 700);
            stage=new Stage();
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
            readThreadClientTeacher = new ReadThreadClientTeacher(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateScene() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    ui.getCurrentScene().getFileName()));
            Parent root = loader.load();

            TeacherController controller = loader.getController();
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
