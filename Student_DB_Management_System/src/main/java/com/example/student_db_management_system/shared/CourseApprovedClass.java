package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class CourseApprovedClass implements Serializable {
    public String username;
    public String list;

    public CourseApprovedClass(String username, String list) {
        this.username = username;
        this.list = list;
    }
}
