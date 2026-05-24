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

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CourseController extends Controller implements Initializable {
    @FXML private ComboBox<String> comboBox;
    @FXML private TableView<MyRow> tableView;
    @FXML private TableColumn<MyRow, String> courseId;
    @FXML private TableColumn<MyRow, String> title;
    @FXML private TableColumn<MyRow, Double> credit;
    @FXML private TableColumn<MyRow, String> attribute;

    private ObservableList<MyRow> data;
    private Student student;

    public void init() {
        student=client.student;
    }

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

    public void select(ActionEvent actionEvent) {
        String term = comboBox.getSelectionModel().getSelectedItem();
        if (term == null) return;
        data.clear();
        switch (term) {
            case "L1T1":
                data.addAll(
                        createRow("CSE101", "Structured Programming", 3.0),
                        createRow("CSE102", "Structured Programming Sessional", 1.5),
                        createRow("CSE103", "Discrete Mathematics", 3.0),
                        createRow("CSE109", "Programming", 3.0),
                        createRow("CSE110", "Programming Sessional", 1.5),
                        createRow("EEE163", "Intro Electrical Engg", 3.0),
                        createRow("EEE164", "Intro Electrical Engg Sessional", 1.5),
                        createRow("MATH141", "Calculus‑I", 3.0),
                        createRow("PHY129", "Physics", 3.0),
                        createRow("PHY114", "Physics Sessional", 1.5)
                );
                break;

            case "L1T2":
                data.addAll(
                        createRow("CSE105", "Data Structures & Algorithms‑I", 3.0),
                        createRow("CSE106", "DSA‑I Sessional", 1.5),
                        createRow("CSE107", "Object Oriented Programming", 3.0),
                        createRow("CSE108", "OOP Sessional", 1.5),
                        createRow("MATH143", "Linear Algebra", 3.0),
                        createRow("ME165", "Basic Mechanical Engg", 3.0),
                        createRow("ME174", "Mech Engg Drawing & CAD", 1.5),
                        createRow("CHEM113", "Chemistry", 3.0),
                        createRow("CHEM118", "Chemistry Sessional", 1.5)
                );
                break;

            case "L2T1":
                data.addAll(
                        createRow("CSE203", "DSA‑II", 3.0),
                        createRow("CSE204", "DSA‑II Sessional", 1.5),
                        createRow("CSE205", "Digital Logic", 3.0),
                        createRow("CSE206", "Digital Logic Sessional", 1.5),
                        createRow("CSE207", "DSA‑III", 3.0),
                        createRow("CSE208", "DSA‑III Sessional", 1.5),
                        createRow("CSE215", "Database", 3.0),
                        createRow("CSE216", "Database Sessional", 1.5),
                        createRow("CSE218", "Numerical Methods", 3.0),
                        createRow("CSE219", "Signals & Systems", 3.0),
                        createRow("CSE220", "Signals & Systems Sessional", 1.5)
                );
                break;

            case "L2T2":
                data.addAll(
                        createRow("CSE209", "Computer Architecture", 3.0),
                        createRow("CSE210", "Computer Architecture Sessional", 1.5),
                        createRow("CSE211", "Theory of Computation", 3.0),
                        createRow("CSE213", "Software Engineering", 3.0),
                        createRow("CSE214", "Software Engineering Sessional", 1.5),
                        createRow("CSE273", "Materials Modeling", 3.0),
                        createRow("CSE274", "Materials Modeling Sessional", 1.5)
                );
                break;

            case "L3T1":
                data.addAll(
                        createRow("CSE300", "Technical Writing", 3.0),
                        createRow("CSE301", "Mathematical Analysis", 3.0),
                        createRow("CSE305", "Computer Architecture", 3.0),
                        createRow("CSE306", "Computer Architecture Sessional", 1.5),
                        createRow("CSE307", "Software Engineering", 3.0),
                        createRow("CSE308", "Software Engineering Sessional", 1.5),
                        createRow("CSE309", "Compiler Theory", 3.0),
                        createRow("CSE310", "Compiler Sessional", 1.5),
                        createRow("CSE311", "Data Communication", 3.0),
                        createRow("CSE313", "Operating Systems", 3.0),
                        createRow("CSE314", "Operating Systems Sessional", 1.5),
                        createRow("CSE315", "Microprocessors", 3.0),
                        createRow("CSE316", "Microprocessors Sessional", 1.5),
                        createRow("CSE317", "Artificial Intelligence", 3.0),
                        createRow("CSE318", "Artificial Intelligence Sessional", 1.5)
                );
                break;

            case "L3T2":
                data.addAll(
                        createRow("CSE321", "Computer Networks", 3.0),
                        createRow("CSE322", "Computer Networks Sessional", 1.5),
                        createRow("CSE325", "Information System Design", 3.0),
                        createRow("CSE326", "Information System Sessional", 1.5),
                        createRow("CSE329", "Machine Learning", 3.0),
                        createRow("CSE330", "Machine Learning Sessional", 1.5),
                        createRow("CSE391", "Embedded Systems", 3.0),
                        createRow("CSE392", "Embedded Systems Sessional", 1.5)
                );
                break;

            case "L4T1":
                data.addAll(
                        createRow("CSE400", "Project & Thesis", 6.0),
                        createRow("CSE405", "Computer Security", 3.0),
                        createRow("CSE406", "Computer Security Sessional", 1.5),
                        createRow("CSE409", "Computer Graphics", 3.0),
                        createRow("CSE410", "Computer Graphics Sessional", 1.5),
                        createRow("CSE411", "Simulation & Modeling", 3.0),
                        createRow("CSE412", "Simulation & Modeling Sessional", 1.5),
                        createRow("CSE413", "High Performance Computing", 3.0)
                );
                break;
        }
    }

    private MyRow createRow(String cid, String title, Double credit) {
        String attr;
        if (student.getCompletedCourses().contains(cid) || student.getCurrentCourses().contains(cid)) {
            attr = "Already enrolled";
        } else if (student.getRegisteredForEnrollment().contains(cid)) {
            attr = "Applied for enrollment";
        } else {
            attr = "Not enrolled";
        }
        return new MyRow(cid, title, credit, attr);
    }

    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }

    public void Register(ActionEvent actionEvent) throws IOException {
        client.ui.next();
        client.updateScene();
    }
}
