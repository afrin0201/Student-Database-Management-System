package com.example.student_db_management_system.server;

import com.example.student_db_management_system.client.controllers.LoginRequest;
import com.example.student_db_management_system.shared.NetworkUtil;
import com.example.student_db_management_system.shared.Student;
import com.example.student_db_management_system.shared.Teacher;

import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import static com.example.student_db_management_system.server.Server.activeClientsTeacher;

public class ReadThreadServerTeacher implements Runnable {
    private Thread thr;
    private NetworkUtil nu;
    private Map<String, Teacher> teacherMap;
    private String loggedInUser = null;

    ReadThreadServerTeacher(NetworkUtil nu, Map<String, Teacher> teacherMap) {
        this.nu = nu;
        this.teacherMap = teacherMap;
        this.thr = new Thread(this, "Read Thread Server Teacher");
        thr.start();
    }

    @Override
    public void run() {
        try {
            while (true) {
                Object obj = nu.read();

                if (obj instanceof LoginRequest req) {
                    String username = req.getUsername();
                    String password = req.getPassword();
                    Teacher teacher = teacherMap.get(username);

                    if (teacher != null && teacher.getPassword().equals(password)) {
                        nu.write(teacher);
                        loggedInUser = username;

                        activeClientsTeacher.putIfAbsent(username, new CopyOnWriteArrayList<>());
                        activeClientsTeacher.get(username).add(nu);
                        System.out.println("Teacher logged in: " + username);
                    } else {
                        nu.write(null);
                    }
                }

                // ✅ Profile update
                else if (obj instanceof Teacher updatedTeacher) {
                    teacherMap.put(updatedTeacher.getId(), updatedTeacher);
                    System.out.println("Updated teacher: " + updatedTeacher.getId());
                    broadcastUpdate(updatedTeacher);
                }

                else {
                    System.out.println("Received unknown object: " + obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (loggedInUser != null) {
                CopyOnWriteArrayList<NetworkUtil> clients = activeClientsTeacher.get(loggedInUser);
                if (clients != null) {
                    clients.remove(nu);
                    System.out.println("Teacher client disconnected: " + loggedInUser);
                }
            }
        }
    }

    private void broadcastUpdate(Teacher updatedTeacher) {
        String username = updatedTeacher.getId();
        CopyOnWriteArrayList<NetworkUtil> clients =
                activeClientsTeacher.getOrDefault(username, new CopyOnWriteArrayList<>());

        for (NetworkUtil clientNu : clients) {
            try {
                clientNu.write(updatedTeacher);
            } catch (Exception e) {
                System.out.println("Failed to send update to a client of " + username);
                e.printStackTrace();
            }
        }
    }
}
