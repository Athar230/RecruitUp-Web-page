package com.example.demo.Models;

import java.io.Serializable;
import java.util.Objects;

public class UserSkillId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long userId;     // part 1 of the composite key
    private Long skillId;    // part 2 of the composite key

    // Default constructor — required
    public UserSkillId() {}

    // Constructor
    public UserSkillId(Long userId, Long skillId) {
        this.userId = userId;
        this.skillId = skillId;
    }

    // These two methods are REQUIRED — JPA uses them to compare
    // two UserSkillId objects and check if they're the same row
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserSkillId)) return false;
        UserSkillId that = (UserSkillId) o;
        return Objects.equals(userId, that.userId) &&
               Objects.equals(skillId, that.skillId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, skillId);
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
}