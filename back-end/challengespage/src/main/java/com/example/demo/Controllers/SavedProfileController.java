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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.SavedProfile;
import com.example.demo.Models.Users;
import com.example.demo.Services.SavedProfileService;
import com.example.demo.Services.UserService;

@RestController
@RequestMapping("/api/saved")
@CrossOrigin(origins = "*")
public class SavedProfileController {

    @Autowired
    private SavedProfileService savedProfileService;

    @Autowired
    private UserService userService;

    // GET /api/saved/recruiter/{recruiterId}
    @GetMapping("/recruiter/{recruiterId}")
    public List<SavedProfile> getSavedByRecruiter(
            @PathVariable Long recruiterId) {
        Users recruiter = userService.findByID(recruiterId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Recruiter", "id", recruiterId
            ));
        return savedProfileService.getSavedProfilesByRecruiter(recruiter);
    }

    // GET /api/saved/jobseeker/{jobseekerId}
    @GetMapping("/jobseeker/{jobseekerId}")
    public List<SavedProfile> getSavedByJobseeker(
            @PathVariable Long jobseekerId) {
        Users jobseeker = userService.findByID(jobseekerId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Jobseeker", "id", jobseekerId
            ));
        return savedProfileService.getRecruitersByJobseeker(jobseeker);
    }

    // GET /api/saved/check/{recruiterId}/{jobseekerId}
    @GetMapping("/check/{recruiterId}/{jobseekerId}")
    public boolean isProfileSaved(
            @PathVariable Long recruiterId,
            @PathVariable Long jobseekerId) {
        Users recruiter = userService.findByID(recruiterId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Recruiter", "id", recruiterId
            ));
        Users jobseeker = userService.findByID(jobseekerId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Jobseeker", "id", jobseekerId
            ));
        return savedProfileService.isProfileSaved(recruiter, jobseeker);
    }

    // POST /api/saved/{recruiterId}/{jobseekerId}
    @PostMapping("/{recruiterId}/{jobseekerId}")
    public ResponseEntity<SavedProfile> saveProfile(
            @PathVariable Long recruiterId,
            @PathVariable Long jobseekerId) {
        Users recruiter = userService.findByID(recruiterId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Recruiter", "id", recruiterId
            ));
        Users jobseeker = userService.findByID(jobseekerId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Jobseeker", "id", jobseekerId
            ));
        try {
            SavedProfile saved = savedProfileService
                .saveProfile(recruiter, jobseeker);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // DELETE /api/saved/{recruiterId}/{jobseekerId}
    @DeleteMapping("/{recruiterId}/{jobseekerId}")
    public ResponseEntity<Void> unsaveProfile(
            @PathVariable Long recruiterId,
            @PathVariable Long jobseekerId) {
        Users recruiter = userService.findByID(recruiterId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Recruiter", "id", recruiterId
            ));
        Users jobseeker = userService.findByID(jobseekerId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Jobseeker", "id", jobseekerId
            ));
        savedProfileService.unsaveProfile(recruiter, jobseeker);
        return ResponseEntity.noContent().build();
    }
}