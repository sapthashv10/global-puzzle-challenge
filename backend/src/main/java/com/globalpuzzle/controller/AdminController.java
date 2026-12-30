package com.globalpuzzle.controller;

import com.globalpuzzle.entity.Puzzle;
import com.globalpuzzle.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/admin")
public class AdminController {
    private final UserRepository users; private final PuzzleRepository puzzles; private final GameSessionRepository sessions;
    public AdminController(UserRepository u,PuzzleRepository p,GameSessionRepository s){users=u;puzzles=p;sessions=s;}
    public record PuzzleRequest(@NotBlank String title,@NotBlank String category,@NotBlank String difficulty,
        @NotBlank String prompt,@NotBlank String answer,@Min(1) int basePoints){}
    @GetMapping("/stats")
    public Map<String,Object> stats(){return Map.of("users",users.count(),"puzzles",puzzles.count(),"gameSessions",sessions.count());}
    @PostMapping("/puzzles")
    public Puzzle create(@Valid @RequestBody PuzzleRequest r){
        return puzzles.save(new Puzzle(r.title(),r.category(),r.difficulty(),r.prompt(),r.answer(),r.basePoints()));
    }
    @DeleteMapping("/puzzles/{id}") public Map<String,String> delete(@PathVariable Long id){
        puzzles.deleteById(id);return Map.of("message","Puzzle deleted");
    }
}
