package com.ui.documindai.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ModelRowController {

    @FXML private Label nameLabel;
    @FXML private Label detailsLabel;
    @FXML private Label sizeLabel;

    /** Fill the row with one model's data. */
    public void setData(MainController.ModelType model) {
        if(model==null) return ;
        nameLabel.setText(model.modelName);
        detailsLabel.setText(String.valueOf(model.ContextLen));
        sizeLabel.setText(String.valueOf(model.SizeParamt));
}
}
