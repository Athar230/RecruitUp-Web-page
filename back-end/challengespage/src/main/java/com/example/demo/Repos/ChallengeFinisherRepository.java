package com.example.demo.Repos;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.Models.Challenge;
import com.example.demo.Models.ChallengeFinisher;
import com.example.demo.Models.Users;

public interface ChallengeFinisherRepository extends CrudRepository<ChallengeFinisher,Long>{

	List<ChallengeFinisher> findByCompletedDate(Instant completedDate);

	List<ChallengeFinisher> findByChallengeName(String challengeName);

	List<ChallengeFinisher> findByJobseeker(Users jobseeker);

	List<ChallengeFinisher> findByChallenge(Challenge challenge);

	// Latest finish of a challenge from a jobseeker.
	Optional<ChallengeFinisher> findFirstByJobseekerOrderByCompletedDateDesc(Users jobseeker);
}
