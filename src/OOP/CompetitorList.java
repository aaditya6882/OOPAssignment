package OOP;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class CompetitorList {
	private ArrayList<Competitor> competitorList;

	public CompetitorList() {
		competitorList = new ArrayList<Competitor>();
	}

	public void loadAllCompetitors() {
		SelectDB select = new SelectDB();
		competitorList = select.selectDB();
	}

	public ArrayList<Competitor> getCompetitorList() {
	    return competitorList;
	}

	 public Competitor getTopPerformer() {
	        Competitor best = competitorList.get(0);
	        for (Competitor c : competitorList) {
	            if (c.getOverallScore() > best.getOverallScore()) {
	                best = c;
	            }
	        }
	        return best;
	    }
	    public Competitor findCompetitorById(int id) {
	        for (Competitor c : competitorList) {
	            if (c.getCompetitiorId() == id) {
	                return c;
	            }
	        }
	        return null;
	    }
	    
	    public int[] getScoreFrequencies() {
	        int[] freq = new int[6];
	        for (Competitor c : competitorList) {
	            for (double s : c.getScore()) {
	            	freq[(int) s]++;
	            }
	        }
	        return freq;
	    }
	    public int getTotalCompetitors() {
	        return competitorList.size();
	    }
}
