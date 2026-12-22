package com.ui.documindai.service;

import java.io.IOException;

import com.ui.documindai.controllers.MainController;



public class OllamaStart {
    public String start() {
        try {
            new ProcessBuilder("ollama", "serve").start();
            return "started";
        } catch (IOException exception) {
            String defaultPath = System.getProperty("user.home") + "\\AppData\\Local\\Programs\\Ollama\\ollama.exe";
            try {
                new ProcessBuilder(defaultPath, "serve").start();
            } catch (IOException ex) {
                return "ollama is not installed";
            }
        }
        return "started";
    }

  public  Boolean is_alive() throws IOException{
        if(HttpHelper.get("")!=null){
            return  true;
        }
        return false;
  }
  public void RequestModels() throws IOException{
        if(is_alive()){
            MainController.setModels(null);
        }else{
            
        }
  }
}
