package com.ui.documindai.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.ui.documindai.controllers.MainController;

public class OllamaStart {
    private List<MainController.ModelType> modelsRequest = new ArrayList<>();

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

    public Boolean is_alive() throws IOException {
        JsonNode request = HttpHelper.get("http://localhost:11434/api/tags");
        if (request == null) {
            return false;
        }
        FormatNum formatted = new FormatNum();
        JsonNode models = request.get("models");
        for (JsonNode model : models) {
            String name = model.get("name").asText();
            String Size = model.path("details").get("parameter_size").asText();
            int context = model.path("details").get("context_length").asInt();
            JsonNode capability = model.get("capabilities");
            String[] camp;
            camp = new String[capability.size()];
            for (int i = 0; i < capability.size(); i++) {
                camp[i] = capability.get(i).asText();
            }
            formatted.setFormat(context);
            MainController.ModelType modelInsert = new MainController.ModelType(name, Size,
                    "Context : " + formatted.getFormat(),
                    camp);
            modelsRequest.add(modelInsert);
        }
        return true;
    }

    public void RequestModels() throws IOException {
        if (is_alive()) {
            MainController.setModels(modelsRequest);
        } else {
            if (this.start() == "started") {
                this.RequestModels();
            } else {
                System.out.println("Model is not install");
            }
        }
    }
}
