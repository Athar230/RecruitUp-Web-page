package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.SavedProfile;
import com.example.demo.Models.Users;
import com.example.demo.Repos.SavedProfileRepository;

import java.util.List;

@Service
public class SavedProfileService {

    @Autowired
    private SavedProfileRepository savedProfileRepository;

    // Get all profiles a recruiter has saved
    public List<SavedProfile> getSavedProfilesByRecruiter(Users recruiter) {
        return savedProfileRepository.findByRecruiter(recruiter);
    }

    // Get all recruiters who saved a specific jobseeker
    public List<SavedProfile> getRecruitersByJobseeker(Users jobseeker) {
        return savedProfileRepository.findByJobseeker(jobseeker);
    }

    // Save a profile — recruiter bookmarks a jobseeker
    public SavedProfile saveProfile(Users recruiter, Users jobseeker) {
        // Check recruiter hasn't already saved this jobseeker
        if (savedProfileRepository.existsByRecruiterAndJobseeker(recruiter, jobseeker)) {
            throw new RuntimeException("Profile already saved!");
        }
        return savedProfileRepository.save(new SavedProfile(recruiter, jobseeker));
    }

    // Unsave a profile — recruiter removes a bookmark
    public void unsaveProfile(Users recruiter, Users jobseeker) {
        savedProfileRepository.deleteByRecruiterAndJobseeker(recruiter, jobseeker);
    }

    // Check if a recruiter has already saved a jobseeker
    public boolean isProfileSaved(Users recruiter, Users jobseeker) {
        return savedProfileRepository.existsByRecruiterAndJobseeker(recruiter, jobseeker);
    }
}