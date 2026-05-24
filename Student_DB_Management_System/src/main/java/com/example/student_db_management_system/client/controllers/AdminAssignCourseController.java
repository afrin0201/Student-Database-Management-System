package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.client.AdminClient;
import com.example.student_db_management_system.shared.AssignCourseRequest;
import com.example.student_db_management_system.shared.GetTeacherListRequest;
import com.example.student_db_management_system.shared.Teacher;
import com.example.student_db_management_system.shared.TeacherListResponse;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.io.IOException;

public class AdminAssignCourseController extends AdminController {

    @FXML private ComboBox<String> teacherComboBox;
    @FXML private ComboBox<String> courseComboBox;
    @FXML private Label statusLabel;

    private AdminClient client;

    public void setClient(AdminClient client) throws IOException {
        this.client = client;

        // Clear and request teacher list from server
        teacherComboBox.getItems().clear();
        client.networkUtil.write(new GetTeacherListRequest());

        // Register listener to populate teachers on response
        client.readThreadClientAdmin.setTeacherListResponseListener(response -> {
            Platform.runLater(() -> {
                teacherComboBox.getItems().clear();
                for (Teacher t : response.getTeachers()) {
                    teacherComboBox.getItems().add(t.getId() + " - " + t.getName());
                }
            });
        });

        // Initialize courses (can be loaded dynamically if you want)
        courseComboBox.getItems().clear();
        String[][] courses = {
                {"CSE101", "Structured Programming"},
                {"CSE102", "Structured Programming Sessional"},
                {"CSE103", "Discrete Mathematics"},
                {"CSE109", "Programming"},
                {"CSE110", "Programming Sessional"},
                {"EEE163", "Intro Electrical Engg"},
                {"EEE164", "Intro Electrical Engg Sessional"},
                {"MATH141", "Calculus‑I"},
                {"PHY129", "Physics"},
                {"PHY114", "Physics Sessional"},
                {"CSE105", "Data Structures & Algorithms‑I"},
                {"CSE106", "DSA‑I Sessional"},
                {"CSE107", "Object Oriented Programming"},
                {"CSE108", "OOP Sessional"},
                {"MATH143", "Linear Algebra"},
                {"ME165", "Basic Mechanical Engg"},
                {"ME174", "Mech Engg Drawing & CAD"},
                {"CHEM113", "Chemistry"},
                {"CHEM118", "Chemistry Sessional"},
                {"CSE203", "DSA‑II"},
                {"CSE204", "DSA‑II Sessional"},
                {"CSE205", "Digital Logic"},
                {"CSE206", "Digital Logic Sessional"},
                {"CSE207", "DSA‑III"},
                {"CSE208", "DSA‑III Sessional"},
                {"CSE215", "Database"},
                {"CSE216", "Database Sessional"},
                {"CSE218", "Numerical Methods"},
                {"CSE219", "Signals & Systems"},
                {"CSE220", "Signals & Systems Sessional"},
                {"CSE209", "Computer Architecture"},
                {"CSE210", "Computer Architecture Sessional"},
                {"CSE211", "Theory of Computation"},
                {"CSE213", "Software Engineering"},
                {"CSE214", "Software Engineering Sessional"},
                {"CSE273", "Materials Modeling"},
                {"CSE274", "Materials Modeling Sessional"},
                {"CSE300", "Technical Writing"},
                {"CSE301", "Mathematical Analysis"},
                {"CSE305", "Computer Architecture"},
                {"CSE306", "Computer Architecture Sessional"},
                {"CSE307", "Software Engineering"},
                {"CSE308", "Software Engineering Sessional"},
                {"CSE309", "Compiler Theory"},
                {"CSE310", "Compiler Sessional"},
                {"CSE311", "Data Communication"},
                {"CSE313", "Operating Systems"},
                {"CSE314", "Operating Systems Sessional"},
                {"CSE315", "Microprocessors"},
                {"CSE316", "Microprocessors Sessional"},
                {"CSE317", "Artificial Intelligence"},
                {"CSE318", "Artificial Intelligence Sessional"},
                {"CSE321", "Computer Networks"},
                {"CSE322", "Computer Networks Sessional"},
                {"CSE325", "Information System Design"},
                {"CSE326", "Information System Sessional"},
                {"CSE329", "Machine Learning"},
                {"CSE330", "Machine Learning Sessional"},
                {"CSE391", "Embedded Systems"},
                {"CSE392", "Embedded Systems Sessional"},
                {"CSE400", "Project & Thesis"},
                {"CSE405", "Computer Security"},
                {"CSE406", "Computer Security Sessional"},
                {"CSE409", "Computer Graphics"},
                {"CSE410", "Computer Graphics Sessional"},
                {"CSE411", "Simulation & Modeling"},
                {"CSE412", "Simulation & Modeling Sessional"},
                {"CSE413", "High Performance Computing"}
        };

        courseComboBox.getItems().clear();
        for (String[] course : courses) {
            String code = course[0];
            String name = course[1];
            courseComboBox.getItems().add(code + " - " + name);
        }


        // Listen for assign course response from server
        client.readThreadClientAdmin.setAssignCourseResponseListener(response -> {
            Platform.runLater(() -> statusLabel.setText(response));
        });
    }

    @FXML
    private void handleAssign() {
        String teacherId = teacherComboBox.getValue();
        String courseId = courseComboBox.getValue();

        if (teacherId == null || courseId == null) {
            statusLabel.setText("Please select both teacher and course.");
            return;
        }

        try {
            AssignCourseRequest request = new AssignCourseRequest(teacherId, courseId);
            client.networkUtil.write(request);
            statusLabel.setText("Assigning course...");
        } catch (Exception e) {
            statusLabel.setText("Failed to send assign request.");
            e.printStackTrace();
        }
    }
    @FXML
    public void back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
