package backend;

public class AdvancedCompitetor extends Competitor {

	public AdvancedCompitetor(int competitiorId, Name name,  String country, int[] scores) {
		super(competitiorId, name, CompetitionLevel.ADVANCED, country, scores);
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore()* 0.7;
	}
}