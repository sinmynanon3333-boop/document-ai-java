module com.ui.documindai {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ui.documindai to javafx.fxml;
    exports com.ui.documindai;
}