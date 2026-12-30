package com.ui.documindai.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ModelRowController {

    @FXML
    private Label nameLabel;
    @FXML
    private Label detailsLabel;
    @FXML
    private Label sizeLabel;

    /** Fill the row with one model's data. */
    public void setData(MainController.ModelType model) {
        if (model == null)
            return;
        String detail = String.valueOf(model.ContextLen) + " , Campibility :";
        for (int i = 0; i < model.campibility.length; i++) {
            detail +=" " +model.campibility[i];
        }
        nameLabel.setText(model.modelName);
        detailsLabel.setText(detail);
        sizeLabel.setText(String.valueOf(model.SizeParamt));
    }
}
