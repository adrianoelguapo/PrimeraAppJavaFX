module com.akadoblee.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.akadoblee.demo to javafx.fxml;
    exports com.akadoblee.demo;
}