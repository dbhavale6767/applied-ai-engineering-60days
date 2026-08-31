package com.ptc.cbops;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.TokenUsage;

public class DayTwoLesson {

    public static void main(String[] args) {
        String apiKey = System.getenv("GEMINI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("Error: GEMINI_API_KEY environment variable is not set.");
            System.exit(1);
        }

        String promptText = "Generate a JSON schema for a Vehicle entity containing: id, make, model, year, and fuelType. Output only raw JSON.";

        System.out.println("=================================================");
        System.out.println("EXPERIMENT A: Deterministic Engine (Temperature = 0.0)");
        System.out.println("=================================================");
        executeInference(apiKey, 0.0, promptText);

        System.out.println("\n=================================================");
        System.out.println("EXPERIMENT B: Creative Engine (Temperature = 1.0)");
        System.out.println("=================================================");
        executeInference(apiKey, 1.0, promptText);
    }

    private static void executeInference(String apiKey, double temperature, String promptText) {
        // 1. Build Model with specific Temperature
    	GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-3.6-flash")
                .temperature(temperature)
                .topP(0.95)
                .build();

        // 2. Measure Round-Trip Latency
        long startTime = System.currentTimeMillis();

        ChatResponse response = model.chat(ChatRequest.builder()
                .messages(UserMessage.from(promptText))
                .build());

        long elapsedTime = System.currentTimeMillis() - startTime;

        // 3. Print Output & Telemetry
        System.out.println(response.aiMessage().text());
        System.out.println("-------------------------------------------------");
        System.out.println("Latency:        " + elapsedTime + " ms");

        TokenUsage tokens = response.tokenUsage();
        if (tokens != null) {
            System.out.println("Input Tokens:   " + tokens.inputTokenCount());
            System.out.println("Output Tokens:  " + tokens.outputTokenCount());
            System.out.println("Total Tokens:   " + tokens.totalTokenCount());
        }
    }
}
