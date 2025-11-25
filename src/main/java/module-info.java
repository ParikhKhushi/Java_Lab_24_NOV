module org.example.lab_mtdbstarter {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.java;


    opens org.example.lab_mtdbstarter to javafx.fxml;
    exports org.example.lab_mtdbstarter;
}