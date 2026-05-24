package com.example.student_db_management_system.client;

import com.example.student_db_management_system.shared.Student;

public interface LoginResponseListener {
    void onLoginResponse(Student student);
}
