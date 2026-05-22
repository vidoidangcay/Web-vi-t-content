package com.marketing.ai.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.marketing.ai.model.ContentRequest;
import com.marketing.ai.model.GeneratedContent;
import com.marketing.ai.repository.GeneratedContentRepositoryImpl;

@Service
@Transactional
public class ContentGeneratorService {
    private static final Logger log = LoggerFactory.getLogger(ContentGeneratorService.class);
    private final GeneratedContentRepositoryImpl repository;
    private final String apiKey;
    private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta1/models/deep-research-pro-preview-12-2025:generateContent";

    public ContentGeneratorService(@Value("${google.ai.api.key}") String apiKey,
                                   GeneratedContentRepositoryImpl repository) {
        this.apiKey = apiKey;
        this.repository = repository;
        if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_API_KEY")) {
            log.warn("Google API key not configured. Using mock mode.");
        } else {
            log.info("Google Generative AI API initialized with key: " + apiKey.substring(0, Math.min(10, apiKey.length())) + "...");
        }
    }

    public GeneratedContent generateContent(ContentRequest request) {
        try {
            if (!request.isValid()) {
                throw new IllegalArgumentException("Invalid content request");
            }

            String prompt = buildPrompt(request);
            String generatedText = callGeminiAPI(prompt);

            GeneratedContent content = new GeneratedContent();
            content.setContentType(request.getContentType());
            content.setTopic(request.getTopic());
            content.setTargetAudience(request.getTargetAudience());
            content.setPrompt(prompt);
            content.setGeneratedText(generatedText);
            content.setTone(request.getTone() != null ? request.getTone() : "Professional");
            content.setLanguage(request.getLanguage() != null ? request.getLanguage() : "en");
            content.setStatus("SUCCESS");
            content.setCreatedAt(LocalDateTime.now());

            return repository.save(content);
        } catch (Exception e) {
            log.error("Error generating content: ", e);
            throw new RuntimeException("Failed to generate content: " + e.getMessage(), e);
        }
    }

    private String callGeminiAPI(String prompt) {
        try {
            if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_API_KEY")) {
                log.warn("API key not configured. Using mock response.");
                return "Mock Response: " + prompt.substring(0, Math.min(50, prompt.length())) + "... (Configure API key for real responses)";
            }

            HttpClient client = HttpClient.newHttpClient();
            Map<String, Object> requestBody = new HashMap<>();
            Map<String, Object> content = new HashMap<>();
            Map<String, Object> part = new HashMap<>();
            part.put("text", prompt);
            content.put("parts", List.of(part));
            requestBody.put("contents", List.of(content));

            ObjectMapper mapper = new ObjectMapper();
            String jsonBody = mapper.writeValueAsString(requestBody);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(GEMINI_API_URL + "?key=" + apiKey))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Map<String, Object> responseMap = mapper.readValue(response.body(), Map.class);
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) responseMap.get("candidates");
                if (candidates != null && !candidates.isEmpty()) {
                    Map<String, Object> candidate = candidates.get(0);
                    Map<String, Object> contentMap = (Map<String, Object>) candidate.get("content");
                    if (contentMap != null) {
                        List<Map<String, Object>> parts = (List<Map<String, Object>>) contentMap.get("parts");
                        if (parts != null && !parts.isEmpty()) {
                            String result = (String) parts.get(0).get("text");
                            if (result != null && !result.isEmpty()) {
                                log.info("Successfully generated content from Gemini API");
                                return result;
                            }
                        }
                    }
                }
                return "Empty response from API";
            } else {
                log.error("Gemini API HTTP error: {}", response.statusCode());
                return "API Error " + response.statusCode() + ": " + response.body().substring(0, Math.min(200, response.body().length()));
            }
        } catch (Exception e) {
            log.error("Error calling Gemini API: {}", e.getMessage(), e);
            return "Error: " + e.getMessage();
        }
    }

    private String buildPrompt(ContentRequest request) {
        StringBuilder prompt = new StringBuilder();

        String language = "Vietnamese".equals(request.getLanguage()) || "vi".equals(request.getLanguage()) ? "Vietnamese" : "English";

        switch (request.getContentType().toUpperCase()) {
            case "BLOG_POST":
                prompt.append("Write a high-quality blog post in ").append(language).append(" about: ").append(request.getTopic())
                        .append("\nTarget Audience: ").append(request.getTargetAudience())
                        .append("\nTone: ").append(request.getTone())
                        .append("\nWord count: ").append(request.getLength() != null ? request.getLength() : 1000).append(" words")
                        .append("\nMake it engaging, informative, and SEO-friendly.");
                break;
            case "CAPTION":
                prompt.append("Write an engaging Instagram caption in ").append(language).append(" for: ").append(request.getTopic())
                        .append("\nTarget Audience: ").append(request.getTargetAudience())
                        .append("\nTone: ").append(request.getTone())
                        .append("\nInclude relevant hashtags and emojis.");
                break;
            case "EMAIL":
                prompt.append("Write a professional marketing email in ").append(language).append(" about: ").append(request.getTopic())
                        .append("\nTarget Audience: ").append(request.getTargetAudience())
                        .append("\nTone: ").append(request.getTone())
                        .append("\nInclude compelling subject line and call-to-action.");
                break;
            case "SLOGAN":
                prompt.append("Create 5 catchy slogans or taglines in ").append(language).append(" for: ").append(request.getTopic())
                        .append("\nTarget Audience: ").append(request.getTargetAudience())
                        .append("\nTone: ").append(request.getTone())
                        .append("\nMake them memorable and persuasive.");
                break;
            case "SEO":
                prompt.append("Optimize the following for SEO in ").append(language).append(":\nTopic: ").append(request.getTopic())
                        .append("\nTarget Keywords: ").append(request.getKeywords())
                        .append("\nTarget Audience: ").append(request.getTargetAudience())
                        .append("\nProvide: Meta description, SEO title, H1 suggestions, and content tips.");
                break;
            default:
                throw new IllegalArgumentException("Unknown content type: " + request.getContentType());
        }

        return prompt.toString();
    }

    public Optional<GeneratedContent> getContent(Long id) {
        return repository.findById(id);
    }

    public List<GeneratedContent> getAllContent() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public List<GeneratedContent> getContentByType(String contentType) {
        return repository.findByContentTypeOrderByCreatedAtDesc(contentType);
    }

    public List<GeneratedContent> searchContent(String keyword) {
        return repository.findByTopicContainingIgnoreCaseOrderByCreatedAtDesc(keyword);
    }

    public void deleteContent(Long id) {
        repository.deleteById(id);
    }
}
