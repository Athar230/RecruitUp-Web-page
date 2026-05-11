package com.example.demo.Models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class Users {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;

    @Column(nullable = false, unique = true)
    private String displayName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
	@Column(nullable = false)
	UserType userType;

    // Only enter a value if jobseeker

    private String bibliography;

    private String firstName;

    private String lastName;

    private String degree;
    
    private Integer gradYear;

    private String nationality;

    private List<String> skills;

    private String dateOfBirth;

    // One-to-many relationship with "Challenge Finisher" (for when jobseekers finish a challenge)
    @OneToMany(mappedBy = "jobseeker", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-finished")
    private List<ChallengeFinisher> challengesFinished;

    // One-to-many relationships with "challenges" (for when recuriters create challenges)
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    @JsonManagedReference("user-author")
    private List<Challenge> challenges;

    public Users() {
			super();
			// Auto-generated constructor stub
	}

    // Initialisation of a user
    public Users(String displayName, String email, String password, String bibliography, UserType userType, String firstName, String lastName, String degree, Integer gradYear, String nationality, ArrayList<String> skills, String dateOfBirth) {
        super();
        this.displayName = displayName;
        this.email = email;
        this.password = password;
        this.userType = userType;
        this.bibliography = bibliography;
        this.firstName = firstName;
        this.lastName = lastName;
        this.degree = degree;
        this.gradYear = gradYear;
        this.skills = skills;
        this.dateOfBirth = dateOfBirth;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserType getUserType() {
		return userType;
	}
    public void setUserType(UserType userType) {
		this.userType = userType;
	}

    public String getBibliography() {
        return bibliography;
    }

    public void setBibliography(String bibliography) {
        this.bibliography = bibliography;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDegree() { 

        return degree; 
    }

    public void setDegree(String degree) { 

        this.degree = degree; 
    }

    public Integer getGradYear() { 
        
        return gradYear; 
    }

    public void setGradYear(Integer gradYear) { 
        
        this.gradYear = gradYear; 
    }

    public String getnationality() {
        return nationality;
    }

    public void setnationality(String nationality) {
        this.nationality = nationality;
    }

    public List<String> getskills() {
        return skills;
    }

    public void setskills(ArrayList<String> skills) {
        this.skills = skills;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public List<ChallengeFinisher> getChallengesFinished() {
        return challengesFinished;
    }

    public boolean isRecruiter() {
        
        return (userType == UserType.RECRUITER);
    }

    // Text query
    @Override
    public String toString() {
        return "User [id=" + id + ", display name=" + displayName + ", email=" + email + ", password=" + password + ", userType="
				+ userType + ", bibliography=" + bibliography + ", first name=" + firstName + ", last name=" + lastName
                + ", degree=" + degree + ", gradyear=" + gradYear.toString() + ", nationality=" + nationality + ", skills=" + skills.toString() + ", date of birth=" + dateOfBirth
                + ", challenges finished=" + challengesFinished.toString() + "]";
    }
}
