package com.globalpuzzle.repository;
import com.globalpuzzle.entity.Puzzle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PuzzleRepository extends JpaRepository<Puzzle,Long> {
    List<Puzzle> findByActiveTrueOrderByIdDesc();
    List<Puzzle> findByCategoryIgnoreCaseAndActiveTrue(String category);
}
