package com.example.demo.DTO;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.Users;

public class ChallengeFinisherDTO {

	String challengeName;
    Users jobseeker;
	Challenge challenge;
		
	public ChallengeFinisherDTO(String challengeName, Users jobseeker, Challenge challenge) {

		super();
        this.challengeName = challengeName;
        this.jobseeker = jobseeker;
        this.challenge = challenge;
	}

    public String getChallengeName() {
        return challengeName;
    }

    public void setChallengeName(String challengeName) {
        this.challengeName = challengeName;
    }

    public Users getjobseeker() {
        return jobseeker;
    }

    public void setjobseeker(Users jobseeker) {
        this.jobseeker = jobseeker;
    }

    public Challenge getChallenge() {
        return challenge;
    }

    public void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }
}
