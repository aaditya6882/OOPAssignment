package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import backend.Questions;
import backend.Quiz;

class QuizTest {

    private Quiz quiz;

    @BeforeEach
    void setUp() {
        quiz = new Quiz("BEGINNER");

        quiz.questions = new ArrayList<>();
        quiz.questions.add(new Questions(1, "Q1", "A", "B", "C", "D", "A"));
        quiz.questions.add(new Questions(2, "Q2", "A", "B", "C", "D", "B"));
    }

    @Test
    void testAnswerCurrentQuestionCorrect() {
        quiz.answerCurrentQuestion("A");
        assertEquals(1.0, quiz.getRoundScores()[0], 0.01);
    }

    @Test
    void testAnswerCurrentQuestionWrong() {
        quiz.answerCurrentQuestion("C");
        assertEquals(0.0, quiz.getRoundScores()[0], 0.01);
    }

    @Test
    void testIsFinished() {
        quiz.answerCurrentQuestion("A");
        quiz.answerCurrentQuestion("B");
        assertTrue(quiz.isFinished());
    }

    @Test
    void testGetScoreSummary() {
        quiz.answerCurrentQuestion("A");
        String summary = quiz.getScoreSummary();
        assertTrue(summary.contains("Round 1 Score: 1"));
    }
}
