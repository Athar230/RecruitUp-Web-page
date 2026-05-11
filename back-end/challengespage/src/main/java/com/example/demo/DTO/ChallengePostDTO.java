package com.example.demo.DTO;

import java.util.List;

import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Models.ChallengeType;
import com.example.demo.Models.Difficulty;
import com.example.demo.Models.Users;

public class ChallengePostDTO {

	String companyName;
	String challengeName;
    String site;
	Difficulty difficulty;
	ChallengeType challengeType;
	Users author = null;
	List<ChallengeFinisher> challengeFinishers = null;
		
	public ChallengePostDTO(String companyName, String challengeName, String site, Difficulty difficulty, ChallengeType challengeType, Users author) {

		super();
        this.companyName = companyName;
        this.challengeName = challengeName;
        this.site = site;
        this.difficulty = difficulty;
        this.challengeType = challengeType;
        this.author = author;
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

    public List<ChallengeFinisher> getChallengeFinishers() {
        return challengeFinishers;
    }
}
