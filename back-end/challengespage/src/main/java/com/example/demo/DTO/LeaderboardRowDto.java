package com.example.demo.DTO;

import com.example.demo.Models.Attempt;
import com.example.demo.security.AuthenticatedUser;

public class LeaderboardRowDto {
    private final Long userId;
    private final String name;
    private final String initials;
    private final String email;
    private final Integer score;
    private final String company;
    private final String assessmentType;
    private final String category;
    private final String degree;
    private final Integer year;
    private final String contactPath;

    public LeaderboardRowDto(Long userId,
            String name,
            String initials,
            String email,
            Integer score,
            String company,
            String assessmentType,
            String category,
            String degree,
            Integer year,
            String contactPath) {
        this.userId = userId;
        this.name = name;
        this.initials = initials;
        this.email = email;
        this.score = score;
        this.company = company;
        this.assessmentType = assessmentType;
        this.category = category;
        this.degree = degree;
        this.year = year;
        this.contactPath = contactPath;
    }

    public static LeaderboardRowDto fromAttempt(Attempt attempt, AuthenticatedUser viewer) {
        String firstName = attempt.getUser().getFirstName();
        String lastName = attempt.getUser().getLastName();
        String fullName = String.format("%s %s", firstName, lastName).trim();
        String initials = buildInitials(firstName, lastName);
        String contactPath = canAccessProfile(attempt, viewer)
                ? "/profiles/" + attempt.getUser().getId()
                : null;

        return new LeaderboardRowDto(
                attempt.getUser().getId(),
                fullName,
                initials,
                attempt.getUser().getEmail(),
                attempt.getScore(),
                attempt.getChallenge().getCompanyName(),
                attempt.getChallenge().getChallengeType().getType(),
                attempt.getChallenge().getDifficulty().toString().toLowerCase(),
                attempt.getUser().getDegree(),
                attempt.getUser().getGradYear(),
                contactPath);
    }

    private static boolean canAccessProfile(Attempt attempt, AuthenticatedUser viewer) {
        if (viewer == null) {
            return false;
        }
        if (viewer.isRecruiter()) {
            return true;
        }
        return attempt.getUser().getId().equals(viewer.userId());
    }

    private static String buildInitials(String firstName, String lastName) {
        StringBuilder initials = new StringBuilder();
        if (firstName != null && !firstName.isBlank()) {
            initials.append(Character.toUpperCase(firstName.charAt(0)));
        }
        if (lastName != null && !lastName.isBlank()) {
            initials.append(Character.toUpperCase(lastName.charAt(0)));
        }
        return initials.toString();
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getInitials() {
        return initials;
    }

    public String getEmail() {
        return email;
    }

    public Integer getScore() {
        return score;
    }

    public String getCompany() {
        return company;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    public String getCategory() {
        return category;
    }

    public String getDegree() {
        return degree;
    }

    public Integer getYear() {
        return year;
    }

    public String getContactPath() {
        return contactPath;
    }
}
