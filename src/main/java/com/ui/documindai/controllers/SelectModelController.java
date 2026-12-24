package com.ui.documindai.controllers;

import java.io.IOException;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
        selectedModelTextField.textProperty().addListener((observer, old, value) -> {
        });
        ModelListView.setCellFactory(listView -> new ListCell<>() {
            @Override
            protected void updateItem(MainController.ModelType item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    try {
                        FXMLLoader loader = new FXMLLoader(
                                getClass().getResource("model-row.fxml"));

                        setGraphic(loader.load());

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        ModelListView.getItems().addAll(MainController.getModels());

    }

    // @FXML
    // private void Browse(ActionEvent event) throws IOException {
    // // BrowseController selected=new BrowseController();
    // // this.onClickBrowse(event);
    // }

}
