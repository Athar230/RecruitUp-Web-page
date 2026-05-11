package com.example.demo.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.Skill;
import com.example.demo.Repos.SkillRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    // Get all skills
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    // Get skill by ID
    public Optional<Skill> getSkillById(Long id) {
        return skillRepository.findById(id);
    }

    // Get skill by name
    public Optional<Skill> getSkillByName(String skillName) {
        return skillRepository.findBySkillName(skillName);
    }

    // Add a new skill
    public Skill addSkill(Skill skill) {
        // Check skill doesn't already exist
        if (skillRepository.existsBySkillName(skill.getSkillName())) {
            throw new RuntimeException("Skill already exists!");
        }
        return skillRepository.save(skill);
    }

    // Delete a skill
    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }
}