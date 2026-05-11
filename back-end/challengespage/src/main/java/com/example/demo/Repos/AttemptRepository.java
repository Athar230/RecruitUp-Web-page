package com.example.demo.Repos;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.example.demo.Models.Attempt;

public interface AttemptRepository extends CrudRepository<Attempt, Long> {

    @Query("""
        select a
        from Attempt a
        join fetch a.user u
        join fetch a.challenge c
        where c.id = :challengeId
        order by a.score desc, a.attemptedAt asc
    """)
    List<Attempt> findLeaderboardAttemptsByChallengeId(@Param("challengeId") Long challengeId);

    @Query("""
        select a
        from Attempt a
        join fetch a.user u
        join fetch a.challenge c
        order by a.score desc, a.attemptedAt asc
    """)
    List<Attempt> findLeaderboardAttempts();
}

