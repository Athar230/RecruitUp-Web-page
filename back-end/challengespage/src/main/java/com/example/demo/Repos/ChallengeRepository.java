package com.example.demo.Repos;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeType;
import com.example.demo.Models.Difficulty;
import com.example.demo.Models.Users;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;



public interface ChallengeRepository extends CrudRepository<Challenge,Long>{

	List<Challenge> findByChallengeName(String challengeName);

	List<Challenge> findByCompanyName(String companyName);

	List<Challenge> findByDifficulty(Difficulty difficulty);

	List<Challenge> findByChallengeType(ChallengeType challengeType);

	Optional<Challenge> findByAuthor(Users auhtor);
}
