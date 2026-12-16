
package com.arpan.aibuildpilot.service;

import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@Service
public class BuildService {

    HttpClient client = HttpClient.newHttpClient();

    public String generateApplication(String prompt) {

        String url = "https://api.groq.com/openai/v1/chat/completions";

        try {

            JsonMapper mapper = JsonMapper.builder().build();

            String systemInstruction =
                    "You are an expert frontend developer and application builder. "

                    + "YOUR MAIN TASK: "
                    + "Build exactly the application requested by the user. "
                    + "Understand the user's requested application before generating code. "
                    + "Do not replace the requested application with a different application. "
                    + "Never generate a task manager unless the user specifically requests one. "

                    + "APPLICATION REQUIREMENTS: "
                    + "Create a complete and functional application, not just a static design. "
                    + "The interface must match the requested application type. "
                    + "Include the features relevant to the requested application. "
                    + "Do not add unrelated features. "

                    + "FUNCTIONALITY REQUIREMENTS: "
                    + "Every button must perform its intended action. "
                    + "Forms must accept input and process submissions. "
                    + "Validate user inputs. "
                    + "Update the interface when data changes. "
                    + "Calculations and totals must update automatically. "
                    + "Search and filters must work when requested. "
                    + "Add, edit and delete operations must work when requested. "
                    + "Charts and statistics must use actual application data. "
                    + "Do not create decorative buttons. "
                    + "Do not leave unfinished features. "

                    + "JAVASCRIPT REQUIREMENTS: "
                    + "Use plain JavaScript without frameworks. "
                    + "Use normal functions and event listeners. "
                    + "Maintain application data using JavaScript variables and arrays. "
                    + "Update displayed content whenever data changes. "
                    + "Ensure every event listener refers to an existing HTML element. "
                    + "Do not use localStorage or external APIs. "

                    + "OUTPUT REQUIREMENTS: "
                    + "Return one complete HTML document. "
                    + "Put CSS inside style tags. "
                    + "Put JavaScript inside script tags. "
                    + "Do not use Markdown code fences. "
                    + "Do not include explanations outside the HTML. "
                    + "Start with <!DOCTYPE html>.";

            String userInstruction =
                    "Build the following application exactly as described. "
                    + "The application type and requirements must come from my request. "
                    + "Do not substitute another application or use a generic task manager template. "
                    + "My application request is: "
                    + prompt;

            Map<String, Object> requestData = Map.of(
                    "model", "openai/gpt-oss-20b",
                    "messages", List.of(
                            Map.of(
                                    "role", "system",
                                    "content", systemInstruction
                            ),
                            Map.of(
                                    "role", "user",
                                    "content", userInstruction
                            )
                    )
            );

            String requestBody = mapper.writeValueAsString(requestData);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + System.getenv("GROQ_API_KEY"))
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("Groq HTTP Status: " + response.statusCode());
            System.out.println("User Prompt: " + prompt);

            if (response.statusCode() != 200) {

                System.out.println("Groq Error Response: " + response.body());

                return "Groq API Error: " + response.body();
            }

            JsonNode root = mapper.readTree(response.body());

            if (root.get("choices") == null
                    || root.get("choices").size() == 0) {

                System.out.println("Unexpected Groq Response: " + response.body());

                return "Groq returned an unexpected response.";
            }

            String aiResponse = root
                    .get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asString();

            System.out.println("Generated Application:");
            System.out.println(aiResponse);

            return aiResponse;

        } catch (Exception e) {

            e.printStackTrace();

            return "Error calling Groq API: " + e.getMessage();
        }
    }
}
