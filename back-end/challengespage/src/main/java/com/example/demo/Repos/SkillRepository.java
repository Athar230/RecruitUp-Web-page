package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.Skill;
import java.util.Optional;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    // Find skill by name e.g. "Java", "Python"
    Optional<Skill> findBySkillName(String skillName);

    // Check if skill already exists (avoid duplicates)
    boolean existsBySkillName(String skillName);

}