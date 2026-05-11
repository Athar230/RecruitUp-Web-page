package com.example.demo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Project;
import com.example.demo.Models.Users;
import com.example.demo.Services.ProjectService;
import com.example.demo.Services.UserService;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    // GET /api/projects/user/{userId} — get all projects for a user
    @GetMapping("/user/{userId}")
    public List<Project> getProjectsByUser(@PathVariable Long userId) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return projectService.getProjectsByUser(user);
    }

    // GET /api/projects/{id} — get one project by ID
    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project", "id", id
            ));
    }

    // POST /api/projects — add a new project
    @PostMapping
    public ResponseEntity<Project> addProject(@RequestBody Project project) {
        Project saved = projectService.addProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/projects/{id} — update a project
    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id,
                                  @RequestBody Project project) {
        projectService.getProjectById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project", "id", id
            ));
        return projectService.updateProject(project);
    }

    // DELETE /api/projects/{id} — delete a project
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        projectService.getProjectById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project", "id", id
            ));
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}