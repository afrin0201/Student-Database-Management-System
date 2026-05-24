package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.MyRow;
import com.example.student_db_management_system.shared.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javax.swing.plaf.synth.ColorType;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class StudentResultController extends Controller implements Initializable {
    @FXML private ComboBox<String> comboBox;
    @FXML private TableView<MyRow> tableView;
    @FXML private TableColumn<MyRow, String> courseId;
    @FXML private TableColumn<MyRow, String> title;
    @FXML private TableColumn<MyRow, Double> credit;
    @FXML private TableColumn<MyRow, String> attribute;

    private ObservableList<MyRow> data;
    private String username;
    private Student student;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> list = FXCollections.observableArrayList(
                "L1T1", "L1T2", "L2T1", "L2T2", "L3T1", "L3T2", "L4T1", "L4T2"
        );
        comboBox.setItems(list);

        courseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        title.setCellValueFactory(new PropertyValueFactory<>("title"));
        credit.setCellValueFactory(new PropertyValueFactory<>("credit"));
        attribute.setCellValueFactory(new PropertyValueFactory<>("attribute"));

        data = FXCollections.observableArrayList();
        tableView.setItems(data);
    }

    private MyRow createRow(String cid, String title, Double credit) {
        if(student.getResult().containsKey(cid))  return new MyRow(cid, title, credit, student.getResult().get(cid));
        else return new MyRow(cid, title, credit, "Not published yet");
    }

    public void select(ActionEvent actionEvent) {
        String term = comboBox.getSelectionModel().getSelectedItem();
        if (term == null) return;
        data.clear();
        String[][] courses;

        switch (term) {
            case "L1T1":
                courses = new String[][] {
                        {"CSE101", "Structured Programming", "3.0"},
                        {"CSE102", "Structured Programming Sessional", "1.5"},
                        {"CSE103", "Discrete Mathematics", "3.0"},
                        {"CSE109", "Programming", "3.0"},
                        {"CSE110", "Programming Sessional", "1.5"},
                        {"EEE163", "Intro Electrical Engg", "3.0"},
                        {"EEE164", "Intro Electrical Engg Sessional", "1.5"},
                        {"MATH141", "Calculus‑I", "3.0"},
                        {"PHY129", "Physics", "3.0"},
                        {"PHY114", "Physics Sessional", "1.5"}
                };
                break;
            case "L1T2":
                courses = new String[][] {
                        {"CSE105", "Data Structures & Algorithms‑I", "3.0"},
                        {"CSE106", "DSA‑I Sessional", "1.5"},
                        {"CSE107", "Object Oriented Programming", "3.0"},
                        {"CSE108", "OOP Sessional", "1.5"},
                        {"MATH143", "Linear Algebra", "3.0"},
                        {"ME165", "Basic Mechanical Engg", "3.0"},
                        {"ME174", "Mech Engg Drawing & CAD", "1.5"},
                        {"CHEM113", "Chemistry", "3.0"},
                        {"CHEM118", "Chemistry Sessional", "1.5"}
                };
                break;
            case "L2T1":
                courses = new String[][] {
                        {"CSE203", "DSA‑II", "3.0"},
                        {"CSE204", "DSA‑II Sessional", "1.5"},
                        {"CSE205", "Digital Logic", "3.0"},
                        {"CSE206", "Digital Logic Sessional", "1.5"},
                        {"CSE207", "DSA‑III", "3.0"},
                        {"CSE208", "DSA‑III Sessional", "1.5"},
                        {"CSE215", "Database", "3.0"},
                        {"CSE216", "Database Sessional", "1.5"},
                        {"CSE218", "Numerical Methods", "3.0"},
                        {"CSE219", "Signals & Systems", "3.0"},
                        {"CSE220", "Signals & Systems Sessional", "1.5"}
                };
                break;
            case "L2T2":
                courses = new String[][] {
                        {"CSE209", "Computer Architecture", "3.0"},
                        {"CSE210", "Computer Architecture Sessional", "1.5"},
                        {"CSE211", "Theory of Computation", "3.0"},
                        {"CSE213", "Software Engineering", "3.0"},
                        {"CSE214", "Software Engineering Sessional", "1.5"},
                        {"CSE273", "Materials Modeling", "3.0"},
                        {"CSE274", "Materials Modeling Sessional", "1.5"}
                };
                break;
            case "L3T1":
                courses = new String[][] {
                        {"CSE300", "Technical Writing", "3.0"},
                        {"CSE301", "Mathematical Analysis", "3.0"},
                        {"CSE305", "Computer Architecture", "3.0"},
                        {"CSE306", "Computer Architecture Sessional", "1.5"},
                        {"CSE307", "Software Engineering", "3.0"},
                        {"CSE308", "Software Engineering Sessional", "1.5"},
                        {"CSE309", "Compiler Theory", "3.0"},
                        {"CSE310", "Compiler Sessional", "1.5"},
                        {"CSE311", "Data Communication", "3.0"},
                        {"CSE313", "Operating Systems", "3.0"},
                        {"CSE314", "Operating Systems Sessional", "1.5"},
                        {"CSE315", "Microprocessors", "3.0"},
                        {"CSE316", "Microprocessors Sessional", "1.5"},
                        {"CSE317", "Artificial Intelligence", "3.0"},
                        {"CSE318", "Artificial Intelligence Sessional", "1.5"}
                };
                break;
            case "L3T2":
                courses = new String[][] {
                        {"CSE321", "Computer Networks", "3.0"},
                        {"CSE322", "Computer Networks Sessional", "1.5"},
                        {"CSE325", "Information System Design", "3.0"},
                        {"CSE326", "Information System Sessional", "1.5"},
                        {"CSE329", "Machine Learning", "3.0"},
                        {"CSE330", "Machine Learning Sessional", "1.5"},
                        {"CSE391", "Embedded Systems", "3.0"},
                        {"CSE392", "Embedded Systems Sessional", "1.5"}
                };
                break;
            case "L4T1":
                courses = new String[][] {
                        {"CSE400", "Project & Thesis", "6.0"},
                        {"CSE405", "Computer Security", "3.0"},
                        {"CSE406", "Computer Security Sessional", "1.5"},
                        {"CSE409", "Computer Graphics", "3.0"},
                        {"CSE410", "Computer Graphics Sessional", "1.5"},
                        {"CSE411", "Simulation & Modeling", "3.0"},
                        {"CSE412", "Simulation & Modeling Sessional", "1.5"},
                        {"CSE413", "High Performance Computing", "3.0"}
                };
                break;
            case "L4T2":
                courses = new String[][] {
                        // Add courses here for L4T2 if applicable
                };
                break;
            default:
                courses = new String[0][0]; // empty array for safety
                break;
        }

        for (String[] c : courses) {
            String cid = c[0];
            String title = c[1];
            Double credit = Double.parseDouble(c[2]);

            if (student.getCompletedCourses().contains(cid) || student.getCurrentCourses().contains(cid)) {
                data.add(createRow(cid, title, credit));
            }
        }

        tableView.setItems(data);
    }

    public void init() {
        student=client.student;
    }

    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
}
