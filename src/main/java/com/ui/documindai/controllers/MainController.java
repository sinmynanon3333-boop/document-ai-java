package com.ui.documindai.controllers;

import javafx.stage.Stage;

public class MainController {
    private static final MainController instance = new MainController();
    private static String selectedModel;
    private static Stage popUp;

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

    public static void setSelectModel(String selectModel) {
        selectedModel = selectModel;
    }

    public static String getModel() {
        return selectedModel;
    }

}
