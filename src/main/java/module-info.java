module com.andressa.trabalho4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.andressa.trabalho4 to javafx.fxml;
    opens com.andressa.trabalho4.model to javafx.base;
    exports com.andressa.trabalho4;
}