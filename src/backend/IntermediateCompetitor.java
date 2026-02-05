package backend;

public class IntermediateCompetitor extends Competitor {

	public IntermediateCompetitor(int competitiorId, Name name,  String country, int[] scores) {
		super(competitiorId, name, CompetitionLevel.INTERMEDIATE, country, scores);
	}

	@Override
	public double getOverallScore() {
		return super.getOverallScore()* 0.6;
	}

}
