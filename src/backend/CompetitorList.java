package backend;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import Database.SelectDB;

/**
 * This is my Competitor List Class which manages the list of competitors
 * <p>
 * This class is responsible for loading competitor data from the
 * database,storing it, and providing methods for finding the top performer,
 * searching by ID, calculating scorefrequencies and getting total number of
 * competitors.
 * </p>
 * 
 * @author Aaditya Acharya
 * @version 1.0
 */
public class CompetitorList {
	/**
	 * Private ArrayList that stores all competitors.
	 */
	private ArrayList<Competitor> competitorList;

	/**
	 * method that creates new empty competitorList.
	 */
	public CompetitorList() {
		competitorList = new ArrayList<Competitor>();
	}

	/**
	 * Method that loads all competitors from the database and stores them in
	 * competitor list.
	 */
	public void loadAllCompetitors() {
		SelectDB select = new SelectDB();
		competitorList = select.selectDB();
	}

	/**
	 * Method that returns the list of all competitors.
	 * 
	 * @return list of all competitors
	 */
	public ArrayList<Competitor> getCompetitorList() {
		return competitorList;
	}

	/**
	 * Method that finds and returns the top performing competitor.
	 * 
	 * @return top performing competitor
	 */
	public Competitor getTopPerformer() {
		Competitor best = competitorList.get(0);
		for (Competitor c : competitorList) {
			if (c.getOverallScore() > best.getOverallScore()) {
				best = c;
			}
		}
		return best;
	}

	/**
	 * Method that searchs for a competitor by their ID.
	 * 
	 * @param id the ID of the competitor to search for
	 * @return matching competitor if found otherwise null
	 */
	public Competitor findCompetitorById(int id) {
		for (Competitor c : competitorList) {
			if (c.getCompetitiorId() == id) {
				return c;
			}
		}
		return null;
	}

	/**
	 * Method that calculates the frequency of all scores.
	 * 
	 * @return array containing frequency of all scores
	 */
	public int[] getScoreFrequencies() {
		int[] freq = new int[6];
		for (Competitor c : competitorList) {
			for (double s : c.getScore()) {
				freq[(int) s]++;
			}
		}
		return freq;
	}

	/**
	 * Method that returns the total number of competitors.
	 * 
	 * @return total competitor count
	 */
	public int getTotalCompetitors() {
		return competitorList.size();
	}
}
