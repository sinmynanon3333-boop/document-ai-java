package com.ui.documindai.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class HttpHelper {
    public static JsonNode get(String url) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
            HttpResponse<String> response;
            try {
                response = client.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (InterruptedException exception) {
                System.out.println("Request interrupted ");
                return null;
            }
            if (response.statusCode() != 200) {
                return null;
            }
            ObjectMapper jsonMap = new ObjectMapper();
            JsonNode json = jsonMap.readTree(response.body());
            return json;
        } catch (IOException exxException) {
            return null;
        }
    }

    public static JsonNode post(String url, String jsonBody, Boolean IsAuthor, String apiKey, String AuthorHeader)
            throws IOException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request;
        if (IsAuthor) {
            request = HttpRequest.newBuilder().uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header(AuthorHeader, apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
        } else {
            request = HttpRequest.newBuilder().uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
        }

        HttpResponse<String> response;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException exception) {
            System.out.println("Request interrupted ");
            return null;
        }
        ObjectMapper jsonMap = new ObjectMapper();
        JsonNode json = jsonMap.readTree(response.body());
        return json;
    }

}
