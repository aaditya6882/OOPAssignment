package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import backend.CompetitionLevel;
import backend.Competitor;
import backend.Name;

import java.util.*;

class CompetitorTest {

    private Competitor competitor;
    private Name name;

    @BeforeEach
    void setUp() {
        name = new Name("John", "Doe");
        competitor = new Competitor(1, name, CompetitionLevel.BEGINNER, "USA", new int[]{3, 4, 5, 2, 4});
    }

    @Test
    void testGetOverallScore() {
        assertEquals(3.6, competitor.getOverallScore(), 0.01);
    }

    @Test
    void testSetScoreValid() {
        int[] newScores = {5, 5, 5, 5, 5};
        competitor.setScore(newScores);
        assertArrayEquals(newScores, competitor.getScore());
    }


    @Test
    void testGetFullDetails() {
        String details = competitor.getFullDetails();
        assertTrue(details.contains("John Doe"));
        assertTrue(details.contains("overall score"));
    }

    @Test
    void testGetShortDetails() {
        String shortDetails = competitor.getShortDetails();
        assertTrue(shortDetails.contains("CN 1"));
        assertTrue(shortDetails.contains("overall score"));
    }
}