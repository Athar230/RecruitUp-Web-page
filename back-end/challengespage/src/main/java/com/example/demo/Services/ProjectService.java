package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.Project;
import com.example.demo.Models.Users;
import com.example.demo.Repos.ProjectRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    // Get all projects for a user
    public List<Project> getProjectsByUser(Users user) {
        return projectRepository.findByUserOrderByCreatedAtDesc(user);
    }

    // Get one project by ID
    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    // Get projects by type for a user
    // e.g. get all of Nadine's group projects
    public List<Project> getProjectsByUserAndType(Users user, String projectType) {
        return projectRepository.findByUserAndProjectType(user, projectType);
    }

    // Add a new project
    public Project addProject(Project project) {
        return projectRepository.save(project);
    }

    // Update a project
    public Project updateProject(Project project) {
        return projectRepository.save(project);
    }

    // Delete a project
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}