package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.WorkExperience;
import com.example.demo.Models.Users;
import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    // Get all work experience for a specific user
    // e.g. get all of Nadine's work experience
    List<WorkExperience> findByUser(Users user);

    // Get all work experience ordered by most recent first
    List<WorkExperience> findByUserOrderByStartDateDesc(Users user);

    // Get current jobs — where end date is null
    // e.g. find all jobs Nadine is currently working
    List<WorkExperience> findByUserAndEndDateIsNull(Users user);
}