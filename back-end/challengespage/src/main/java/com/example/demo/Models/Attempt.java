package com.example.demo.Models;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Attempt {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attemptId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private Users user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "challenge_id")
    private Challenge challenge;

    @Column(nullable = false)
    private Integer score; // 0-100

    @Column(nullable = false)
    private LocalDateTime attemptedAt = LocalDateTime.now();

    public Attempt() {}

    public Attempt(Users user, Challenge challenge, Integer score) {
        this.user = user;
        this.challenge = challenge;
        this.score = score;
    }

    public Long getAttemptId() { return attemptId; }
    public Users getUser() { return user; }
    public Challenge getChallenge() { return challenge; }
    public Integer getScore() { return score; }
    public LocalDateTime getAttemptedAt() { return attemptedAt; }

    public void setUser(Users user) { this.user = user; }
    public void setChallenge(Challenge challenge) { this.challenge = challenge; }
    public void setScore(Integer score) { this.score = score; }
    public void setAttemptedAt(LocalDateTime attemptedAt) { this.attemptedAt = attemptedAt; }

}
