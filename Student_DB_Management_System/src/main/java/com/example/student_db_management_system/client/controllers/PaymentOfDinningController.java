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
import java.time.LocalDate;
import java.time.Period;

public class PaymentOfDinningController extends Controller {
    public static final double fees=2000.0;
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
        LocalDate initial=LocalDate.of(2025,1,1);
        LocalDate today=LocalDate.now();
        Period diff = Period.between(initial,today);
        double total=(diff.getMonths()+1)*fees;
        totalDues.setText(total-student.getPaymentOfDinning()+" tk");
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
            student.setPaymentOfDinning(student.getPaymentOfDinning()+dues);
            totalDues.setText("0.0 tk");
            currentBalance.setText(student.getTotalBalance()+" tk");
            // new addition
            try {
                client.networkUtil.write(student);  // send updated student to server
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
