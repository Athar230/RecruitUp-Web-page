package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.Project;
import com.example.demo.Models.Users;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    // Get all projects for a specific user
    // e.g. get all of Nadine's projects
    List<Project> findByUser(Users user);

    // Get all projects by type
    // e.g. find all "group" or "individual" projects
    List<Project> findByProjectType(String projectType);

    // Get all projects for a user by type
    // e.g. get all of Nadine's group projects
    List<Project> findByUserAndProjectType(Users user, String projectType);

    // Get all projects ordered by most recent first
    List<Project> findByUserOrderByCreatedAtDesc(Users user);

}