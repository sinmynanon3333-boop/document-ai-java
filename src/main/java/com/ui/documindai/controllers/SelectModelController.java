package com.ui.documindai.controllers;

import java.io.IOException;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SelectModelController {

    @FXML
    TextField selectedModelTextField;
    private BrowseController browse;
    private List<MainController.ModelType> models = MainController.getModels();
    @FXML
    private ListView<MainController.ModelType> ModelListView;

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

    @FXML
    public void initialize() {
        // System.err.println("fsdsdfsfd"+ModelListView);
        selectedModelTextField.textProperty().addListener((observer, old, value) -> {
        });
        ModelListView.getItems().addAll(models);
        ModelListView.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(MainController.ModelType item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    try {
                        FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("/com/ui/documindai/model-row.fxml"));
                        Parent root = loader.load();
                        ModelRowController controller = loader.getController();
                        controller.setData(item);
                        setGraphic(root);

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });

    }

    // @FXML
    // private void Browse(ActionEvent event) throws IOException {
    // // BrowseController selected=new BrowseController();
    // // this.onClickBrowse(event);
    // }

}
