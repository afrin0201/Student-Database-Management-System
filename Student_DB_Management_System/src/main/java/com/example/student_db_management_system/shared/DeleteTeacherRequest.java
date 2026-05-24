package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class DeleteTeacherRequest implements Serializable {
    private String teacherId;

    public DeleteTeacherRequest(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherId() {
        return teacherId;
    }
}
