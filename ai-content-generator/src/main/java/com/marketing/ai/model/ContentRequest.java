package com.marketing.ai.model;

public class ContentRequest {
    private String contentType; // BLOG_POST, CAPTION, EMAIL, SLOGAN, SEO
    private String topic;
    private String targetAudience;
    private String tone; // Professional, Casual, Formal, Creative
    private String language; // vi, en
    private Integer length; // word count for blog
    private String keywords; // for SEO

    // Constructors
    public ContentRequest() {}

    public ContentRequest(String contentType, String topic, String targetAudience,
                         String tone, String language, Integer length, String keywords) {
        this.contentType = contentType;
        this.topic = topic;
        this.targetAudience = targetAudience;
        this.tone = tone;
        this.language = language;
        this.length = length;
        this.keywords = keywords;
    }

    // Getters and Setters
    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Integer getLength() {
        return length;
    }

    public void setLength(Integer length) {
        this.length = length;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    // Validation
    public boolean isValid() {
        return contentType != null && !contentType.isEmpty()
                && topic != null && !topic.isEmpty()
                && targetAudience != null && !targetAudience.isEmpty();
    }
}
