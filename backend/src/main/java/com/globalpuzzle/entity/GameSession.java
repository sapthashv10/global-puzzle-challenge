package com.globalpuzzle.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="game_sessions")
public class GameSession {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private AppUser user;
    @ManyToOne(optional=false) private Puzzle puzzle;
    private boolean correct;
    private int score;
    private long durationSeconds;
    private LocalDateTime playedAt=LocalDateTime.now();
    protected GameSession(){}
    public GameSession(AppUser user,Puzzle puzzle,boolean correct,int score,long durationSeconds){
        this.user=user;this.puzzle=puzzle;this.correct=correct;this.score=score;this.durationSeconds=durationSeconds;
    }
    public Long getId(){return id;} public AppUser getUser(){return user;} public Puzzle getPuzzle(){return puzzle;}
    public boolean isCorrect(){return correct;} public int getScore(){return score;}
    public long getDurationSeconds(){return durationSeconds;} public LocalDateTime getPlayedAt(){return playedAt;}
}
