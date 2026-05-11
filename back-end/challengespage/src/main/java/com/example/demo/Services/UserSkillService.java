package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.Skill;
import com.example.demo.Models.Users;
import com.example.demo.Models.UserSkill;
import com.example.demo.Models.UserSkillId;
import com.example.demo.Repos.UserSkillRepository;

import java.util.List;

@Service
public class UserSkillService {

    @Autowired
    private UserSkillRepository userSkillRepository;

    // Get all skills for a user
    public List<UserSkill> getSkillsByUser(Users user) {
        return userSkillRepository.findByUser(user);
    }

    // Add a skill to a user
    public UserSkill addSkillToUser(Users user, Skill skill, Integer proficiency) {
        if (userSkillRepository.existsByUserAndSkill(user, skill)) {
            throw new RuntimeException("User already has this skill!");
        }
        UserSkill userSkill = new UserSkill(
            user.getId(),
            skill.getSkillId(),
            proficiency
        );
        return userSkillRepository.save(userSkill);
    }

    // Remove a skill from a user
    public void removeSkillFromUser(Long userId, Long skillId) {
        UserSkillId id = new UserSkillId(userId, skillId);
        userSkillRepository.deleteById(id);
    }
}