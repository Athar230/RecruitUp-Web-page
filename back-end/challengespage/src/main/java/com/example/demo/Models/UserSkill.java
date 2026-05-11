package com.example.demo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_skills")
@IdClass(UserSkillId.class)     // tells JPA to use our helper class as the composite key
public class UserSkill {

    @Id                         // part 1 of composite key
    @Column(name = "user_id")
    private Long userId;

    @Id                         // part 2 of composite key
    @Column(name = "skill_id")
    private Long skillId;

    // lets you do: userSkill.getUser().getFirstName()
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private Users user;

    // lets you do: userSkill.getSkill().getSkillName()
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", insertable = false, updatable = false)
    private Skill skill;

    @Column(name = "proficiency_percentage")
    private Integer proficiencyPercentage;   // e.g. 85 means 85% proficient

    // Default constructor — JPA requires this
    public UserSkill() {}

    // Constructor for creating user skills in code
    public UserSkill(Long userId, Long skillId, Integer proficiencyPercentage) {
        this.userId = userId;
        this.skillId = skillId;
        this.proficiencyPercentage = proficiencyPercentage;
    }

    // --- Getters and Setters ---

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public Integer getProficiencyPercentage() {
        return proficiencyPercentage;
    }

    public void setProficiencyPercentage(Integer proficiencyPercentage) {
        this.proficiencyPercentage = proficiencyPercentage;
    }
}