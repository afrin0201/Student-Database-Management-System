package com.example.student_db_management_system.client.controllers;

import java.util.List;

public class UiStructureTeacher {
    UiScene currentScene;
    public UiStructureTeacher() {
        UiScene TeacherLoginPage =
                new UiScene("/com/example/student_db_management_system/scenes/TeacherLoginPage.fxml");
        UiScene TeacherDashboard =
                new UiScene("/com/example/student_db_management_system/scenes/TeacherDashboard.fxml");
        UiScene TeacherProfile =
                new UiScene("/com/example/student_db_management_system/scenes/TeacherProfile.fxml");
        UiScene TeacherEditProfile =
                new UiScene("/com/example/student_db_management_system/scenes/TeacherEditProfile.fxml");
        UiScene ChangePasswordTeacher=
                new UiScene("/com/example/student_db_management_system/scenes/ChangePasswordTeacher.fxml");

        TeacherLoginPage.addNextScene(TeacherDashboard);

        TeacherDashboard.addNextScene(TeacherProfile);
        TeacherProfile.setPrevScene(TeacherDashboard);

        TeacherDashboard.addNextScene(ChangePasswordTeacher);
        ChangePasswordTeacher.setPrevScene(TeacherDashboard);

        TeacherProfile.addNextScene(TeacherEditProfile);
        TeacherEditProfile.setPrevScene(TeacherProfile);

        TeacherDashboard.setPrevScene(TeacherLoginPage);

        currentScene = TeacherLoginPage;
    }
    public UiScene getCurrentScene() {
        return currentScene;
    }

    public void back() {
        currentScene = currentScene.getPrevScene();
    }

    public void next() {
        if (currentScene.getNextScenes() != null && !currentScene.getNextScenes().isEmpty()) {
            currentScene = currentScene.getNextScenes().get(0);
        } else {
            System.err.println("No next scene available from: " + currentScene.getFileName());
        }
    }

    public void next(int idx) {
        List<UiScene> nextScenes = currentScene.getNextScenes();
        if (nextScenes != null && idx >= 0 && idx < nextScenes.size()) {
            currentScene = nextScenes.get(idx);
        } else {
            System.err.println("Invalid next scene index: " + idx + " from: " + currentScene.getFileName());
        }
    }
}

