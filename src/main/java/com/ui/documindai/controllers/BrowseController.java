package com.ui.documindai.controllers;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BrowseController {

    @FXML
    Stage popup;
    @FXML
    Parent root;
    @FXML
    private Label selectedModelHome;

    public void onClickBrowse(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource(
                        "/com/ui/documindai/SelectPopup.fxml"));
        root = fxmlLoader.load();
        SelectModelController controller = fxmlLoader.getController();
        controller.setBrowse(this);
        Stage mainStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        popup = new Stage();
        popup.initOwner(mainStage);
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Select Models");
        popup.setResizable(false);
        popup.setScene(new Scene(root, 560, 461));
        MainController.setStagePopUp(popup);
        popup.showAndWait();
    }

    public void setmodel() {
        selectedModelHome.setText(MainController.getModel());
    }
}
