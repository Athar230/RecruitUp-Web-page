package com.example.demo.Models;

import java.time.Instant;
import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "challenge_finisher")
public class ChallengeFinisher {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @CreationTimestamp
    @Column(name = "completedDate", nullable = false, updatable = false)
    private Instant completedDate;
    
    @Column(name = "challengeName", nullable = false)
    private String challengeName;

    // Many-to-one relationship with "User"
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jobseeker_id", nullable = false)
    @JsonBackReference("user-finished")
    private Users jobseeker;

    // Many-to-one relationship with "Challenge"
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_id", nullable = false)
    @JsonBackReference("challenge-finished")
    private Challenge challenge;
    
    public ChallengeFinisher() {
        super();

    }

    public ChallengeFinisher(String challengeName, Users jobseeker, Challenge challenge) {
        
        this.challengeName = challengeName;
        this.jobseeker = jobseeker;
        this.challenge = challenge;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Instant getComepletedDate() { return completedDate; }
    
    public Users getJobseeker() { return jobseeker; }
    public void setJobseeker(Users jobseeker) { this.jobseeker = jobseeker; }

    public Challenge getChallenge() { return challenge; }
    public void setChallenge(Challenge challenge) { this.challenge = challenge; }
}
