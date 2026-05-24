package com.example.student_db_management_system.client.controllers;

import com.example.student_db_management_system.shared.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class PaymentOfTuitionController extends Controller {
    public static final double fees=7000.0;
    public Label label;
    @FXML private Label AC;
    @FXML private Label totalDues;
    @FXML private Label currentBalance;
    private String username;
    private Student student;
    public void init() {
        student=client.student;
        currentBalance.setText(student.getTotalBalance()+" tk");
        AC.setText(student.getBankAccountNo());
        int totalTerm=2*(student.getLevel()-1)+student.getTerm();
        totalDues.setText(totalTerm*fees-student.getPaymentOfTuition()+" tk");
    }
    public void Back(ActionEvent actionEvent) throws IOException {
        client.ui.back();
        client.updateScene();
    }
    public void Pay(ActionEvent actionEvent) throws IOException {
        double dues = Double.parseDouble(totalDues.getText().replace(" tk", "").trim());
        if (dues == 0.0) label.setText("NO DUES LEFT");
        else if(dues>student.getTotalBalance()) label.setText("INSUFFICIENT BALANCE");
        else {
            student.setTotalBalance(student.getTotalBalance()-dues);
            student.setPaymentOfTuition(student.getPaymentOfTuition()+dues);
            totalDues.setText("0.0 tk");
            currentBalance.setText(student.getTotalBalance()+" tk");
            try {
                client.networkUtil.write(student);  // send updated student to server
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
