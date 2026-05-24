package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.client.AdminClient;

import java.io.IOException;

public class AdminController {
    public AdminClient client;
    public void setClient(AdminClient adminClient) throws IOException {
        client=adminClient;
    }
    public void init() {
    }
}
