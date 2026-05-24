package com.example.student_db_management_system.server;

import com.example.student_db_management_system.client.controllers.LoginRequest;
import com.example.student_db_management_system.shared.*;
import com.example.student_db_management_system.shared.GetStudentByIdRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import static com.example.student_db_management_system.server.Server.activeClientsAdmin;
import static com.example.student_db_management_system.server.Server.saveTeacherToFile;

public class ReadThreadServerAdmin implements Runnable {
    private Thread thr;
    private NetworkUtil nu;
    private Map<String, Student> map;    // student map
    private Map<String, Teacher> map2;   // teacher map
    private Map<String, Admin> map3;     // admin map
    private String loggedInUser = null;

    ReadThreadServerAdmin(NetworkUtil nu, Map<String, Student> map, Map<String, Teacher> map2, Map<String, Admin> map3) {
        this.nu = nu;
        this.map = map;
        this.map2 = map2;
        this.map3 = map3;
        this.thr = new Thread(this, "Read Thread Server Admin");
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object obj = nu.read();

                if (obj instanceof LoginRequest req) {
                    String username = req.getUsername();
                    String password = req.getPassword();
                    Admin admin = map3.get(username);
                    if (admin != null && admin.getPassword().equals(password)) {
                        nu.write(admin);
                        loggedInUser = username;
                        activeClientsAdmin.putIfAbsent(username, new CopyOnWriteArrayList<>());
                        activeClientsAdmin.get(username).add(nu);
                        System.out.println("Admin logged in: " + username);
                    } else {
                        nu.write(null);
                    }
                }

                // Admin profile update
                else if (obj instanceof Admin updatedAdmin) {
                    map3.put(updatedAdmin.getAdminId(), updatedAdmin);
                    System.out.println("Updated admin: " + updatedAdmin.getAdminId());
                    broadcastUpdate(updatedAdmin);
                }

                // New student addition
                else if (obj instanceof Student newStudent) {
                    String studentId = newStudent.getUsername();
                    if (map.containsKey(studentId)) {
                        nu.write("exists");
                    } else {
                        map.put(studentId, newStudent);
                        nu.write("success");
                        System.out.println("New student added: " + studentId);
                    }
                }

                // New teacher addition
                else if (obj instanceof Teacher newTeacher) {
                    String teacherId = newTeacher.getId();
                    if (map2.containsKey(teacherId)) {
                        nu.write("exists");
                    } else {
                        map2.put(teacherId, newTeacher);
                        nu.write("success");
                        System.out.println("New teacher added: " + teacherId);
                    }
                }

                else if (obj instanceof AddTeacherRequest request) {
                    Teacher newTeacher = request.getTeacher();
                    if (map2.containsKey(newTeacher.getId())) {
                        nu.write("exists");
                    } else {
                        map2.put(newTeacher.getId(), newTeacher);
                        nu.write("success");
                        System.out.println("Teacher added: " + newTeacher.getId());
                    }
                }

                else if (obj instanceof AddStudentRequest request) {
                    Student newStudent = request.getStudent();
                    if (map.containsKey(newStudent.getUsername())) {
                        nu.write("exists");
                    } else {
                        map.put(newStudent.getUsername(), newStudent);
                        nu.write("success");
                        System.out.println("Student added: " + newStudent.getUsername());
                    }
                }

                // Course approval handling (unchanged)
                else if(obj instanceof CourseApprovedClass ca) {
                    String username = ca.username;
                    String l = ca.list;
                    List<String> list = new ArrayList<>(Arrays.asList(l.split("-")));
                    Student s = map.get(username);
                    for(String c : list) {
                        s.getRegisteredForEnrollment().remove(c);
                        s.getCurrentCourses().add(c);
                    }
                    Admin.getRequestForApproval().remove(username);
                }

                // --- Handle DeleteTeacherRequest ---
                else if (obj instanceof DeleteTeacherRequest deleteTeacherRequest) {
                    String teacherId = deleteTeacherRequest.getTeacherId();
                    if (map2.containsKey(teacherId)) {
                        map2.remove(teacherId);
                        nu.write("teacher-delete-response:success");
                        System.out.println("Deleted teacher: " + teacherId);
                    } else {
                        nu.write("teacher-delete-response:not_found");
                        System.out.println("Teacher not found for deletion: " + teacherId);
                    }
                }

                // --- Handle DeleteStudentRequest ---
                else if (obj instanceof DeleteStudentRequest deleteStudentRequest) {
                    String username = deleteStudentRequest.getUsername();
                    if (map.containsKey(username)) {
                        map.remove(username);
                        nu.write("student-delete-response:success");
                        System.out.println("Deleted student: " + username);
                    } else {
                        nu.write("student-delete-response:not_found");
                        System.out.println("Student not found for deletion: " + username);
                    }
                }

                // --- Handle GetTeacherByIdRequest ---
//                else if (obj instanceof GetTeacherByIdRequest getTeacherByIdRequest) {
//                    String id = getTeacherByIdRequest.getTeacherId();
//                    Teacher teacher = map2.get(id);
//                    nu.write(new GetTeacherByIdResponse(teacher));
//                }
//                else if (obj instanceof AssignCourseRequest assignReq) {
//                    String teacherId = assignReq.getTeacherId();
//                    String courseId = assignReq.getCourseId();
//
//                    if (map2.containsKey(teacherId)) {
//                        Teacher t = map2.get(teacherId);
//                        if (!t.getAssignedCourseIds().contains(courseId)) {
//                            t.getAssignedCourseIds().add(courseId);
//                            Server.saveTeacherToFile();  // save immediately
//                            nu.write("Course assigned successfully.");
//                        } else {
//                            nu.write("Course already assigned to this teacher.");
//                        }
//                    } else {
//                        nu.write("Teacher not found.");
//                    }

                if (obj instanceof GetTeacherListRequest) {
                    List<Teacher> teacherList = new ArrayList<>(map2.values()); // map2 is your teacher map
                    TeacherListResponse response = new TeacherListResponse(teacherList);
                    nu.write(response);
                }

                else if (obj instanceof AssignCourseRequest assignRequest) {
                    String teacherId = assignRequest.getTeacherId();
                    String courseId = assignRequest.getCourseId();

                    Teacher teacher = map2.get(teacherId);
                    if (teacher == null) {
                        nu.write("assign-course-response:Teacher not found.");
                    } else {
                        List<String> assignedCourses = teacher.getAssignedCourseIds();
                        if (assignedCourses == null) {
                            assignedCourses = new ArrayList<>();
                        }
                        if (assignedCourses.contains(courseId)) {
                            nu.write("assign-course-response:Course already assigned to this teacher.");
                        } else {
                            assignedCourses.add(courseId);
                            teacher.setAssignedCourseIds(assignedCourses);

                            // Save teacher to file after assignment
                            saveTeacherToFile();

                            nu.write("assign-course-response:Course assigned successfully.");
                        }
                    }
                }
//                }


                // --- Handle GetStudentByIdRequest ---

                else {
                    System.out.println("Received unknown object: " + obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (loggedInUser != null) {
                CopyOnWriteArrayList<NetworkUtil> clients = activeClientsAdmin.get(loggedInUser);
                if (clients != null) {
                    clients.remove(nu);
                    System.out.println("Admin client disconnected: " + loggedInUser);
                }
            }
        }
    }

    private void broadcastUpdate(Admin updatedAdmin) {
        String username = updatedAdmin.getAdminId();
        CopyOnWriteArrayList<NetworkUtil> clients = activeClientsAdmin.getOrDefault(username, new CopyOnWriteArrayList<>());
        for (NetworkUtil clientNu : clients) {
            try {
                clientNu.write(updatedAdmin);
            } catch (Exception e) {
                System.out.println("Failed to send update to a client of " + username);
                e.printStackTrace();
            }
        }
    }
}