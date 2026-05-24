module com.example.student_db_management_system {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;
    requires java.desktop;

    //opens com.example.student_db_management_system to javafx.fxml;
    //exports com.example.student_db_management_system;

    opens com.example.student_db_management_system.client to javafx.fxml;
    exports com.example.student_db_management_system.client;

    opens com.example.student_db_management_system.client.controllers to javafx.fxml;
    exports com.example.student_db_management_system.client.controllers;

    exports com.example.student_db_management_system.shared;
    opens com.example.student_db_management_system.shared to javafx.base;

}