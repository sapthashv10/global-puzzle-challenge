package com.globalpuzzle.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="daily_challenge_attempts")
public class DailyChallengeAttempt {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private AppUser user;
    @ManyToOne(optional=false) private DailyChallenge challenge;
    private boolean correct;
    private int score;
    private LocalDateTime attemptedAt=LocalDateTime.now();
    protected DailyChallengeAttempt(){}
    public DailyChallengeAttempt(AppUser user,DailyChallenge challenge,boolean correct,int score){
        this.user=user;this.challenge=challenge;this.correct=correct;this.score=score;
    }
    public Long getId(){return id;} public boolean isCorrect(){return correct;} public int getScore(){return score;}
}
