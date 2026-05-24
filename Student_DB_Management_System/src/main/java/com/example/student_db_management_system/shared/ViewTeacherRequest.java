package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class ViewTeacherRequest implements Serializable {
    private final String id;

    public ViewTeacherRequest(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
