package service;


import config.AIConfig;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.io.IOException;

public class AIService {

    private final HttpClient client = HttpClient.newHttpClient();

    public String chat(String systemPrompt, String userPrompt)
            throws IOException, InterruptedException {

        // 1. Check API configuration
        if (AIConfig.API_KEY == null || AIConfig.API_KEY.isBlank()
                || AIConfig.API_URL == null || AIConfig.API_URL.isBlank()) {
            throw new IllegalStateException(
                    "AgentAus API configuration is missing.");
        }

        // 2. Create system message
        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", systemPrompt);

        // 3. Create user message
        JsonObject userMessage = new JsonObject();
        userMessage.addProperty("role", "user");
        userMessage.addProperty("content", userPrompt);

        // 4. Combine messages
        JsonArray messages = new JsonArray();
        messages.add(systemMessage);
        messages.add(userMessage);

        // 5. Create request body
        JsonObject body = new JsonObject();
        body.add("messages", messages);
        body.addProperty("stream", false);
        body.addProperty("max_completion_tokens",
                AIConfig.MAX_COMPLETION_TOKENS);

        // Disable tools for the initial connection test
        JsonArray tools = new JsonArray();

        JsonObject webSearch = new JsonObject();
        webSearch.addProperty("type", "agentaus_web_search");

        JsonObject webFetch = new JsonObject();
        webFetch.addProperty("type", "agentaus_web_fetch");

        tools.add(webSearch);
        tools.add(webFetch);

        body.add("tools", tools);

        // 6. Create HTTP request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(AIConfig.API_URL))
                .header("Authorization",
                        "Bearer " + AIConfig.API_KEY)
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(
                        AIConfig.TIMEOUT_SECONDS))
                .POST(HttpRequest.BodyPublishers
                        .ofString(body.toString()))
                .build();

        // 7. Send request
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        // 8. Check response status
        if (response.statusCode() != 200) {
            throw new IOException(
                    "AgentAus API Error: "
                            + response.statusCode()
                            + "\n" + response.body()
            );
        }

        // 9. Parse response
        JsonObject result = JsonParser
                .parseString(response.body())
                .getAsJsonObject();

        JsonObject choice = result
                .getAsJsonArray("choices")
                .get(0)
                .getAsJsonObject();

        // 10. Display token usage
        if (result.has("usage")) {
            System.out.println(
                    "Token Usage: " + result.get("usage"));
        }

        // 11. Check whether generation completed
        if (!"stop".equals(
                choice.get("finish_reason").getAsString())) {
            throw new IOException(
                    "Generation did not finish normally: "
                            + choice.get("finish_reason"));
        }

        // 12. Extract AI answer
        JsonElement content = choice
                .getAsJsonObject("message")
                .get("content");

        if (content == null || content.isJsonNull()) {
            throw new IOException("AI response has no text content.");
        }

        return content.getAsString();
    }
}
