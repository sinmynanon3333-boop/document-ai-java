package com.ui.documindai.controllers;

import java.util.List;

import com.ui.documindai.service.ShowError;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;

/**
 * CloudModelController
 */
public class CloudModelController {
    private List<String> openAiModels = List.of(
            "gpt-6.3-astra",
            "gpt-6.2-sol",
            "gpt-6.1-terra",
            "gpt-6-luna",
            "gpt-5.5-pro",
            "gpt-realtime-2.1",
            "gpt-realtime-2.1-mini",
            "gpt-image-2.6-sunburst");
    private List<String> claudeModels = List.of(
            "claude-fable-5-2",
            "claude-opus-5-6",
            "claude-sonnet-5-6",
            "claude-haiku-5-5",
            "claude-opus-5-5",
            "claude-sonnet-5-5",
            "claude-opus-4-8",
            "claude-sonnet-4-6");
    private List<String> geminiModels = List.of(
            "gemini-4-carbon",
            "gemini-4-neon",
            "gemini-helium",
            "gemini-4-hydrogen",
            "gemini-3.8-flash",
            "gemini-3.5-flash-lite",
            "gemini-3.1-pro-preview",
            "gemini-live-1");
    private List<String> mistralModels = List.of(
            "mistral-large-4",
            "mistral-small-4",
            "mistral-5-flash",
            "mistral-5-nano",
            "ministral-3-14b",
            "ministral-3-8b",
            "ministral-3-3b",
            "mistral-ocr-4-1");
    private List<String> groqModels = List.of(
            "openai/gpt-oss-120b",
            "openai/gpt-oss-20b",
            "llama-3.3-70b-versatile",
            "llama-3.1-8b-instant",
            "qwen/qwen3.8-27b",
            "minimaxai/minimax-m2.7",
            "whisper-large-v3",
            "whisper-large-v3-turbo");

    @FXML
    private VBox endpointGroup;
    @FXML
    private VBox Modeloption;
    @FXML
    private VBox customModelGroup;
    @FXML
    private VBox apiKeyGroup;
    @FXML
    private VBox templateGroup;
    @FXML
    private ToggleButton customButton;
    @FXML
    private ToggleButton openAiButton;
    @FXML
    private ComboBox<String> ModeloptionBox;
    @FXML
    private ToggleButton anthropicButton;
    @FXML
    private ToggleButton geminiButton;
    @FXML
    private ToggleButton mistralButton;
    @FXML
    private ToggleButton groqButton;
    CloudPopupController cloudPopup;
    @FXML
    private TextArea templateGroupArea;
    @FXML
    private TextField customModelGroupField;
    @FXML
    private PasswordField apiKeyGroupField;
    @FXML
    private TextField endpointField;

    public void setController(CloudPopupController control) {
        cloudPopup = control;
    }

    @FXML
    private void initialize() {
        handleNone();
        ToggleCustom(null);
        endpointGroup.managedProperty().bind(endpointGroup.visibleProperty());
        Modeloption.managedProperty().bind(Modeloption.visibleProperty());
        customModelGroup.managedProperty().bind(customModelGroup.visibleProperty());
        apiKeyGroup.managedProperty().bind(apiKeyGroup.visibleProperty());
        templateGroup.managedProperty().bind(templateGroup.visibleProperty());
    }

    private void setVisibleCustom(Boolean Visible) {
        if (Visible) {
            Modeloption.setVisible(false);
            endpointGroup.setVisible(true);
            customModelGroup.setVisible(true);
            templateGroup.setVisible(true);
            apiKeyGroup.setVisible(true);
            return;
        }
        Modeloption.setVisible(true);
        endpointGroup.setVisible(false);
        customModelGroup.setVisible(false);
        templateGroup.setVisible(false);
        apiKeyGroup.setVisible(true);
    }

    @FXML
    private void ToggleCustom(ActionEvent event) {
        if (customButton.isSelected()) {
            setVisibleCustom(true);
        } else {
            handleNone();
        }
    }

    @FXML
    private void openai(ActionEvent event) {
        if (openAiButton.isSelected()) {
            setVisibleCustom(false);
            ModeloptionBox.setItems(FXCollections.observableArrayList(openAiModels));
            ModeloptionBox.getSelectionModel().selectFirst();
        } else {
            handleNone();
        }
    }

    @FXML
    private void claude(ActionEvent event) {
        if (anthropicButton.isSelected()) {
            setVisibleCustom(false);
            ModeloptionBox.setItems(FXCollections.observableArrayList(claudeModels));
            ModeloptionBox.getSelectionModel().selectFirst();
        } else {
            handleNone();
        }
    }

    @FXML
    private void gemini(ActionEvent event) {
        if (geminiButton.isSelected()) {
            setVisibleCustom(false);
            ModeloptionBox.setItems(FXCollections.observableArrayList(geminiModels));
            ModeloptionBox.getSelectionModel().selectFirst();
        } else {
            handleNone();
        }
    }

    @FXML
    private void mistral(ActionEvent event) {
        if (mistralButton.isSelected()) {
            setVisibleCustom(false);
            ModeloptionBox.setItems(FXCollections.observableArrayList(mistralModels));
            ModeloptionBox.getSelectionModel().selectFirst();
        } else {
            handleNone();
        }
    }

    @FXML
    private void grop(ActionEvent event) {
        if (groqButton.isSelected()) {
            setVisibleCustom(false);
            ModeloptionBox.setItems(FXCollections.observableArrayList(groqModels));
            ModeloptionBox.getSelectionModel().selectFirst();
        } else {
            handleNone();
        }
    }

    @FXML
    private void handleNone() {
        if (!openAiButton.isSelected() && !anthropicButton.isSelected() && !geminiButton.isSelected()
                && !mistralButton.isSelected() && !groqButton.isSelected() && !customButton.isSelected()) {
            endpointGroup.setVisible(false);
            customModelGroup.setVisible(false);
            templateGroup.setVisible(false);
            Modeloption.setVisible(false);
            apiKeyGroup.setVisible(false);
        }
    }

    @FXML
    private void handleClose(ActionEvent event) {
        cloudPopup.close();
    }

    @FXML
    private void handleSubmit(ActionEvent event) {
        ShowError error = new ShowError();
        if (!openAiButton.isSelected() && !anthropicButton.isSelected() && !geminiButton.isSelected()
                && !mistralButton.isSelected() && !groqButton.isSelected() && !customButton.isSelected()) {
            error.showErrorDialog("Plz select a provider first");
        } else if (customButton.isSelected()
                && (endpointField.getText().isBlank() || customModelGroupField.getText().isBlank()
                        || apiKeyGroupField.getText().isBlank())) {
            error.showErrorDialog("Plz fill out all the requirment");
        } else if (!customButton.isSelected() && apiKeyGroupField.getText().isBlank()) {
            error.showErrorDialog("Plz fill in your api key");
        } else {
            // TODO :: Test model endpoint and api key
            error.showErrorDialog("what");
        }
    }
}