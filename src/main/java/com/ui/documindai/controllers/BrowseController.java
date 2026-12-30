package com.ui.documindai.controllers;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import com.ui.documindai.service.OllamaStart;
import com.ui.documindai.service.ShowError;

import javafx.application.Platform;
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
    private List<MainController.ModelType> models = null;
    @FXML
    private Label modelsize;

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

        models = MainController.getModels();
        for (MainController.ModelType model : models) {
            System.out.println(model);
        }
        popup.showAndWait();
    }

    @FXML
    private void initialize() {
        try {
            OllamaStart request = new OllamaStart();
            request.RequestModels();
        } catch (IOException exception) {
            System.out.println(exception.getStackTrace());
        }

    }

    public void setmodel() {
        modelsize.setText(MainController.getModel().SizeParamt);
        selectedModelHome.setText(String.valueOf(MainController.getModel().modelName));
    }

    @FXML
    public void Switch2Main(ActionEvent event) throws IOException {
        if (MainController.getModel() == null) {
            ShowError NeedModel = new ShowError();
            NeedModel.showErrorDialog("Plz select a model before continue");
            return;
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ui/documindai/MainView.fxml"));
        Parent root = loader.load();
        Scene curScene = ((Node) event.getSource()).getScene();
        curScene.setRoot(root);
    }

    @FXML
    private void TestModel2Main(ActionEvent event) throws IOException {
        if (MainController.getModel() == null) {
            ShowError error = new ShowError();
            error.showErrorDialog("Plz select a model before continnue ");
            return;
        }
        TestModel test = new TestModel(MainController.getModel().modelName, "hi");
        test.Showtest(event);
        CompletableFuture.supplyAsync(() -> {
            return test.Test(); // Runs on background thread and waits for response
        }).thenAccept(json -> {
            // Switch back to the JavaFX UI thread before touching the UI/Scene
            Platform.runLater(() -> {
                if (json == null) {
                    System.out.println("Model no work");
                } else if (json.has("error")) {
                    ShowError error = new ShowError();
                    error.showErrorDialog(json.get("error").asText());
                    try {
                        TimeUnit.MILLISECONDS.sleep(400);
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    test.close();
                } else {
                    System.out.println("models work");
                    test.close();
                    try {
                        this.Switch2Main(event);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        });

    }
}
