package com.example.student_db_management_system.shared;

import javafx.scene.control.Button;

public class MyRow2 {
    private String courseId;
    private String title;
    private Double credit;
    private Button actionButton;
    public MyRow2(String ci, String t, Double c) {
        courseId = ci;
        title = t;
        credit = c;
        actionButton = new Button("Action");
    }
    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public Double getCredit() { return credit; }
    public Button getActionButton() { return actionButton; }
}
