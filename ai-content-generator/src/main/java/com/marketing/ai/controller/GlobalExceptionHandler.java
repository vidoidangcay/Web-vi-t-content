package com.marketing.ai.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.ModelAndView;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception e) {
        e.printStackTrace();
        ModelAndView mav = new ModelAndView();
        mav.setViewName("error");
        mav.addObject("message", e.getMessage());
        mav.addObject("stackTrace", getStackTrace(e));
        mav.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        return mav;
    }
    
    private String getStackTrace(Exception e) {
        StringBuilder sb = new StringBuilder();
        sb.append(e.getClass().getName()).append(": ").append(e.getMessage()).append("\n");
        for (StackTraceElement ste : e.getStackTrace()) {
            sb.append("  at ").append(ste).append("\n");
        }
        if (e.getCause() != null) {
            sb.append("Caused by: ");
            sb.append(getStackTrace((Exception) e.getCause()));
        }
        return sb.toString();
    }
}
