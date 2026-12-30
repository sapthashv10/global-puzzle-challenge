package com.globalpuzzle.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="users")
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=50) private String username;
    @Column(nullable=false, unique=true, length=120) private String email;
    @Column(nullable=false) private String passwordHash;
    @Column(nullable=false, length=20) private String role = "USER";
    private int totalPoints;
    private LocalDateTime createdAt = LocalDateTime.now();

    protected AppUser() {}
    public AppUser(String username, String email, String passwordHash) {
        this.username=username; this.email=email; this.passwordHash=passwordHash;
    }
    public Long getId(){return id;} public String getUsername(){return username;}
    public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;}
    public String getRole(){return role;} public int getTotalPoints(){return totalPoints;}
    public void addPoints(int points){this.totalPoints += Math.max(0, points);}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
