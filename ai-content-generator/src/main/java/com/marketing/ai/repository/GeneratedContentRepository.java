package com.marketing.ai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marketing.ai.model.GeneratedContent;

@Repository
public interface GeneratedContentRepository extends JpaRepository<GeneratedContent, Long> {
    List<GeneratedContent> findAllByOrderByCreatedAtDesc();
    List<GeneratedContent> findByContentTypeOrderByCreatedAtDesc(String contentType);
    List<GeneratedContent> findByTopicContainingIgnoreCaseOrderByCreatedAtDesc(String topic);
}
