package com.globalpuzzle.controller;

import com.globalpuzzle.entity.Puzzle;
import com.globalpuzzle.repository.PuzzleRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/puzzles")
public class PuzzleController {
    private final PuzzleRepository puzzles;
    public PuzzleController(PuzzleRepository puzzles){this.puzzles=puzzles;}
    @GetMapping public List<Puzzle> all(@RequestParam(required=false) String category){
        return category==null?puzzles.findByActiveTrueOrderByIdDesc():puzzles.findByCategoryIgnoreCaseAndActiveTrue(category);
    }
    @GetMapping("/{id}") public Puzzle one(@PathVariable Long id){return puzzles.findById(id).orElseThrow();}
}
