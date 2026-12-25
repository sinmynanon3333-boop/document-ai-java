package com.ui.documindai.controllers;

import java.io.IOException;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class SelectModelController {

    @FXML
    TextField selectedModelTextField;
    private BrowseController browse;
    private List<MainController.ModelType> models = MainController.getModels();
    @FXML
    private ListView<MainController.ModelType> ModelListView;
    @FXML
    private Label ModelCount;

    public void setBrowse(BrowseController b) {
        browse = b;
    }

    @FXML
    private void setModel(ActionEvent event) throws IOException {
        MainController.ModelType selected = ModelListView.getSelectionModel().getSelectedItem();
        MainController.setSelectModel(selected);
        browse.setmodel();
        this.Cancel(event);
    }
    @FXML 
    private  void KeyEnter(KeyEvent event){
        if(event.getCode()==KeyCode.ENTER){
            this.setModel(event);
        }
    }

    @FXML
    private void Cancel(ActionEvent event) throws IOException {
        Stage pop = MainController.getStage();
        pop.close();
    }

    @FXML
    public void initialize() {
        ModelListView.getItems().setAll(models);
        selectedModelTextField.textProperty().addListener((observer, old, value) -> {

            ModelListView.getItems().setAll(models.stream()
                    .filter(model -> model.modelName.toLowerCase().contains(value.toLowerCase())).toList());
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
        ModelCount.setText(models.size() + " Models");
    }

}
