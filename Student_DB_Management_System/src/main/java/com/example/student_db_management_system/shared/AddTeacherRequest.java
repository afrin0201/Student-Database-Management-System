package com.example.student_db_management_system.shared;

import java.io.Serializable;

// Shared class
public class AddTeacherRequest implements Serializable {
    private final Teacher teacher;
    public AddTeacherRequest(Teacher teacher) { this.teacher = teacher; }
    public Teacher getTeacher() { return teacher; }
}

