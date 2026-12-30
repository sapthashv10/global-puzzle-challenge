package com.globalpuzzle.controller;

import com.globalpuzzle.entity.*;
import com.globalpuzzle.repository.*;
import com.globalpuzzle.service.ScoreService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.Map;

@RestController @RequestMapping("/api/daily-challenges")
public class DailyChallengeController {
    private final DailyChallengeRepository daily; private final UserRepository users;
    private final DailyAttemptRepository attempts; private final ScoreService scores;
    public DailyChallengeController(DailyChallengeRepository d,UserRepository u,DailyAttemptRepository a,ScoreService s){daily=d;users=u;attempts=a;scores=s;}
    @GetMapping("/today")
    public Map<String,Object> today(){
        DailyChallenge d=daily.findByChallengeDate(LocalDate.now()).orElseThrow();
        Puzzle p=d.getPuzzle();
        return Map.of("id",d.getId(),"date",d.getChallengeDate(),"title",p.getTitle(),"category",p.getCategory(),
            "difficulty",p.getDifficulty(),"prompt",p.getPrompt(),"bonusPoints",d.getBonusPoints());
    }
    public record AttemptRequest(@NotBlank String answer){}
    @PostMapping("/{id}/attempts")
    public Map<String,Object> attempt(@PathVariable Long id,@Valid @RequestBody AttemptRequest req,Authentication auth){
        DailyChallenge d=daily.findById(id).orElseThrow();
        AppUser u=users.findByUsername(auth.getName()).orElseThrow();
        if(attempts.existsByUserUsernameAndChallengeId(auth.getName(),id)) return Map.of("message","Daily challenge already attempted","score",0);
        boolean correct=d.getPuzzle().getAnswer().equalsIgnoreCase(req.answer().trim());
        int score=correct?d.getBonusPoints()+scores.calculate(d.getPuzzle().getBasePoints(),true,60,d.getPuzzle().getDifficulty()):0;
        attempts.save(new DailyChallengeAttempt(u,d,correct,score));u.addPoints(score);users.save(u);
        return Map.of("correct",correct,"score",score);
    }
}
