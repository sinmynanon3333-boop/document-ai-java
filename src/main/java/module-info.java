module com.ui.documindai {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;

    opens com.ui.documindai to javafx.fxml;
    opens com.ui.documindai.controllers to javafx.fxml;

    exports com.ui.documindai;
}