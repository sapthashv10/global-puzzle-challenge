package com.globalpuzzle.service;

import org.springframework.stereotype.Service;

@Service
public class ScoreService {
    public int calculate(int basePoints, boolean correct, long durationSeconds, String difficulty) {
        if (!correct) return 0;
        double multiplier = switch (difficulty.toUpperCase()) {
            case "MEDIUM" -> 1.5;
            case "HARD" -> 2.0;
            default -> 1.0;
        };
        double speedBonus = Math.max(0, 30 - Math.max(0, durationSeconds) / 10.0);
        return (int)Math.round(basePoints * multiplier + speedBonus);
    }
}
