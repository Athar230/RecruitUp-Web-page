package com.example.demo.Services;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.LeaderboardRowDto;
import com.example.demo.Models.Attempt;
import com.example.demo.Repos.AttemptRepository;
import com.example.demo.security.AuthenticatedUser;

@Service
public class LeaderboardService {
    private final AttemptRepository attemptRepository;

    public LeaderboardService(AttemptRepository attemptRepository) {
        this.attemptRepository = attemptRepository;
    }

    public List<LeaderboardRowDto> bestScoresForChallenge(AuthenticatedUser viewer, Long challengeId, Integer minScore) {
        return toLeaderboardRows(
                viewer,
                attemptRepository.findLeaderboardAttemptsByChallengeId(challengeId),
                minScore);
    }

    public List<LeaderboardRowDto> bestScoresForAllUsers(AuthenticatedUser viewer, Integer minScore) {
        return toLeaderboardRows(viewer, attemptRepository.findLeaderboardAttempts(), minScore);
    }

    private List<LeaderboardRowDto> toLeaderboardRows(AuthenticatedUser viewer, List<Attempt> attempts, Integer minScore) {
        int minimumScore = minScore == null ? 0 : minScore;
        Map<Long, LeaderboardRowDto> bestRowsByUser = new LinkedHashMap<>();

        for (Attempt attempt : attempts) {
            if (attempt.getScore() == null || attempt.getScore() < minimumScore) {
                continue;
            }

            Long userId = attempt.getUser().getId();
            bestRowsByUser.putIfAbsent(userId, LeaderboardRowDto.fromAttempt(attempt, viewer));
        }

        return new ArrayList<>(bestRowsByUser.values());
    }
}
