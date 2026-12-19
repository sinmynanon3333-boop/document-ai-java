package com.ui.documindai;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;


public class SelectModelController extends BrowseController{
    
    @FXML Label selectedModel;
      public  void setModel(String modelName){
        selectedModel.setText(modelName);
    }
   
     @FXML private void Browse(ActionEvent event) throws IOException{
        // BrowseController selected=new BrowseController();
        this.onClickBrowse(event);
    }
}
