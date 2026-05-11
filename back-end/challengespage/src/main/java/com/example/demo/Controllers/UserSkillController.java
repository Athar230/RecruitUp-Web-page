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
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Skill;
import com.example.demo.Models.Users;
import com.example.demo.Models.UserSkill;
//import a14startup2.talentsearchpagebackend.Model.UserSkillId;
import com.example.demo.Services.SkillService;
import com.example.demo.Services.UserService;
import com.example.demo.Services.UserSkillService;

@RestController
@RequestMapping("/api/userskills")
@CrossOrigin(origins = "*")
public class UserSkillController {

    @Autowired
    private UserSkillService userSkillService;

    @Autowired
    private UserService userService;

    @Autowired
    private SkillService skillService;

    // GET /api/userskills/user/{userId} — get all skills for a user
    @GetMapping("/user/{userId}")
    public List<UserSkill> getSkillsByUser(@PathVariable Long userId) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        return userSkillService.getSkillsByUser(user);
    }

    // POST /api/userskills/{userId}/{skillId}/{proficiency}
    // add a skill to a user
    @PostMapping("/{userId}/{skillId}/{proficiency}")
    public ResponseEntity<UserSkill> addSkillToUser(
            @PathVariable Long userId,
            @PathVariable Long skillId,
            @PathVariable Integer proficiency) {
        Users user = userService.findByID(userId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "User", "id", userId
            ));
        Skill skill = skillService.getSkillById(skillId)
            .orElseThrow(() -> new ResourceNotFoundException(
               "Skill", "id", skillId
            ));
        try {
            UserSkill saved = userSkillService
                .addSkillToUser(user, skill, proficiency);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    // DELETE /api/userskills/{userId}/{skillId}
    // remove a skill from a user
    @DeleteMapping("/{userId}/{skillId}")
    public ResponseEntity<Void> removeSkillFromUser(
            @PathVariable Long userId,
            @PathVariable Long skillId) {
        userSkillService.removeSkillFromUser(userId, skillId);
        return ResponseEntity.noContent().build();
    }
}