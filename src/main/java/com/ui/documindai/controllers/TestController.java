package com.ui.documindai.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

/**
 * TestController
 */
public class TestController {

    private TestModel b = null;

    void setTestModel(TestModel pass) {
        this.b = pass;
    }

    @FXML
    private void close(ActionEvent event) {
        b.close();
    }
}