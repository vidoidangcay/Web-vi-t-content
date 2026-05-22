package com.marketing.ai.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.marketing.ai.model.GeneratedContent;

import jakarta.persistence.EntityManager;

@Repository
public class GeneratedContentRepositoryImpl {
    
    @Autowired
    private EntityManager entityManager;
    
    public GeneratedContent save(GeneratedContent entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
            return entity;
        } else {
            return entityManager.merge(entity);
        }
    }
    
    public List<GeneratedContent> findAllByOrderByCreatedAtDesc() {
        String query = "SELECT g FROM GeneratedContent g ORDER BY g.createdAt DESC";
        return entityManager.createQuery(query, GeneratedContent.class).getResultList();
    }
    
    public List<GeneratedContent> findByContentTypeOrderByCreatedAtDesc(String contentType) {
        String query = "SELECT g FROM GeneratedContent g WHERE g.contentType = :contentType ORDER BY g.createdAt DESC";
        return entityManager.createQuery(query, GeneratedContent.class)
            .setParameter("contentType", contentType)
            .getResultList();
    }
    
    public List<GeneratedContent> findByTopicContainingIgnoreCaseOrderByCreatedAtDesc(String topic) {
        String query = "SELECT g FROM GeneratedContent g WHERE LOWER(g.topic) LIKE LOWER(:topic) ORDER BY g.createdAt DESC";
        return entityManager.createQuery(query, GeneratedContent.class)
            .setParameter("topic", "%" + topic + "%")
            .getResultList();
    }
    
    public Optional<GeneratedContent> findById(Long id) {
        return Optional.ofNullable(entityManager.find(GeneratedContent.class, id));
    }
    
    public List<GeneratedContent> findAll() {
        return findAllByOrderByCreatedAtDesc();
    }
    
    public long count() {
        return entityManager.createQuery("SELECT COUNT(g) FROM GeneratedContent g", Long.class).getSingleResult();
    }
    
    public void deleteById(Long id) {
        Optional<GeneratedContent> entity = findById(id);
        if (entity.isPresent()) {
            delete(entity.get());
        }
    }
    
    public void delete(GeneratedContent entity) {
        entityManager.remove(entityManager.merge(entity));
    }
}
