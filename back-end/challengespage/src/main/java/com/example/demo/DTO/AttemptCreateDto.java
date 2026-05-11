package com.example.demo.DTO;

public class AttemptCreateDto {
    private Long userId;
    private Long challengeId;
    private Integer score;

    public AttemptCreateDto() {
    }

    public AttemptCreateDto(Long userId, Long challengeId, Integer score) {
        this.userId = userId;
        this.challengeId = challengeId;
        this.score = score;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getChallengeId() {
        return challengeId;
    }

    public void setChallengeId(Long challengeId) {
        this.challengeId = challengeId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
