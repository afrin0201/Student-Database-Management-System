package com.example.student_db_management_system.shared;

import java.io.Serializable;
import java.util.List;

public class TeacherListResponse implements Serializable {
    private List<Teacher> teachers;

    public TeacherListResponse(List<Teacher> teachers) {
        this.teachers = teachers;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }
}
