package com.ptc.cbops;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.model.output.TokenUsage;

public class DayOneLesson {

    public static void main(String[] args) {
        String apiKey = System.getenv("GEMINI_API_KEY");
  
        System.out.println(apiKey);
		
		  if (apiKey == null || apiKey.isBlank()) {
		  System.err.println("Error: GEMINI_API_KEY environment variable is not set.");
		  System.exit(1); }
		  
		  GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
		  .apiKey(apiKey) .modelName("gemini-3.6-flash") .temperature(0.1) .build();
		  
		  UserMessage prompt = UserMessage.
		  from("Explain the JVM Heap vs Stack memory in 2 concise sentences.");
		  
		  System.out.println("Executing API call to Gemini engine...\n");
		  Response<AiMessage> response = model.generate(prompt);
		  
		  System.out.println("=== Output Text ===");
		  System.out.println(response.content().text());
		  
		  TokenUsage tokens = response.tokenUsage(); if (tokens != null) {
		  System.out.println("\n=== Token Usage Telemetry ===");
		  System.out.println("Input Tokens:  " + tokens.inputTokenCount());
		  System.out.println("Output Tokens: " + tokens.outputTokenCount());
		  System.out.println("Total Tokens:  " + tokens.totalTokenCount()); }
		 
    }
}