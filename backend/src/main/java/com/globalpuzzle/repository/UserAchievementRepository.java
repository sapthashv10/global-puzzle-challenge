package com.globalpuzzle.repository;
import com.globalpuzzle.entity.UserAchievement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface UserAchievementRepository extends JpaRepository<UserAchievement,Long> {
    boolean existsByUserIdAndAchievementId(Long userId,Long achievementId);
    List<UserAchievement> findByUserUsernameOrderByEarnedAtDesc(String username);
}
