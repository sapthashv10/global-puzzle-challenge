package com.globalpuzzle.service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class ScoreServiceTest {
    private final ScoreService service=new ScoreService();
    @Test void incorrectAnswerGetsZero(){assertEquals(0,service.calculate(100,false,20,"EASY"));}
    @Test void hardDifficultyGetsHigherScore(){assertTrue(service.calculate(100,true,20,"HARD")>service.calculate(100,true,20,"EASY"));}
}
