package com.ui.documindai.controllers;

import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.ui.documindai.service.HttpHelper;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TestModel {
    String modelName;
    String prompt;
    Stage testpopup = new Stage();

    TestModel(String model, String prompt) {
        this.modelName = model;
        this.prompt = prompt;
    }

    public JsonNode Test() {
        String jsonBody = """
                {
                  "model": "%s",
                  "prompt": "%s",
                  "stream": false
                }
                """.formatted(modelName, prompt);
        try {
            System.out.println("Sending json : " + jsonBody);
            JsonNode response = HttpHelper.post("http://localhost:11434/api/generate", jsonBody, false, null);
            System.out.println(response);
            return response;
        } catch (Exception exception) {

            exception.printStackTrace();
            return null;
        }
    }

    public void Showtest(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ui/documindai/model-test.fxml"));
        Parent root = loader.load();
        Stage mainStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        TestController controller = loader.getController();
        controller.setTestModel(this);
        testpopup.initOwner(mainStage);
        testpopup.initModality(Modality.APPLICATION_MODAL);
        testpopup.setTitle("Select Models");
        testpopup.setResizable(false);
        testpopup.setScene(new Scene(root));
        testpopup.show();
    }

    public void close() {
        this.testpopup.close();
    }
}
