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
import com.example.demo.Models.Users;
import com.example.demo.Models.WorkExperience;
import com.example.demo.Services.UserService;
import com.example.demo.Services.WorkExperienceService;

@RestController
@RequestMapping("/api/workexperience")
@CrossOrigin(origins = "*")
public class WorkExperienceController {

    @Autowired
    private WorkExperienceService workExperienceService;

    @Autowired
    private UserService userService;

    // GET /api/workexperience/user/{userId}
    @GetMapping("/user/{userId}")
    public List<WorkExperience> getWorkExperienceByUser(
            @PathVariable Long userId) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return workExperienceService.getWorkExperienceByUser(user);
    }

    // GET /api/workexperience/user/{userId}/current
    @GetMapping("/user/{userId}/current")
    public List<WorkExperience> getCurrentJobs(@PathVariable Long userId) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return workExperienceService.getCurrentJobs(user);
    }

    // GET /api/workexperience/{id}
    @GetMapping("/{id}")
    public WorkExperience getWorkExperienceById(@PathVariable Long id) {
        return workExperienceService.getWorkExperienceById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Work expirience", "id", id
            ));
    }

    // POST /api/workexperience
    @PostMapping
    public ResponseEntity<WorkExperience> addWorkExperience(
            @RequestBody WorkExperience workExperience) {
        WorkExperience saved = workExperienceService
            .addWorkExperience(workExperience);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/workexperience/{id}
    @PutMapping("/{id}")
    public WorkExperience updateWorkExperience(
            @PathVariable Long id,
            @RequestBody WorkExperience workExperience) {
        workExperienceService.getWorkExperienceById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Work expirience", "id", id
            ));
        return workExperienceService.updateWorkExperience(workExperience);
    }

    // DELETE /api/workexperience/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkExperience(@PathVariable Long id) {
        workExperienceService.getWorkExperienceById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Work expirience", "id", id
            ));
        workExperienceService.deleteWorkExperience(id);
        return ResponseEntity.noContent().build();
    }
}
