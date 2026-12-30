package com.globalpuzzle.entity;

import jakarta.persistence.*;

@Entity @Table(name="achievements")
public class Achievement {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true) private String code;
    @Column(nullable=false) private String name;
    private String description;
    private int pointsReward;
    protected Achievement(){}
    public Achievement(String code,String name,String description,int pointsReward){
        this.code=code;this.name=name;this.description=description;this.pointsReward=pointsReward;
    }
    public Long getId(){return id;} public String getCode(){return code;} public String getName(){return name;}
    public String getDescription(){return description;} public int getPointsReward(){return pointsReward;}
}
