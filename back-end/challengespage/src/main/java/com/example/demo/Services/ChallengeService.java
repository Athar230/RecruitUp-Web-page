package com.example.demo.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeType;
import com.example.demo.Models.Difficulty;
import com.example.demo.Models.Users;
import com.example.demo.Repos.ChallengeRepository;
import com.example.demo.Exceptions.ResourceNotFoundException;

@Service
public class ChallengeService {
	@Autowired
    ChallengeRepository challengeRepository;
	
	public ChallengeService() {
		super();
	}
	
	public List<Challenge> getChallenge() {
		return (List<Challenge>) challengeRepository.findAll();
	}

	public void addChallenge(Challenge newChallenge) {
		challengeRepository.save(newChallenge);
	}

	// Locating a specific challenge
	public List<Challenge> findByChallengeName(String challengeName) {
		return challengeRepository.findByChallengeName(challengeName);
	}

	public List<Challenge> findByCompanyName(String companyName) {
		return challengeRepository.findByCompanyName(companyName);
	}

	public List<Challenge> findByDifficulty(Difficulty difficulty) {
		return challengeRepository.findByDifficulty(difficulty);
	}

	public List<Challenge> findByChallengeType(ChallengeType challengeType) {
		return challengeRepository.findByChallengeType(challengeType);
	}

	public Optional<Challenge> findByAuthor(Users auhtor) {
		return challengeRepository.findByAuthor(auhtor);
	}

	public Optional<Challenge> findByID(Long id) {
		 return challengeRepository.findById(id);
	}

	public void deleteChallenge(Long id) {
		Challenge challenge = challengeRepository.findById(id)
				  .orElseThrow(() -> new ResourceNotFoundException("Challenge", "id", id));
		challengeRepository.delete(challenge);
	}
}
