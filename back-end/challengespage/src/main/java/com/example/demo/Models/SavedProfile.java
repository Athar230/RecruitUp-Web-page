package com.example.demo.Models;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Entity
@Table(name = "saved_profiles")
@EntityListeners(AuditingEntityListener.class)
public class SavedProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The recruiter who saved the profile
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id", nullable = false)
    private Users recruiter;

    // The jobseeker whose profile was saved
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jobseeker_id", nullable = false)
    private Users jobseeker;

    @CreatedDate
    @Column(name = "saved_at", updatable = false)
    private LocalDateTime savedAt;

    // Default constructor
    public SavedProfile() {}

    // Constructor
    public SavedProfile(Users recruiter, Users jobseeker) {
        this.recruiter = recruiter;
        this.jobseeker = jobseeker;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Users getRecruiter() {
        return recruiter;
    }

    public void setRecruiter(Users recruiter) {
        this.recruiter = recruiter;
    }

    public Users getJobseeker() {
        return jobseeker;
    }

    public void setJobseeker(Users jobseeker) {
        this.jobseeker = jobseeker;
    }

    public LocalDateTime getSavedAt() {
        return savedAt;
    }
}