package com.ui.documindai;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BrowseController {

    @FXML Stage popup;
    @FXML Parent root;
    @FXML TextField selectedModelTextField;

    
    @FXML private void SelectedModel(ActionEvent event) throws IOException {
        FXMLLoader loader =new FXMLLoader(getClass().getResource("Welcome.fxml"));
        SelectModelController selected = loader.getController();
        selected.setModel(this.selectedModelTextField.getText());
        this.popup.close();
    }

    
    @FXML private void Cancel(ActionEvent event) throws IOException {
        this.popup.close();
    }

    
    public  void onClickBrowse(ActionEvent event) throws IOException {
        root =FXMLLoader.load(getClass().getResource("SelectPopup.fxml"));
        // root = fxmlLoader.load();
        Stage mainStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        this.popup = new Stage();
        this.popup.initOwner(mainStage);
        this.popup.initModality(Modality.APPLICATION_MODAL);
        this.popup.setTitle("Select Models");
        this.popup.setResizable(false);
        this.popup.setScene(new Scene(root, 560, 461));
        this.popup.show();
    }

}
