package com.example.student_db_management_system.server;

import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.NetworkUtil;
import com.example.student_db_management_system.shared.Student;
import com.example.student_db_management_system.shared.Teacher;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {
    private ServerSocket serverSocket;
    private static final Map<String, Student> map = new ConcurrentHashMap<>();
    private static final Map<String, Admin> map3= new ConcurrentHashMap<>();
    private static final Map<String, Teacher> map2=new ConcurrentHashMap<>();


    // Track active clients per username
    static final Map<String, CopyOnWriteArrayList<NetworkUtil>> activeClients = new ConcurrentHashMap<>();
    static final Map<String,CopyOnWriteArrayList<NetworkUtil>> activeClientsAdmin =new ConcurrentHashMap<>();
    static final Map<String, CopyOnWriteArrayList<NetworkUtil>> activeClientsTeacher=new ConcurrentHashMap<>();

    public Server() {
        try {
            readFromFileStudent();
            readFromFileAdmin();
            readFromTeacher();
            loadCourseApprovalRequest();

            // Register shutdown hook early
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                try {
                    saveStudentsToFile();
                    saveAdminsToFile();
                    saveTeacherToFile();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }));

            serverSocket = new ServerSocket(33334);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                serve(clientSocket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void readFromTeacher() throws Exception {
        BufferedReader reader2 = new BufferedReader(new FileReader("D:\\student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\teacher.txt"));
        String line2;
        while ((line2 = reader2.readLine()) != null) {
            String[] w2 = line2.split(",", -1);  // Use -1 to keep trailing empty fields

            Teacher t = new Teacher();
            t.setId(w2[0]);
            t.setName(w2[1]);
            t.setDepartment(w2[2]);
            t.setEmail(w2[3]);
            t.setPassword(w2[4]);
            t.setUndergradSchool(w2[5]);
            t.setGradSchool(w2[6]);
            t.setResearchInterest(w2[7]);

            // New fields - handle possible empty values carefully
            t.setPhoneNumber(w2.length > 8 ? w2[8] : "");
            t.setOfficeRoom(w2.length > 9 ? w2[9] : "");
            t.setDesignation(w2.length > 10 ? w2[10] : "");
            if (w2.length > 11 && !w2[11].isEmpty()) {
                t.setJoiningDate(LocalDate.parse(w2[11]));  // assuming date format is yyyy-MM-dd
            }
            else {
                t.setJoiningDate(null);
            }
            if (w2.length > 12 && !w2[12].isEmpty()) {
                t.setDateOfBirth(LocalDate.parse(w2[12]));
            }
            t.setGender(w2.length > 13 ? w2[13] : "");
            t.setBloodGroup(w2.length > 14 ? w2[14] : "");
            t.setNationalId(w2.length > 15 ? w2[15] : "");
            t.setAddress(w2.length > 16 ? w2[16] : "");
            t.setProfilePictureUrl(w2.length > 17 ? w2[17] : "");
            t.setPersonalWebsite(w2.length > 18 ? w2[18] : "");
            if (w2.length > 19 && !w2[19].isEmpty()) {
                t.setAssignedCourseIds(new ArrayList<>(Arrays.asList(w2[19].split("\\|"))));
            } else {
                t.setAssignedCourseIds(new ArrayList<>());
            }


            map2.put(t.getId(), t);
        }
        System.out.println("Teachers loaded successfully.");
    }

    public void readFromFileStudent() throws Exception  {
        map.clear();

        BufferedReader reader = new BufferedReader(
                new FileReader("D:\\Student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\students.txt")
        );

        String line;
        while ((line = reader.readLine()) != null) {
            String[] w = line.split(",", -1); // keep empty trailing fields

            Student s = new Student();
            s.setUsername(w[0]);
            s.setPassword(w[1]);
            s.setName(w[2]);
            s.setStudentId(Integer.parseInt(w[3]));
            s.setLevel(Integer.parseInt(w[4]));
            s.setTerm(Integer.parseInt(w[5]));
            s.setDepartment(w[6]);
            s.setSession(w[7]);
            s.setEmail(w[8]);
            if (w[9] != null && !w[9].isEmpty() && !w[9].equalsIgnoreCase("null")) {
                s.setDateOfBirth(LocalDate.parse(w[9]));
            } else {
                s.setDateOfBirth(LocalDate.of(2000, 1, 1)); // or LocalDate.of(2000, 1, 1) if you prefer a default
            }

            s.setPhoneNumber(w[10]);
            s.setBankAccountNo(w[11]);
            s.setNid(w[12]);
            s.setHall(w[13]);
            s.setResident(Boolean.parseBoolean(w[14]));
            s.setPresentAddress(w[15]);
            s.setPermanentAddress(w[16]);

            if (!w[17].isEmpty()) {
                s.setCompletedCourses(new ArrayList<>(Arrays.asList(w[17].split("\\|"))));
            }
            if (!w[18].isEmpty()) {
                s.setCurrentCourses(new ArrayList<>(Arrays.asList(w[18].split("\\|"))));
            }
            if (!w[19].isEmpty()) {
                s.setRegisteredForEnrollment(new ArrayList<>(Arrays.asList(w[19].split("\\|"))));
            }

            s.setAdviser(w[20]);
            s.setImage(w[21]);

            s.setPaymentOfDinning(Double.parseDouble(w[22]));
            s.setPaymentOfHall(Double.parseDouble(w[23]));
            s.setPaymentOfTuition(Double.parseDouble(w[24]));
            s.setTotalBalance(Double.parseDouble(w[25]));

            // Handle result field (if present)
            if (w.length >= 27 && !w[26].isEmpty()) {
                Map<String, String> resultMap = new HashMap<>();
                for(int i=22;i<w.length;i++) {
                    String[] kv = w[i].split("\\|");
                    if (kv.length == 2) {
                        resultMap.put(kv[0], kv[1]);
                    }
                }
                s.setResult(resultMap);
            }
            map.put(s.getUsername(), s);
        }
        reader.close();
        System.out.println("Students loaded successfully.");
    }


    public void readFromFileAdmin() throws Exception {
        map3.clear();
        BufferedReader reader3 = new BufferedReader(new FileReader("D:\\student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\admin.txt"));
        String line3;
        while ((line3 = reader3.readLine()) != null) {
            String[] w3 = line3.split(",", -1);  // -1 keeps trailing empty fields
            Admin a = new Admin();
            a.setAdminId(w3.length > 0 ? w3[0] : "");
            a.setName(w3.length > 1 ? w3[1] : "");
            a.setEmail(w3.length > 2 ? w3[2] : "");
            a.setPassword(w3.length > 3 ? w3[3] : "");
            a.setPhoneNumber(w3.length > 4 ? w3[4] : "");
            a.setAddress(w3.length > 5 ? w3[5] : "");
            a.setGender(w3.length > 6 ? w3[6] : "");

            if (w3.length > 7 && !w3[7].isEmpty() && !w3[7].equalsIgnoreCase("null")) {
                a.setDateOfBirth(LocalDate.parse(w3[7]));
            }

            a.setBloodGroup(w3.length > 8 ? w3[8] : "");
            a.setNationalId(w3.length > 9 ? w3[9] : "");

            if (w3.length > 10 && !w3[10].isEmpty() && !w3[10].equalsIgnoreCase("null")) {
                a.setJoiningDate(LocalDate.parse(w3[10]));
            }

            a.setDesignation(w3.length > 11 ? w3[11] : "");
            a.setPhotoUrl(w3.length > 12 ? w3[12] : "");

            map3.put(a.getAdminId(), a);
        }
        reader3.close();
        System.out.println("Admins loaded successfully.");
    }


    public static void saveStudentsToFile() {
        String path = "D:\\Student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\students.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Student s : map.values()) {
                StringBuilder line = new StringBuilder();

                line.append(s.getUsername()).append(",");
                line.append(s.getPassword()).append(",");
                line.append(s.getName()).append(",");
                line.append(s.getStudentId()).append(",");
                line.append(s.getLevel()).append(",");
                line.append(s.getTerm()).append(",");
                line.append(s.getDepartment()).append(",");
                line.append(s.getSession()).append(",");
                line.append(s.getEmail()).append(",");
                line.append(s.getDateOfBirth()).append(",");
                line.append(s.getPhoneNumber()).append(",");
                line.append(s.getBankAccountNo()).append(",");
                line.append(s.getNid()).append(",");
                line.append(s.getHall()).append(",");
                line.append(s.isResident()).append(",");
                line.append(s.getPresentAddress()).append(",");
                line.append(s.getPermanentAddress()).append(",");

                if (s.getCompletedCourses() != null && !s.getCompletedCourses().isEmpty()) {
                    line.append(String.join("|", s.getCompletedCourses()));
                }
                line.append(",");

                if (s.getCurrentCourses() != null && !s.getCurrentCourses().isEmpty()) {
                    line.append(String.join("|", s.getCurrentCourses()));
                }
                line.append(",");

                if (s.getRegisteredForEnrollment() != null && !s.getRegisteredForEnrollment().isEmpty()) {
                    line.append(String.join("|", s.getRegisteredForEnrollment()));
                }
                line.append(",");

                line.append(s.getAdviser() == null ? "" : s.getAdviser()).append(",");
                line.append(s.getImage() == null ? "" : s.getImage()).append(",");
                line.append(s.getPaymentOfDinning()).append(",");
                line.append(s.getPaymentOfHall()).append(",");
                line.append(s.getPaymentOfTuition()).append(",");
                line.append(s.getTotalBalance()).append(",");

                // Save result field
                if (s.getResult() != null && !s.getResult().isEmpty()) {
                    List<String> resultEntries = new ArrayList<>();
                    for (Map.Entry<String, String> entry : s.getResult().entrySet()) {
                        resultEntries.add(entry.getKey() + "|" + entry.getValue());
                    }
                    line.append(String.join(",", resultEntries));
                }

                writer.write(line.toString());
                writer.newLine();
            }
            System.out.println("Students saved successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveTeacherToFile() {
        String filepath = "D:\\Student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\teacher.txt";
        try (PrintWriter writer = new PrintWriter(filepath)) {
            for (var entry : map2.entrySet()) {
                Teacher teacher = entry.getValue();
                String assignedCourses = "";
                if (teacher.getAssignedCourseIds() != null && !teacher.getAssignedCourseIds().isEmpty()) {
                    assignedCourses = String.join("|", teacher.getAssignedCourseIds());
                }

                writer.println(teacher.getId() + "," +
                        teacher.getName() + "," +
                        teacher.getDepartment() + "," +
                        teacher.getEmail() + "," +
                        teacher.getPassword() + "," +
                        teacher.getUndergradSchool() + "," +
                        teacher.getGradSchool() + "," +
                        teacher.getResearchInterest() + "," +
                        teacher.getPhoneNumber() + "," +
                        teacher.getOfficeRoom() + "," +
                        teacher.getDesignation() + "," +
                        (teacher.getJoiningDate() != null ? teacher.getJoiningDate().toString() : "") + "," +
                        (teacher.getDateOfBirth() != null ? teacher.getDateOfBirth().toString() : "") + "," +
                        teacher.getGender() + "," +
                        teacher.getBloodGroup() + "," +
                        teacher.getNationalId() + "," +
                        teacher.getAddress() + "," +
                        teacher.getProfilePictureUrl() + "," +
                        teacher.getPersonalWebsite() + "," +
                        assignedCourses  // <- course list as last column
                );

            }
            System.out.println("Teachers saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveAdminsToFile() {
        String filePath = "D:\\student_DB_Management_System\\src\\main\\java\\com\\example\\student_db_management_system\\server\\data\\admin.txt";
        try (PrintWriter writer = new PrintWriter(filePath)) {
            for (var entry : map3.entrySet()) {
                Admin admin = entry.getValue();
                writer.println(admin.getAdminId() + "," +
                        admin.getName() + "," +
                        admin.getEmail() + "," +
                        admin.getPassword() + "," +
                        admin.getPhoneNumber() + "," +
                        admin.getAddress() + "," +
                        admin.getGender() + "," +
                        (admin.getDateOfBirth() != null ? admin.getDateOfBirth() : "") + "," +
                        admin.getBloodGroup() + "," +
                        admin.getNationalId() + "," +
                        (admin.getJoiningDate() != null ? admin.getJoiningDate() : "") + "," +
                        admin.getDesignation() + "," +
                        admin.getPhotoUrl());
            }
            System.out.println("Admins saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadCourseApprovalRequest() {
        for (Student s : map.values()) {
            if (!s.getRegisteredForEnrollment().isEmpty()) {
                // Create a copy of the list so that original list is not modified
                List<String> l = new ArrayList<>(s.getRegisteredForEnrollment());
                l.add(0, Integer.toString(s.getLevel()));
                l.add(1, Integer.toString(s.getTerm()));
                Admin.getRequestForApproval().put(s.getUsername(), l);
            }
        }
        System.out.println("course approval request loaded successfully");


    }


    public void serve(Socket clientSocket) throws IOException {
        //NetworkUtil nu = new NetworkUtil(clientSocket);
        //new ReadThreadServer(nu, map);
        try {
            NetworkUtil nu = new NetworkUtil(clientSocket);

            // Read the user type first
            Object userTypeObj = nu.read();
            if (userTypeObj instanceof String userType) {
                switch (userType.toLowerCase()) {
                    case "student" -> new ReadThreadServer(nu, map, map2, Admin.getRequestForApproval());
                    case "admin" -> new ReadThreadServerAdmin(nu, map, map2, map3);
                    case "teacher" -> new ReadThreadServerTeacher(nu,map2);
                    default -> {
                        System.out.println("Unknown user type received.");
                        nu.write("Invalid user type");
                        nu.closeConnection();
                    }
                }
            } else {
                System.out.println("Invalid initial message from client.");
                nu.closeConnection();
            }
        } catch (Exception e) {e.printStackTrace();}
    }

    public static void main(String[] args) {
        new Server();
    }
}
