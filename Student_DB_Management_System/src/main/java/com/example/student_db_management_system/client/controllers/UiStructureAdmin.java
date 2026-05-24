package com.example.student_db_management_system.client.controllers;

import java.util.List;

public class UiStructureAdmin {
    UiScene currentScene;
    public UiStructureAdmin() {
        UiScene AdminLoginPage =
                new UiScene("/com/example/student_db_management_system/scenes/AdminLoginPage.fxml");
        UiScene AdminDashboard =
                new UiScene("/com/example/student_db_management_system/scenes/AdminDashboard.fxml");
        UiScene AdminProfile =
                new UiScene("/com/example/student_db_management_system/scenes/AdminProfile.fxml");
        UiScene AdminProfileEdit =
                new UiScene("/com/example/student_db_management_system/scenes/AdminEditProfile.fxml");
        UiScene ResultPublish =
                new UiScene("/com/example/student_db_management_system/scenes/ResultPublish.fxml");
        UiScene AddTeacher =
                new UiScene("/com/example/student_db_management_system/scenes/AddTeacher.fxml");
        UiScene AddStudent =
                new UiScene("/com/example/student_db_management_system/scenes/AddStudent.fxml");
        UiScene ChangePasswordAdmin =
                new UiScene("/com/example/student_db_management_system/scenes/ChangePasswordAdmin.fxml");
        UiScene CourseApproval =
                new UiScene("/com/example/student_db_management_system/scenes/AdminCourseApproval.fxml");
        UiScene DeleteTypeChooser =
                new UiScene("/com/example/student_db_management_system/scenes/DeleteTypeChooser.fxml");
        UiScene DeleteStudent =
                new UiScene("/com/example/student_db_management_system/scenes/DeleteStudent.fxml");
        UiScene DeleteTeacher =
                new UiScene("/com/example/student_db_management_system/scenes/DeleteTeacher.fxml");
        UiScene AssignCourse =
                new UiScene("/com/example/student_db_management_system/scenes/AdminAssignCourse.fxml");

        // Scene navigation setup
        AdminLoginPage.addNextScene(AdminDashboard);
        AdminDashboard.setPrevScene(AdminLoginPage);

        AdminDashboard.addNextScene(AdminProfile);
        AdminProfile.setPrevScene(AdminDashboard);
        AdminProfile.addNextScene(AdminProfileEdit);
        AdminProfileEdit.setPrevScene(AdminProfile);

        AdminDashboard.addNextScene(ResultPublish);
        ResultPublish.setPrevScene(AdminDashboard);

        AdminDashboard.addNextScene(AddTeacher);
        AddTeacher.setPrevScene(AdminDashboard);

        AdminDashboard.addNextScene(AddStudent);
        AddStudent.setPrevScene(AdminDashboard);

        AdminDashboard.addNextScene(ChangePasswordAdmin);
        ChangePasswordAdmin.setPrevScene(AdminDashboard);

        AdminDashboard.addNextScene(CourseApproval);
        CourseApproval.setPrevScene(AdminDashboard);

        AdminDashboard.addNextScene(DeleteTypeChooser);
        DeleteTypeChooser.setPrevScene(AdminDashboard);

        DeleteTypeChooser.addNextScene(DeleteStudent);
        DeleteStudent.setPrevScene(DeleteTypeChooser);

        DeleteTypeChooser.addNextScene(DeleteTeacher);
        DeleteTeacher.setPrevScene(DeleteTypeChooser);
        AdminDashboard.addNextScene(AssignCourse);
        AssignCourse.setPrevScene(AdminDashboard);

        currentScene = AdminLoginPage;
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
            //System.err.println("No next scene available from: " + currentScene.getFileName());
        }
    }

    public void next(int idx) {
        List<UiScene> nextScenes = currentScene.getNextScenes();
        if (nextScenes != null && idx >= 0 && idx < nextScenes.size()) {
            currentScene = nextScenes.get(idx);
        } else {
            //System.err.println("Invalid next scene index: " + idx + " from: " + currentScene.getFileName());
        }
    }
}
