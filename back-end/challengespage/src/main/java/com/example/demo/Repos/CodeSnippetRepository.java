package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.CodeSnippet;
import com.example.demo.Models.Project;
import java.util.List;

public interface CodeSnippetRepository extends JpaRepository<CodeSnippet, Long> {

    // Get all code snippets for a specific project
    // e.g. get all code snippets for Nadine's first project
    List<CodeSnippet> findByProject(Project project);

    // Get all code snippets by language
    // e.g. find all Java snippets
    List<CodeSnippet> findByLanguage(String language);

    // Get all code snippets for a project by language
    // e.g. get all Java snippets in a specific project
    List<CodeSnippet> findByProjectAndLanguage(Project project, String language);

}