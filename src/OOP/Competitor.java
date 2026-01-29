package OOP;

import java.util.Arrays;

public class Competitor {
	private int competitiorId;
	private Name name;
	private CompetitionLevel level;
	private String country;
	private double[] score;

	public Competitor(int competitiorId, Name name, CompetitionLevel level, String country, double[] score) {
		this.competitiorId = competitiorId;
		this.name = name;
		this.level = level;
		this.country = country;
		this.score = score;
	}

	public int getCompetitiorId() {
		return competitiorId;
	}

	public Name getName() {
		return name;
	}

	public CompetitionLevel getLevel() {
		return level;
	}


	public String getCountry() {
		return country;
	}


	public double getOverallScore() {
		if (score == null || score.length == 0) {
			return 0;
		}
		double total = 0;
		for (double s : score) {
			total += s;
		}

		double average = (double) total / score.length;
		return average;
	}

	public double[] getScore() {
		return score;
	}

	public void setScore(double[] score) {
		if (score != null && score.length == 5) {
			this.score = score;
		} else {
			throw new IllegalArgumentException("Competitor must have exactly 5 scores");
		}
	}

	public String getFullDetails() {
		return "Competitor number " + competitiorId + ", name " + name.getFullName() + ", country " + country + ".\n"
				+ name.getFirstName() + " is competing at " + level + " level and has an overall score of "
				+ getOverallScore() + ".";
	}

	public String getShortDetails() {
		return "CN " + competitiorId + " (" + name.getShortName() + ") has overall score " + getOverallScore() + ".";
	}
	@Override
	public String toString() {
	    return getFullDetails();
	}

}
