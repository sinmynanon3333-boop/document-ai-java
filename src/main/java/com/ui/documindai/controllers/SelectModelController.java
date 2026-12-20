package com.ui.documindai.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SelectModelController {

    @FXML
    TextField selectedModelTextField;
    private BrowseController browse;

    public void setBrowse(BrowseController b) {
        browse = b;
    }

    @FXML
    private void setModel(ActionEvent event) throws IOException {
        String model = selectedModelTextField.getText();
        MainController.setSelectModel(model);
        browse.setmodel();
        this.Cancel(event);
        // call Browsecontroller setmodel method

    }

    @FXML
    private void Cancel(ActionEvent event) throws IOException {
        Stage pop = MainController.getStage();
        pop.close();
    }

    // @FXML
    // private void Browse(ActionEvent event) throws IOException {
    // // BrowseController selected=new BrowseController();
    // // this.onClickBrowse(event);
    // }

}
