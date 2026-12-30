package com.globalpuzzle.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name="daily_challenges")
public class DailyChallenge {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Puzzle puzzle;
    @Column(nullable=false, unique=true) private LocalDate challengeDate;
    private int bonusPoints=50;
    protected DailyChallenge(){}
    public DailyChallenge(Puzzle puzzle,LocalDate date,int bonus){this.puzzle=puzzle;this.challengeDate=date;this.bonusPoints=bonus;}
    public Long getId(){return id;} public Puzzle getPuzzle(){return puzzle;}
    public LocalDate getChallengeDate(){return challengeDate;} public int getBonusPoints(){return bonusPoints;}
}
