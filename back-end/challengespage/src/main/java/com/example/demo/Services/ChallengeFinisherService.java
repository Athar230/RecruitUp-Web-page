package com.example.demo.Services;

import com.example.demo.Controllers.AttemptController;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Models.Users;
import com.example.demo.Repos.ChallengeFinisherRepository;

@Service
public class ChallengeFinisherService {
	
	private final AttemptController attemptController;
    @Autowired
    ChallengeFinisherRepository challengeFinisherRepository;
	
	public ChallengeFinisherService(AttemptController attemptController) {
		super();
        this.attemptController = attemptController;
	}
	
	public List<ChallengeFinisher> getChallengeFinishers() {
		return (List<ChallengeFinisher>) challengeFinisherRepository.findAll();
	}

	public ChallengeFinisher addChallengeFinisher(ChallengeFinisher newChallengeFinisher) {

		// Find a user's latest finish
		Optional<ChallengeFinisher> lastFinish = challengeFinisherRepository.findFirstByJobseekerOrderByCompletedDateDesc(newChallengeFinisher.getJobseeker());

		// If such an attempt exists, whether 10 seconds have elapsed.
		if (lastFinish.isPresent()) {
            Instant lastTime = lastFinish.get().getComepletedDate();
            Instant now = Instant.now();
            long timePassed = Duration.between(lastTime, now).toSeconds();

            if (timePassed < 10) {
                long timeLeft = 10 - timePassed;
                throw new RuntimeException("Please wait " + timeLeft + " more seconds.");
            }
        }

		// If it has been 10 seconds, then another finish can be recorded.
		return challengeFinisherRepository.save(newChallengeFinisher);
	}

	// Locating a specific challenge finisher
	public List<ChallengeFinisher> findByCompletedDate(Instant completedDate) {
		return challengeFinisherRepository.findByCompletedDate(completedDate);
	}

	public List<ChallengeFinisher> findByJobseeker(Users jobseeker) {
		return challengeFinisherRepository.findByJobseeker(jobseeker);
	}

	public List<ChallengeFinisher> findByChallenge(Challenge challenge) {
		return challengeFinisherRepository.findByChallenge(challenge);
	}

	public Optional<ChallengeFinisher> findByID(Long id) {
		 return challengeFinisherRepository.findById(id);
	}

	public void deleteChallengeFinisher(Long id) {
		ChallengeFinisher challengeFinisher = challengeFinisherRepository.findById(id)
				  .orElseThrow(() -> new ResourceNotFoundException("ChallengeFinisher", "id", id));
		challengeFinisherRepository.delete(challengeFinisher);
	}
}
