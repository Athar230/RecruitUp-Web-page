package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.Models.SavedProfile;
import com.example.demo.Models.Users;
import java.util.List;

public interface SavedProfileRepository extends JpaRepository<SavedProfile, Long> {

    // Get all profiles a recruiter has saved
    // e.g. get all profiles Alice has saved
    List<SavedProfile> findByRecruiter(Users recruiter);

    // Get all recruiters who saved a specific jobseeker
    // e.g. find all recruiters who saved Nadine
    List<SavedProfile> findByJobseeker(Users jobseeker);

    // Check if a recruiter has already saved a jobseeker
    // prevents saving the same profile twice
    boolean existsByRecruiterAndJobseeker(Users recruiter, Users jobseeker);

    // Delete a saved profile — when recruiter unsaves someone
    @Transactional
    void deleteByRecruiterAndJobseeker(Users recruiter, Users jobseeker);
}