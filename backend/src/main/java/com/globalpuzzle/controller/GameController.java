package com.globalpuzzle.controller;

import com.globalpuzzle.entity.*;
import com.globalpuzzle.repository.*;
import com.globalpuzzle.service.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/games")
public class GameController {
    private final PuzzleRepository puzzles; private final UserRepository users;
    private final GameSessionRepository sessions; private final ScoreService scores;
    private final AchievementService achievementService;
    public GameController(PuzzleRepository p,UserRepository u,GameSessionRepository s,ScoreService sc,AchievementService a){
        puzzles=p;users=u;sessions=s;scores=sc;achievementService=a;
    }
    public record SubmitRequest(@NotNull Long puzzleId,@NotBlank String answer,@Min(0) long durationSeconds){}
    @PostMapping("/submit")
    public Map<String,Object> submit(@Valid @RequestBody SubmitRequest req,Authentication auth){
        AppUser user=users.findByUsername(auth.getName()).orElseThrow();
        Puzzle puzzle=puzzles.findById(req.puzzleId()).orElseThrow();
        boolean correct=puzzle.getAnswer().trim().equalsIgnoreCase(req.answer().trim());
        int score=scores.calculate(puzzle.getBasePoints(),correct,req.durationSeconds(),puzzle.getDifficulty());
        sessions.save(new GameSession(user,puzzle,correct,score,req.durationSeconds()));
        user.addPoints(score); users.save(user);
        achievementService.awardIfEligible(user,sessions.countByUserUsername(user.getUsername()));
        return Map.of("correct",correct,"score",score,"totalPoints",user.getTotalPoints(),"message",correct?"Correct answer!":"Not quite. Try another challenge.");
    }
    @GetMapping("/history")
    public List<Map<String,Object>> history(Authentication auth){
        return sessions.findTop20ByUserUsernameOrderByPlayedAtDesc(auth.getName()).stream().map(g ->
            Map.<String,Object>of("id",g.getId(),"puzzle",g.getPuzzle().getTitle(),"correct",g.isCorrect(),
                "score",g.getScore(),"playedAt",g.getPlayedAt())).toList();
    }
}
