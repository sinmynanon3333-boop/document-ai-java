package com.ui.documindai.service;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * ShowError
 */
public class ShowError {
    public void showErrorDialog(String content) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        // alert.setHeaderText(null); // Set to null if only want content text
        alert.setContentText(content);
        alert.showAndWait();
    }
}
