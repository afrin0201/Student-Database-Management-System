package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class GetStudentByIdRequest implements Serializable {
    private String username;
    public GetStudentByIdRequest(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }

}
