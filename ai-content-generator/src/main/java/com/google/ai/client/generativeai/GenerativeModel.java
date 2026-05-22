package com.google.ai.client.generativeai;

import com.google.ai.client.generativeai.java.GenerativeAIException;

/**
 * Stub implementation of GenerativeModel for Java 25 compatibility
 * The actual Google Generative AI library is not available in Maven repositories
 */
public class GenerativeModel {
    private final String modelName;
    private final String apiKey;

    public GenerativeModel(String modelName, String apiKey) {
        this.modelName = modelName;
        this.apiKey = apiKey;
    }

    public GenerateContentResponse generateContent(String prompt) throws GenerativeAIException {
        if (apiKey == null || apiKey.isEmpty() || "YOUR_API_KEY".equals(apiKey)) {
            throw new GenerativeAIException("API key not valid. Please configure google.ai.api.key in application.properties");
        }
        
        // Mock response for testing
        String mockResponse = "This is a mock response from Gemini API. " +
                "Please install the actual google-generativeai library to use real AI generation. " +
                "Current API Key configured: " + (apiKey != null && !apiKey.isEmpty() ? "***" : "NOT SET");
        
        return new GenerateContentResponse(mockResponse);
    }

    public String getModelName() {
        return modelName;
    }

    public String getApiKey() {
        return apiKey;
    }
}
