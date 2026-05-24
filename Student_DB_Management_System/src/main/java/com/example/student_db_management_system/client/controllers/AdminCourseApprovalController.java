package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Admin;
import com.example.student_db_management_system.shared.CourseApprovedClass;
import com.example.student_db_management_system.shared.MyRow3;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdminCourseApprovalController extends AdminController{
    @FXML private ComboBox<String> comboBox;
    @FXML private TableView<MyRow3> tableView;
    @FXML private TableColumn<MyRow3, String> studentId;
    @FXML private TableColumn<MyRow3, String> listOfRegisteredCourses;
    @FXML private TableColumn<MyRow3, Button> action;
    private ObservableList<MyRow3> data;
    private Map<String,List<String>> request;
    private Admin admin;
    public void init() {
        admin=client.admin;
        request=Admin.getRequestForApproval();
        ObservableList<String> list = FXCollections.observableArrayList(
                "L1T1", "L1T2", "L2T1", "L2T2", "L3T1", "L3T2", "L4T1", "L4T2"
        );
        comboBox.setItems(list);
        studentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        listOfRegisteredCourses.setCellValueFactory(new PropertyValueFactory<>("listOfRegisteredCourses"));
        action.setCellValueFactory(new PropertyValueFactory<>("actionButton"));
        data = FXCollections.observableArrayList();
        tableView.setItems(data);
    }
    private MyRow3 createRow(String u, List<String> rfa) {
        String l = rfa.stream()
                .skip(2) // skip the first two elements
                .collect(Collectors.joining("-"));
        MyRow3 row=new MyRow3(u,l);
        row.getActionButton().setText("Approve");
        row.getActionButton().setOnAction(e -> onRowButtonClicked(row));
        return row;
    }

    private void onRowButtonClicked(MyRow3 row) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText("Do you really want to approve?");

        ButtonType yes = new ButtonType("Yes");
        ButtonType no = new ButtonType("No");
        alert.getButtonTypes().setAll(yes, no);

        alert.showAndWait().ifPresent(response -> {
            if (response == yes) {
                try {
                    client.networkUtil.write(new CourseApprovedClass(row.getUsername(),row.getListOfRegisteredCourses()));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                data.remove(row);
            } else {}
        });
    }
    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
    public void Select(ActionEvent actionEvent) {
        String term = comboBox.getSelectionModel().getSelectedItem();
        if (term == null) return;
        data.clear();

        for (String u : request.keySet()) {
            List<String> l = request.get(u);
            if (l.size() < 2) continue; // skip invalid entries

            String level = l.get(0);
            String termValue = l.get(1);

            switch (term) {
                case "L1T1":
                    if (level.equals("1") && termValue.equals("1"))
                        data.add(createRow(u, l));
                    break;
                case "L1T2":
                    if (level.equals("1") && termValue.equals("2"))
                        data.add(createRow(u, l));
                    break;
                case "L2T1":
                    if (level.equals("2") && termValue.equals("1"))
                        data.add(createRow(u, l));
                    break;
                case "L2T2":
                    if (level.equals("2") && termValue.equals("2"))
                        data.add(createRow(u, l));
                    break;
                case "L3T1":
                    if (level.equals("3") && termValue.equals("1"))
                        data.add(createRow(u, l));
                    break;
                case "L3T2":
                    if (level.equals("3") && termValue.equals("2"))
                        data.add(createRow(u, l));
                    break;
                case "L4T1":
                    if (level.equals("4") && termValue.equals("1"))
                        data.add(createRow(u, l));
                    break;
                case "L4T2":
                    if (level.equals("4") && termValue.equals("2"))
                        data.add(createRow(u, l));
                    break;
            }
        }
    }

}
