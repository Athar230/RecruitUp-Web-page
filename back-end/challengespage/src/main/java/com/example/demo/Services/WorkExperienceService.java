package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.WorkExperience;
import com.example.demo.Models.Users;
import com.example.demo.Repos.WorkExperienceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class WorkExperienceService {

    @Autowired
    private WorkExperienceRepository workExperienceRepository;

    // Get all work experience for a user
    // ordered by most recent first
    public List<WorkExperience> getWorkExperienceByUser(Users user) {
        return workExperienceRepository.findByUserOrderByStartDateDesc(user);
    }

    // Get one work experience by ID
    public Optional<WorkExperience> getWorkExperienceById(Long id) {
        return workExperienceRepository.findById(id);
    }

    // Get current jobs — where end date is null
    public List<WorkExperience> getCurrentJobs(Users user) {
        return workExperienceRepository.findByUserAndEndDateIsNull(user);
    }

    // Add work experience
    public WorkExperience addWorkExperience(WorkExperience workExperience) {
        return workExperienceRepository.save(workExperience);
    }

    // Update work experience
    public WorkExperience updateWorkExperience(WorkExperience workExperience) {
        return workExperienceRepository.save(workExperience);
    }

    // Delete work experience
    public void deleteWorkExperience(Long id) {
        workExperienceRepository.deleteById(id);
    }
}