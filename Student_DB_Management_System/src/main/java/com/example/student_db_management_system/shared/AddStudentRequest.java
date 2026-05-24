package com.example.student_db_management_system.shared;

import java.io.Serializable;

// Shared class
public class AddStudentRequest implements Serializable {
    private final Student student;
    public AddStudentRequest(Student student) { this.student = student; }
    public Student getStudent() { return student; }
}
