package com.marketing.ai.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "generated_content")
public class GeneratedContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String contentType; // BLOG_POST, CAPTION, EMAIL, SLOGAN, SEO

    @Column(nullable = false, length = 500)
    private String topic;

    @Column(nullable = false, length = 200)
    private String targetAudience;

    @Column(columnDefinition = "LONGTEXT")
    private String prompt;

    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String generatedText;

    @Column(length = 50)
    private String tone; // Professional, Casual, Formal, Creative

    @Column(length = 50)
    private String language; // vi, en

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    @Column
    private String status; // SUCCESS, FAILED

    // Constructors
    public GeneratedContent() {}

    public GeneratedContent(String contentType, String topic, String targetAudience,
                           String prompt, String generatedText, String tone, String language,
                           LocalDateTime createdAt, LocalDateTime updatedAt, String status) {
        this.contentType = contentType;
        this.topic = topic;
        this.targetAudience = targetAudience;
        this.prompt = prompt;
        this.generatedText = generatedText;
        this.tone = tone;
        this.language = language;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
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

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getGeneratedText() {
        return generatedText;
    }

    public void setGeneratedText(String generatedText) {
        this.generatedText = generatedText;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        status = "SUCCESS";
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
