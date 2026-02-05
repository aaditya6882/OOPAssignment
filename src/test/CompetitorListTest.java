package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import backend.CompetitionLevel;
import backend.Competitor;
import backend.CompetitorList;
import backend.Name;

class CompetitorListTest {

    private CompetitorList list;
    private Competitor c1, c2;

    @BeforeEach
    void setUp() {
        list = new CompetitorList();
        c1 = new Competitor(1, new Name("John", "Doe"), CompetitionLevel.BEGINNER, "USA", new int[]{5, 5, 5, 5, 5});
        c2 = new Competitor(2, new Name("Jane", "Doe"), CompetitionLevel.ADVANCED, "UK", new int[]{3, 3, 3, 3, 3});
        list.getCompetitorList().add(c1);
        list.getCompetitorList().add(c2);
    }

    @Test
    void testGetTopPerformer() {
        assertEquals(c1, list.getTopPerformer());
    }

    @Test
    void testFindCompetitorById() {
        assertEquals(c2, list.findCompetitorById(2));
        assertNull(list.findCompetitorById(999));
    }

    @Test
    void testGetScoreFrequencies() {
        int[] freq = list.getScoreFrequencies();
        assertEquals(5, freq[3]); 
        assertEquals(5, freq[5]); 
    }

    @Test
    void testTotalCompetitors() {
        assertEquals(2, list.getTotalCompetitors());
    }
}
