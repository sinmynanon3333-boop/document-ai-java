package com.ui.documindai.controllers;

import java.util.ArrayList;
import java.util.List;

import javafx.stage.Stage;

public class MainController {
    public static class ModelType {
        String modelName;
        String SizeParamt;
        String ContextLen;
        String[] campibility;

        public ModelType(String modelname, String size, String Context, String[] camp) {
            this.modelName = modelname;
            this.SizeParamt = size;
            this.ContextLen = Context;
            this.campibility = camp;
        }

        public ModelType getModel() {
            return this;
        }

        @Override
        public String toString() {
            return "Model: " + this.modelName + ", Size : " + this.SizeParamt + ", Context : " + this.ContextLen;
        }
    }

    public static class CloudType {
        String modelName;
        String providerName;
        String apikey;
    }

    private static final MainController instance = new MainController();
    private static MainController.ModelType selectedModel;
    private static MainController.CloudType cloudModel;
    private static Stage popUp;
    private static List<ModelType> models = new ArrayList<>();

    private MainController() {

    }

    public static MainController getInstance() {
        return instance;
    }

    public static void setStagePopUp(Stage pop) {
        popUp = pop;
    }

    public static Stage getStage() {
        return popUp;
    }

    public static void setSelectModel(MainController.ModelType selectModel) {
        selectedModel = selectModel;
    }

    public static MainController.ModelType getModel() {
        return selectedModel;
    }

    public static List<ModelType> getModels() {
        return models;
    }

    public static void setModels(List<ModelType> requestModel) {
        models = requestModel;
    }

    public static void setCloudModel(MainController.CloudType cloud) {
        cloudModel = cloud;
    }

    public static MainController.CloudType getCloudModel() {
        return cloudModel;
    }

}
