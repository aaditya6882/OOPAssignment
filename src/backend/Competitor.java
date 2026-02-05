package backend;

import java.util.Arrays;

/**
 * This is my Competitor class which represents a single competitor.
 * <p>
 * This class stores competitor information such as competitor ID, name,
 * competition level, country, and scores. It also provides methods to calculate
 * the overall score and return competitor details.
 * </p>
 *
 * @author Aaditya Acharya
 * @version 1.0
 */

public class Competitor {
	/**
	 * Unique ID of the competitor
	 */
	private int competitiorId;
	/**
	 * Name of the competitor
	 */
	private Name name;
	/**
	 * Competition level of the competitor
	 */
	private CompetitionLevel level;
	/**
	 * Country of the competitor
	 */
	private String country;
	/**
	 * Scores given to the competitor
	 */
	private int[] score;

	/**
	 * Constructor that creates a new Competitor object.
	 *
	 * @param competitiorId unique ID of the competitor
	 * @param name          name of the competitor
	 * @param level         competition level
	 * @param country       country of the competitor
	 * @param score         array of scores
	 */

	public Competitor(int competitiorId, Name name, CompetitionLevel level, String country, int[] score) {
		this.competitiorId = competitiorId;
		this.name = name;
		this.level = level;
		this.country = country;
		this.score = score;
	}

	/**
	 * Getter method that Returns the competitor ID.
	 * 
	 * @return competitor ID
	 */
	public int getCompetitiorId() {
		return competitiorId;
	}

	/**
	 * Getter method that returns the competitor name.
	 * 
	 * @return competitor name
	 */
	public Name getName() {
		return name;
	}

	/**
	 * Getter method that returns the competition level.
	 * 
	 * @return competition level
	 */
	public CompetitionLevel getLevel() {
		return level;
	}

	/**
	 * Getter method that returns the country of the competitor.
	 * 
	 * @return competitor country
	 */
	public String getCountry() {
		return country;
	}

	/**
	 * Method that calculates and returns the overall score of the competitor.
	 * 
	 * @return overall average score
	 */
	public double getOverallScore() {
		if (score == null || score.length == 0) {
			return 0;
		}
		int total = 0;
		for (int s : score) {
			total += s;
		}

		double average = (double) total / score.length;
		return average;
	}

	/**
	 * Getter method that returns the competitor scores.
	 * 
	 * @return array of scores
	 */
	public int[] getScore() {
		return score;
	}

	/**
	 * Setter method that sets the competitor scores.
	 * 
	 * @param score array containing exactly 5 scores
	 * @throws IllegalArgumentException if score array does not contain exactly 5
	 *                                  values
	 */
	public void setScore(int[] score) {
		if (score != null && score.length == 5) {
			this.score = score;
		} else {
			throw new IllegalArgumentException("Competitor must have exactly 5 scores");
		}
	}

	/**
	 * Method that returns full details of the competitor.
	 * 
	 * @return detailed competitor information
	 */
	public String getFullDetails() {
		return "Competitor number " + competitiorId + ", name " + name.getFullName() + ", country " + country + ".\n"
				+ name.getFirstName() + " is competing at " + level + " level and has an overall score of "
				+ getOverallScore() + ".";
	}

	/**
	 * Method that returns short details of the competitor.
	 * 
	 * @return short competitor information
	 */
	public String getShortDetails() {
		return "CN " + competitiorId + " (" + name.getShortName() + ") has overall score " + getOverallScore() + ".";
	}

	/**
	 * Returns the full details of the competitor as a string.
	 * 
	 * @return full competitor details
	 */
	@Override
	public String toString() {
		return getFullDetails();
	}

	/**
	 * Setter method that sets the competitor id.
	 * 
	 * @param generatedId the new generated competitor ID
	 */
	public void setCompetitiorId(int generatedId) {
		this.competitiorId = generatedId;
	}

}
