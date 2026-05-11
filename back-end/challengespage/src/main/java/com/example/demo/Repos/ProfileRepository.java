package com.example.demo.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Models.Profile;
import com.example.demo.Models.Users;
import java.util.List;
import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

    // Find profile by user
    Optional<Profile> findByUser(Users user);

    // Find profile by university
    List<Profile> findByUniversity(String university);

    // Find profile by degree
    List<Profile> findByDegree(String degree);

    // Find profile by classification e.g. "First Class", "2:1","University"
    List<Profile> findByClassification(String classification);

    // Find profiles by degree AND classification
    // e.g. all Computer Science students with First Class
    List<Profile> findByDegreeAndClassification(String degree, String classification);

    // Get top profiles ordered by leaderboard rank
    List<Profile> findAllByOrderByLeaderboardRankAsc();
}