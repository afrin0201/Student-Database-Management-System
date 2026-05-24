package com.example.student_db_management_system.server;

import com.example.student_db_management_system.client.controllers.LoginRequest;
import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.NetworkUtil;
import com.example.student_db_management_system.shared.Student;
import com.example.student_db_management_system.shared.Teacher;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import static com.example.student_db_management_system.server.Server.activeClients;

public class ReadThreadServer implements Runnable {
    private Thread thr;
    private NetworkUtil nu;
    private Map<String, Student> map;
    private Map<String, Teacher> map2;
    private Map<String, List<String>> requestInAdmin;

    // Track username associated with this client connection
    private String loggedInUser = null;

    ReadThreadServer(NetworkUtil nu, Map<String, Student> map, Map<String, Teacher> map2, Map<String, List<String>> requestInAdmin) {
        this.nu = nu;
        this.map = map;
        this.map2=map2;
        this.requestInAdmin=requestInAdmin;
        this.thr = new Thread(this, "Read Thread Server");
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object obj = nu.read();

                if (obj instanceof LoginRequest req) {
                    String username = req.getUsername();
                    String password = req.getPassword();

                    Student student = map.get(username);

                    if (student != null && student.getPassword().equals(password)) {
                        nu.write(student);
                        loggedInUser = username;

                        // Register client connection for updates
                        activeClients.putIfAbsent(username, new CopyOnWriteArrayList<>());
                        activeClients.get(username).add(nu);
                        System.out.println("Client logged in: " + username);
                    } else {
                        nu.write(null);
                    }

                } else if (obj instanceof Student updatedStudent) {
                    map.put(updatedStudent.getUsername(), updatedStudent);
                    System.out.println("Updated student: " + updatedStudent.getUsername());

                    List<String>list=updatedStudent.getRegisteredForEnrollment();
                    if(!list.isEmpty()) {
                        list.add(0,Integer.toString(updatedStudent.getLevel()));
                        list.add(1,Integer.toString(updatedStudent.getTerm()));
                        requestInAdmin.put(updatedStudent.getUsername(),list);
                    }

                    // Broadcast updated student to all clients of this user
                    broadcastUpdate(updatedStudent);

                } else {
                    System.out.println("Received unknown object: " + obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Remove client from active clients map on disconnect
            if (loggedInUser != null) {
                CopyOnWriteArrayList<NetworkUtil> clients = activeClients.get(loggedInUser);
                if (clients != null) {
                    clients.remove(nu);
                    System.out.println("Client disconnected: " + loggedInUser);
                }
            }
        }
    }

    // Send updated student object to all connected clients logged in as the user
    private void broadcastUpdate(Student updatedStudent) {
        String username = updatedStudent.getUsername();
        CopyOnWriteArrayList<NetworkUtil> clients = activeClients.getOrDefault(username, new CopyOnWriteArrayList<>());

        for (NetworkUtil clientNu : clients) {
            try {
                clientNu.write(updatedStudent);
            } catch (Exception e) {
                System.out.println("Failed to send update to a client of " + username);
                e.printStackTrace();
            }
        }
    }
}
