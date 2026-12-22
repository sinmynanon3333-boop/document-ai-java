package com.ui.documindai.controllers;

import java.util.ArrayList;
import java.util.List;

import javafx.stage.Stage;

class ModelType {
    String modelName;
    int SizeParamt;
    String location;
    String campibility;
    ModelType(String modelname,int size,String locat,String camp){
        this.modelName=modelname;
        this.SizeParamt=size;
        this.location=locat;
        this.campibility=camp;
    }
    public ModelType getModel(){
        return  this;
    }
}

public class MainController {
    private static final MainController instance = new MainController();
    private static String selectedModel;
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

    public static void setSelectModel(String selectModel) {
        selectedModel = selectModel;
    }

    public static String getModel() {
        return selectedModel;
    }
    public  static  List<ModelType> getModels(){
        return  models;
    }
    public static  void setModels(List<ModelType> requestModel){
        models=requestModel;
    }

}
