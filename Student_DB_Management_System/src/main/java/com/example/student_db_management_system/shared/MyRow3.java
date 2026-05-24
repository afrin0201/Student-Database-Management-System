package com.example.student_db_management_system.shared;

import javafx.scene.control.Button;

public class MyRow3 {
    private String username;
    private String listOfRegisteredCourses;
    private Button actionButton;
    public MyRow3(String username,String listOfRegisteredCourses) {
        this.username=username;
        this.listOfRegisteredCourses=listOfRegisteredCourses;
        actionButton=new Button("Action");
    }

    public String getUsername() {
        return username;
    }

    public String getListOfRegisteredCourses() {
        return listOfRegisteredCourses;
    }

    public Button getActionButton() {
        return actionButton;
    }
}
