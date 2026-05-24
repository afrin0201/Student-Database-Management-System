package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class DeleteStudentRequest implements Serializable {
    private final String username;

    public DeleteStudentRequest( String username) {
        this.username = username;

    }

    public String getUsername() {
        return username;
    }
}
