package com.example.demo.Models;

public enum ChallengeType {

    // Recruiter challenges
    CODING("recruiter-challenges"),
    INTERVIEW("recruiter-challenges"),
    CRITICALTHINKING("recruiter-challenges"),

    // Coding challenges
    LOGICAL("psychometric-tests"),
    ABSTRACT("psychometric-tests"),
    NUMERICAL("psychometric-tests");

    private String type;

    // For when needing to associate a type with a challenge category
    ChallengeType(String type) { this.type = type; }

    public String getType() { return type; }
}




