package com.globalpuzzle.controller;

import com.globalpuzzle.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/leaderboard")
public class LeaderboardController {
    private final UserRepository users;
    public LeaderboardController(UserRepository users){this.users=users;}
    @GetMapping public List<Map<String,Object>> leaderboard(){
        List<Map<String,Object>> rows=new ArrayList<>();
        users.findAll().stream().filter(u->"USER".equals(u.getRole()))
            .sorted(Comparator.comparingInt(com.globalpuzzle.entity.AppUser::getTotalPoints).reversed())
            .limit(50).forEach(u->rows.add(Map.of("username",u.getUsername(),"points",u.getTotalPoints())));
        return rows;
    }
}
