package com.example.student_db_management_system.client.controllers;

import java.util.List;

public class UiStructure {
    UiScene currentScene;

    public UiStructure() {
        UiScene StudentLoginPage =
                new UiScene("/com/example/student_db_management_system/scenes/StudentLoginPage.fxml");
        UiScene StudentDashboard =
                new UiScene("/com/example/student_db_management_system/scenes/StudentDashboard.fxml");
        UiScene Profile =
                new UiScene("/com/example/student_db_management_system/scenes/Profile.fxml");
        UiScene Course =
                new UiScene("/com/example/student_db_management_system/scenes/Course.fxml");
        UiScene RegisterCourse =
                new UiScene("/com/example/student_db_management_system/scenes/RegisterCourse.fxml");
        UiScene StudentResult =
                new UiScene("/com/example/student_db_management_system/scenes/StudentResult.fxml");
        UiScene Payment =
                new UiScene("/com/example/student_db_management_system/scenes/Payment.fxml");
        UiScene ChangePassword =
                new UiScene("/com/example/student_db_management_system/scenes/ChangePassword.fxml");
        UiScene PaymentOfDinning =
                new UiScene("/com/example/student_db_management_system/scenes/PaymentOfDinning.fxml");
        UiScene PaymentOfHall =
                new UiScene("/com/example/student_db_management_system/scenes/PaymentOfHall.fxml");
        UiScene PaymentOfTuition =
                new UiScene("/com/example/student_db_management_system/scenes/PaymentOfTuition.fxml");
        UiScene EditProfile =
                new UiScene("/com/example/student_db_management_system/scenes/EditProfile.fxml");

        StudentLoginPage.addNextScene(StudentDashboard);

        StudentDashboard.addNextScene(Profile);
        Profile.addNextScene(EditProfile);
        Profile.setPrevScene(StudentDashboard);
        EditProfile.setPrevScene(Profile);

        StudentDashboard.addNextScene(Course);
        Course.addNextScene(RegisterCourse);
        Course.setPrevScene(StudentDashboard);
        RegisterCourse.setPrevScene(Course);

        StudentDashboard.addNextScene(StudentResult);

        StudentDashboard.addNextScene(ChangePassword);
        ChangePassword.setPrevScene(StudentDashboard);

        StudentDashboard.addNextScene(Payment);
        Payment.addNextScene(PaymentOfDinning);
        PaymentOfDinning.setPrevScene(Payment);
        Payment.addNextScene(PaymentOfHall);
        PaymentOfHall.setPrevScene(Payment);
        Payment.addNextScene(PaymentOfTuition);
        PaymentOfTuition.setPrevScene(Payment);
        Payment.setPrevScene(StudentDashboard);

        StudentDashboard.setPrevScene(StudentLoginPage);

        currentScene = StudentLoginPage;
    }

    public UiScene getCurrentScene() {
        return currentScene;
    }

    public void back() {
        currentScene = currentScene.getPrevScene();
    }
    /*
    public void next(int idx) {
        currentScene = currentScene.getNextScenes().get(idx);
    }
    */

    public void next() {
        if (currentScene.getNextScenes() != null && !currentScene.getNextScenes().isEmpty()) {
            currentScene = currentScene.getNextScenes().get(0);
        } else {
            System.err.println("No next scene available from: " + currentScene.getFileName());
            // optionally stay on currentScene or throw an exception or log it
        }
    }
    /*
    public void next() {
        currentScene = currentScene.getNextScenes().get(0);
    }
    */
    public void next(int idx) {
        List<UiScene> nextScenes = currentScene.getNextScenes();
        if (nextScenes != null && idx >= 0 && idx < nextScenes.size()) {
            currentScene = nextScenes.get(idx);
        } else {
            System.err.println("Invalid next scene index: " + idx + " from: " + currentScene.getFileName());
            // optionally stay on currentScene or throw an exception or log it
        }
    }

}
