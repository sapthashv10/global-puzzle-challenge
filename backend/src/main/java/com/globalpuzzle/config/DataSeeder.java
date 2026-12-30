package com.globalpuzzle.config;

import com.globalpuzzle.entity.*;
import com.globalpuzzle.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDate;

@Configuration
public class DataSeeder {
    @Bean CommandLineRunner seed(PuzzleRepository puzzles,UserRepository users,AchievementRepository achievements,
        DailyChallengeRepository daily,PasswordEncoder encoder,Environment env) {
        return args -> {
            if (puzzles.count()==0) {
                Puzzle p1=puzzles.save(new Puzzle("Quick Maths","NUMBER","EASY","What is 18 + 24?","42",100));
                puzzles.save(new Puzzle("Word Scramble","WORD","EASY","Unscramble: H T C A M","MATCH",100));
                puzzles.save(new Puzzle("Number Pattern","LOGIC","MEDIUM","Complete the sequence: 2, 4, 8, 16, ?","32",150));
                puzzles.save(new Puzzle("Logic Check","LOGIC","HARD","I am an odd number. Remove one letter and I become even. What number am I?","SEVEN",200));
                puzzles.save(new Puzzle("Sudoku Starter","SUDOKU","EASY","Mini Sudoku concept: Which digit is missing from 1, 2, 4?","3",100));
                if (daily.count()==0) daily.save(new DailyChallenge(p1,LocalDate.now(),50));
            }
            if (achievements.count()==0) achievements.save(new Achievement("FIRST_SOLVE","First Steps","Complete your first puzzle.",25));
            if (env.acceptsProfiles(org.springframework.core.env.Profiles.of("dev")) && !users.existsByUsername("admin")) {
                AppUser admin=new AppUser("admin","admin@puzzle.local",encoder.encode("Admin@123"));
                var field=AppUser.class.getDeclaredField("role");field.setAccessible(true);field.set(admin,"ADMIN");
                users.save(admin);
            }
        };
    }
}
