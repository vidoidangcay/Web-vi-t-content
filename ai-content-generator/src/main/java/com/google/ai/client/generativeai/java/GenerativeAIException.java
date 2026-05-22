package com.google.ai.client.generativeai.java;

/**
 * Exception class for Generative AI errors
 */
public class GenerativeAIException extends Exception {
    public GenerativeAIException(String message) {
        super(message);
    }

    public GenerativeAIException(String message, Throwable cause) {
        super(message, cause);
    }
}
