package com.marketing.ai.model;

public class ContentResponse {
    private Long id;
    private String contentType;
    private String generatedText;
    private String topic;
    private String status;
    private String message;
    private Boolean success;

    // Constructors
    public ContentResponse() {}

    public ContentResponse(Long id, String contentType, String generatedText,
                          String topic, String status, String message, Boolean success) {
        this.id = id;
        this.contentType = contentType;
        this.generatedText = generatedText;
        this.topic = topic;
        this.status = status;
        this.message = message;
        this.success = success;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getGeneratedText() {
        return generatedText;
    }

    public void setGeneratedText(String generatedText) {
        this.generatedText = generatedText;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }
}
