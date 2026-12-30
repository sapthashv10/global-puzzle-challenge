package com.globalpuzzle.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="user_achievements", uniqueConstraints=@UniqueConstraint(columnNames={"user_id","achievement_id"}))
public class UserAchievement {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private AppUser user;
    @ManyToOne(optional=false) private Achievement achievement;
    private LocalDateTime earnedAt=LocalDateTime.now();
    protected UserAchievement(){}
    public UserAchievement(AppUser user,Achievement achievement){this.user=user;this.achievement=achievement;}
    public Long getId(){return id;} public Achievement getAchievement(){return achievement;} public LocalDateTime getEarnedAt(){return earnedAt;}
}
