package com.example.demo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto increment 1, 2, 3...
    @Column(name = "skill_id")
    private Long skillId;

    @Column(name = "skill_name", unique = true, nullable = false)
    private String skillName;    // e.g. "Java", "Python", "React"
                                 // unique = true stops "Java" being added twice

    // Default constructor — JPA requires this
    public Skill() {}

    // Constructor for creating skills in code
    public Skill(String skillName) {
        this.skillName = skillName;
    }

    // --- Getters and Setters ---

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }
}