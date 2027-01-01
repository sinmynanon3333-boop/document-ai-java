package com.ui.documindai.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class CloudPopupController {
    public Stage cloudpopup;

    @FXML
    private void cloudModel(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ui/documindai/cloud-model-popup.fxml"));
        Parent root = loader.load();
        CloudModelController b = loader.getController();
        b.setController(this);
        Stage mainStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        cloudpopup = new Stage();
        cloudpopup.initOwner(mainStage);
        cloudpopup.initModality(Modality.APPLICATION_MODAL);
        cloudpopup.setTitle("Select Models");
        cloudpopup.setResizable(false);
        cloudpopup.setScene(new Scene(root));
        cloudpopup.show();
    }

    public void close() {
        this.cloudpopup.close();
    }
}
