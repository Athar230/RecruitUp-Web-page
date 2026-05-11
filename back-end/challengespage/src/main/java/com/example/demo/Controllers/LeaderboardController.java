package com.example.demo.Controllers;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.LeaderboardRowDto;
import com.example.demo.Services.LeaderboardService;
import com.example.demo.security.AuthenticatedUser;

import org.springframework.security.core.annotation.AuthenticationPrincipal;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {
private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    @GetMapping
public List<LeaderboardRowDto> leaderboardAll(
        @AuthenticationPrincipal AuthenticatedUser viewer,
        @RequestParam(required = false) Integer minScore
) {
    return leaderboardService.bestScoresForAllUsers(viewer, minScore);
}

    // Example: /api/leaderboard/challenge/1?minScore=70
    @GetMapping("/challengeL/{challengeId}")
    public List<LeaderboardRowDto> leaderboardForChallenge(
            @AuthenticationPrincipal AuthenticatedUser viewer,
            @PathVariable Long challengeId,
            @RequestParam(required = false) Integer minScore
    ) {
        return leaderboardService.bestScoresForChallenge(viewer, challengeId, minScore);
    }
}
