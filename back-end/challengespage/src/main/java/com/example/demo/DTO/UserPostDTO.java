package com.example.demo.DTO;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Models.UserType;

public class UserPostDTO {

	String displayName;
	String email;
	String password;
	UserType userType;
	String bibliography;
	String firstName;
	String lastName;
    String degree;
    Integer gradYear;
	String nationality;
	List<String> skills;
	String dateOfBirth;
	List<ChallengeFinisher> challengesFinished = null;
    List<Challenge> challenges = null;
		
	public UserPostDTO(String displayName, String email, String password, String bibliography, Boolean jobseeker, Boolean recruiter, String firstName, String lastName, String degree, Integer gradYear, String nationality, ArrayList<String> skills, String dateOfBirth) {
		super();
		this.displayName = displayName;
		this.email = email;
		this.password = password;
		this.bibliography = bibliography;
        this.firstName = firstName;
        this.lastName = lastName;
        this.degree = degree;
        this.gradYear = gradYear;
        this.nationality = nationality;
        this.skills = skills;
        this.dateOfBirth = dateOfBirth;
        this.userType = convertType(jobseeker, recruiter);
	}
	
	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String name) {
		this.displayName = name;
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

    public String getfirstName() {
        return firstName;
    }

    public void setfirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getlastName() {
        return lastName;
    }

    public void setlastName(String lastName) {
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

	public List<ChallengeFinisher> getChallengeFinishes() {
        return challengesFinished;
    }

    public UserType convertType(Boolean jobseeker, Boolean recruiter) {
		if(jobseeker==false && recruiter==false)
			return UserType.NONE;
		
		if(jobseeker==true && recruiter==false)
			return UserType.JOBSEEKER;
		
		return UserType.RECRUITER;
	}
}
