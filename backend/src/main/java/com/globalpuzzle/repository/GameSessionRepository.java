package com.globalpuzzle.repository;
import com.globalpuzzle.entity.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface GameSessionRepository extends JpaRepository<GameSession,Long> {
    List<GameSession> findTop20ByUserUsernameOrderByPlayedAtDesc(String username);
    long countByUserUsername(String username);
    @Query("select coalesce(sum(g.score),0) from GameSession g where g.user.username=:username")
    long totalScore(String username);
}
