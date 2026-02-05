package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import backend.Questions;

class QuestionsTest {

    private Questions q;

    @BeforeEach
    void setUp() {
        q = new Questions(1, "What is 2+2?", "1", "2", "3", "4", "4");
    }

    @Test
    void testGetQuestionAndAnswer() {
        assertEquals("What is 2+2?", q.getQuestion());
        assertEquals("4", q.getAnswer());
    }

    @Test
    void testGetOptions() {
        assertEquals("1", q.getA());
        assertEquals("2", q.getB());
        assertEquals("3", q.getC());
        assertEquals("4", q.getD());
    }
}