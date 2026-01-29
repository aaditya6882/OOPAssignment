package OOP;

public class BeginnerCompetitor extends Competitor {

	public BeginnerCompetitor(int competitiorId, Name name,  String country, double[] scores) {
		super(competitiorId, name, CompetitionLevel.BEGINNER, country, scores);

	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore()* 0.5;
	}

}

