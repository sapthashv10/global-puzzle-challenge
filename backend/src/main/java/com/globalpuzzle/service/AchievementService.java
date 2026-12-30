package com.globalpuzzle.service;

import com.globalpuzzle.entity.*;
import com.globalpuzzle.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AchievementService {
    private final AchievementRepository achievements;
    private final UserAchievementRepository userAchievements;
    public AchievementService(AchievementRepository a,UserAchievementRepository ua){this.achievements=a;this.userAchievements=ua;}

    @Transactional
    public void awardIfEligible(AppUser user,long completedGames) {
        String code = completedGames >= 1 ? "FIRST_SOLVE" : null;
        if (code == null) return;
        achievements.findByCode(code).ifPresent(a -> {
            if (!userAchievements.existsByUserIdAndAchievementId(user.getId(),a.getId())) {
                userAchievements.save(new UserAchievement(user,a));
            }
        });
    }
}
