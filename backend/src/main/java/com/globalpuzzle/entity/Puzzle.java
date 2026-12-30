package com.globalpuzzle.entity;

import jakarta.persistence.*;

@Entity @Table(name="puzzles")
public class Puzzle {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String title;
    @Column(nullable=false, length=30) private String category;
    @Column(nullable=false, length=20) private String difficulty;
    @Column(nullable=false, length=3000) private String prompt;
    @Column(nullable=false, length=1000) private String answer;
    private int basePoints = 100;
    private boolean active = true;

    protected Puzzle() {}
    public Puzzle(String title,String category,String difficulty,String prompt,String answer,int basePoints) {
        this.title=title; this.category=category; this.difficulty=difficulty;
        this.prompt=prompt; this.answer=answer; this.basePoints=basePoints;
    }
    public Long getId(){return id;} public String getTitle(){return title;}
    public String getCategory(){return category;} public String getDifficulty(){return difficulty;}
    public String getPrompt(){return prompt;} public String getAnswer(){return answer;}
    public int getBasePoints(){return basePoints;} public boolean isActive(){return active;}
    public void setTitle(String v){title=v;} public void setCategory(String v){category=v;}
    public void setDifficulty(String v){difficulty=v;} public void setPrompt(String v){prompt=v;}
    public void setAnswer(String v){answer=v;} public void setBasePoints(int v){basePoints=v;}
}
