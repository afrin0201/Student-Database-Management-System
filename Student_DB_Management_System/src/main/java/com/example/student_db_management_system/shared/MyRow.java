package com.example.student_db_management_system.shared;

public class MyRow {
    private String courseId;
    private String title;
    private Double credit;
    private String attribute;  // renamed field

    public MyRow(String ci, String t, Double c, String g) {
        courseId = ci;
        title = t;
        credit = c;
        attribute = g;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public Double getCredit() {
        return credit;
    }

    public String getAttribute() {
        return attribute;   // getter remains getGrade()
    }
}
