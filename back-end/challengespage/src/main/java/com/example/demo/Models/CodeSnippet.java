package com.example.demo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@Table(name = "code_snippets")
@EntityListeners(AuditingEntityListener.class)
public class CodeSnippet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "snippet_id")
    private Long snippetId;

    // Many snippets can belong to one project
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    private String language;         // e.g. "Java", "Python", "JavaScript"

    @Column(name = "code_content", columnDefinition = "TEXT")
    private String codeContent;      // the actual code — needs TEXT not varchar

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Default constructor — JPA requires this
    public CodeSnippet() {}

    // Constructor for creating code snippets in code
    public CodeSnippet(Project project, String language, String codeContent) {
        this.project = project;
        this.language = language;
        this.codeContent = codeContent;
    }

    // --- Getters and Setters ---

    public Long getSnippetId() {
        return snippetId;
    }

    public void setSnippetId(Long snippetId) {
        this.snippetId = snippetId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getCodeContent() {
        return codeContent;
    }

    public void setCodeContent(String codeContent) {
        this.codeContent = codeContent;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;   // no setter — Spring manages this automatically
    }
}
