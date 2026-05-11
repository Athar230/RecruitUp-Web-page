package com.example.demo.Models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "challenges")
public class Challenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Company name is gotten from "User", if it was recruiter-created
    @Column(nullable = false, unique = true)
    private String companyName;

    @Column(nullable = false, unique = true)
    private String challengeName;

    @Column(nullable = false)
    private String site;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ChallengeType challengeType;

    // Many-to-one relationship with "User"
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author")
    @JsonBackReference("user-author")
    private Users author;

    // One-to-many relationship with "Challenge Finisher"
    @OneToMany(mappedBy = "challenge", cascade = CascadeType.ALL)
    @JsonManagedReference("challenge-finished")
    private List<ChallengeFinisher> challengeFinishers;

    public Challenge() {
			super();
			// Auto-generated constructor stub
	}

    // Initialisation of a challenge
    public Challenge(String companyName, String challengeName, String site, Difficulty difficulty, ChallengeType challengeType, Users author) {
        super();
        this.companyName = companyName;
        this.challengeName = challengeName;
        this.site = site;
        this.difficulty = difficulty;
        this.challengeType = challengeType;
        this.author = author;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getChallengeName() {
        return challengeName;
    }

    public void setChallengeName(String challengeName) {
        this.challengeName = challengeName;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public ChallengeType getChallengeType() {
        return challengeType;
    }

    public void setChallengeType(ChallengeType challengeType) {
        this.challengeType = challengeType;
    }

    public Users getAuthor() {
        return author;
    }

    public void setAuthor(Users author) {
        this.author = author;
    }

    public List<ChallengeFinisher> getChallengeFinishers() {
        return challengeFinishers;
    }

    public void setChallengeFinishers(List<ChallengeFinisher> challengeFinishers) {

        if (challengeFinishers == null || challengeFinishers.isEmpty()) {

            return;
        }

        if (this.challengeFinishers == null || this.challengeFinishers.isEmpty()) {

            this.challengeFinishers = challengeFinishers;
            return;
        } 

        this.challengeFinishers.addAll(challengeFinishers);
    }

    // Text query
    @Override
    public String toString() {
        return "Challenge [id=" + id + ", comapny name=" + companyName + ", challenge name=" + challengeName + ", site=" + site + ", difficulty=" + difficulty.toString()
                + ", challenge type=" + challengeType.toString() + ", author=" + author.getId() + ", challenge finishers=" + challengeFinishers.toString() +  "]";
    }
}
