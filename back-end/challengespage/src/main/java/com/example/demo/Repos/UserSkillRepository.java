package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.UserSkill;
import com.example.demo.Models.UserSkillId;
import com.example.demo.Models.Users;
import com.example.demo.Models.Skill;
import java.util.List;

public interface UserSkillRepository extends JpaRepository<UserSkill, UserSkillId> {

    // Get all skills for a specific user
    // e.g. get all of Nadine's skills
    List<UserSkill> findByUser(Users user);

    // Get all users that have a specific skill
    // e.g. find all jobseekers who know Java
    List<UserSkill> findBySkill(Skill skill);

    // Check if a user already has a skill (avoid duplicates)
    boolean existsByUserAndSkill(Users user, Skill skill);

}