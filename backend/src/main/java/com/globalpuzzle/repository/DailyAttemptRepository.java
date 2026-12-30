package com.globalpuzzle.repository;
import com.globalpuzzle.entity.DailyChallengeAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DailyAttemptRepository extends JpaRepository<DailyChallengeAttempt,Long> {
    boolean existsByUserUsernameAndChallengeId(String username,Long challengeId);
}
