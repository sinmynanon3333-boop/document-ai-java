package com.ui.documindai.service;

import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;

public class AiProviderRequest {
    public Boolean OpenAI(String prompt, String modelName, String apikey) throws IOException {
        String HttpBody = """
                {
                  "model": "%s",
                  "input": "%s"
                }
                """.formatted(modelName, prompt);
        JsonNode response = HttpHelper.post("https://api.openai.com/v1/responses", HttpBody, true, "Bearer " + apikey,
                "Authorization");
        if (response.has("error")) {
            ShowError error = new ShowError();
            error.showErrorDialog(response.get("message").asText());
            return false;
        }
        return true;
    }

    public Boolean Anthropic(String prompt, String modelName, String apikey) throws IOException {
        String HttpBody = """
                {
                  "model": "%s",
                  "max_tokens": 1024,
                  "messages": [
                    {
                      "role": "user",
                      "content": "%s"
                    }
                  ]
                }
                """.formatted(modelName, prompt);
        JsonNode response = HttpHelper.post("https://anthropic.com", HttpBody, true, apikey, "x-api-key");
        if (response.has("error")) {
            ShowError error = new ShowError();
            error.showErrorDialog(response.get("message").asText());
            return false;
        }
        return true;
    }

    public Boolean Gemini(String prompt, String modelName, String apikey) throws IOException {
        String HttpBody = """
                {
                  "contents": [
                    {
                      "parts": [
                        {
                          "text": "%s"
                        }
                      ]
                    }
                  ]
                }
                """.formatted(prompt);
        JsonNode response = HttpHelper.post("https://generativelanguage.googleapis.com/v1beta/models/"
                + modelName + ":generateContent", HttpBody, true, apikey, "x-goog-api-key");
        if (response.has("error")) {
            ShowError error = new ShowError();
            error.showErrorDialog(response.get("message").asText());
            return false;
        }
        return true;
    }

    public Boolean Mistral(String prompt, String modelName, String apikey) throws IOException {
        String HttpBody = """
                {
                  "model": "%s",
                  "messages": [
                    {
                      "role": "user",
                      "content": "%s"
                    }
                  ]
                }
                """.formatted(modelName, prompt);
        JsonNode response = HttpHelper.post("https://api.mistral.ai/v1/chat/completions", HttpBody, true,
                "Bearer " + apikey, "Authorization");
        if (response.get("object").asText() == "error" || response.get("detail").asText() == "Invalid API Key") {
            ShowError error = new ShowError();
            error.showErrorDialog(response.get("message").asText());
            return false;
        }
        return true;
    }

    public Boolean Groq(String prompt, String modelName, String apikey) throws IOException {
        String HttpBody = """
                {
                  "model": "%s",
                  "messages": [
                    {
                      "role": "user",
                      "content": "%s"
                    }
                  ]
                }
                """.formatted(modelName, prompt);
        JsonNode response = HttpHelper.post("https://api.groq.com/openai/v1/chat/completions", HttpBody, true,
                "Bearer " + apikey, "Authorization");
        if (response.has("error")) {
            ShowError error = new ShowError();
            error.showErrorDialog(response.get("message").asText());
            return false;
        }
        return true;
    }
    // public Boolean customeModel(m)
//    TODO : create custom model request
}
