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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Skill;
import com.example.demo.Services.SkillService;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "*")
public class SkillController {

    @Autowired
    private SkillService skillService;

    // GET /api/skills — get all skills
    @GetMapping
    public List<Skill> getAllSkills() {
        return skillService.getAllSkills();
    }

    // GET /api/skills/{id} — get one skill by ID
    @GetMapping("/{id}")
    public Skill getSkillById(@PathVariable Long id) {
        return skillService.getSkillById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Skill", "id", id
            ));
    }

    // GET /api/skills/name/{skillName} — get skill by name
    @GetMapping("/name/{skillName}")
    public Skill getSkillByName(@PathVariable String skillName) {
        return skillService.getSkillByName(skillName)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Skill", "name", skillName
            ));
    }

    // POST /api/skills — add a new skill
    @PostMapping
    public ResponseEntity<Skill> addSkill(@RequestBody Skill skill) {
        try {
            Skill saved = skillService.addSkill(skill);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // DELETE /api/skills/{id} — delete a skill
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        skillService.getSkillById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Skill", "id", id
            ));
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }
}