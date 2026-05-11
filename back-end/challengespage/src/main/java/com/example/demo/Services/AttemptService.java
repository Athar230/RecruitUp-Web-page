package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.AttemptCreateDto;
import com.example.demo.DTO.AttemptUpdateDto;
import com.example.demo.Exceptions.ResourceNotFoundException;
import com.example.demo.Models.Attempt;
import com.example.demo.Models.Challenge;
import com.example.demo.Models.Users;
import com.example.demo.Repos.AttemptRepository;
import com.example.demo.Repos.ChallengeRepository;
import com.example.demo.Repos.UserRepository;

@Service
public class AttemptService {
     private final AttemptRepository attemptRepository;
    private final UserRepository userRepository;
    private final ChallengeRepository challengeRepository;

    public AttemptService(AttemptRepository attemptRepository,
                          UserRepository userRepository,
                          ChallengeRepository challengeRepository) {
        this.attemptRepository = attemptRepository;
        this.userRepository = userRepository;
        this.challengeRepository = challengeRepository;
    }

    public Attempt createAttempt(AttemptCreateDto dto) {
        if (dto.getScore() == null || dto.getScore() < 0 || dto.getScore() > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }

        Users user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", dto.getUserId()));

        Challenge challenge = challengeRepository.findById(dto.getChallengeId())
                .orElseThrow(() -> new ResourceNotFoundException("Challenge", "id", dto.getChallengeId()));

        Attempt attempt = new Attempt(user, challenge, dto.getScore());
        return attemptRepository.save(attempt);
    }

    public Attempt updateAttempt(Long attemptId, AttemptUpdateDto dto) {
        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt", "id", attemptId));

        if (dto.getScore() == null || dto.getScore() < 0 || dto.getScore() > 100) {
            throw new IllegalArgumentException("Score must be between 0 and 100.");
        }

        attempt.setScore(dto.getScore());
        return attemptRepository.save(attempt);
    }

    public void deleteAttempt(Long attemptId) {
        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new ResourceNotFoundException("Attempt", "id", attemptId));

        attemptRepository.delete(attempt);
    }

}
