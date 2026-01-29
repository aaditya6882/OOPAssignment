package OOP;

import java.util.Arrays;

public class Manager {
    public static void main(String[] args) {
        CompetitorList list = new CompetitorList();
        list.loadAllCompetitors();

//        System.out.println("Competitor Table:");
//        System.out.println("Competitor ID\tName\tLevel\tCountry\tScores\tOverall");
//        System.out.println(list.createTable());

        Competitor top = list.getTopPerformer();
        System.out.println("Full Details for CompetitorID " + top.getCompetitiorId() + ":");
        System.out.println(top.getFullDetails());
        System.out.println();

        System.out.println("Short Details for CompetitorID " + top.getCompetitiorId() + ":");
        System.out.println(top.getShortDetails());
        System.out.println();

        System.out.println("Statistical Summary:");
        System.out.println(" Total number of competitors: " + list.getTotalCompetitors());
        System.out.println(" Competitor with the highest score: " 
                           + top.getName().getFullName() 
                           + " with an overall score of " 
                           + String.format("%.1f", top.getOverallScore()));

        int[] freq = list.getScoreFrequencies();
        System.out.print(" Frequency of individual scores:\nScore: ");
        for (int i = 1; i < freq.length; i++) {
                System.out.print(i + " ");
        }
        System.out.print("\nFrequency: ");
        for (int i = 1; i < freq.length; i++) {
                System.out.print(freq[i] + " ");
        }
        System.out.println();
    }
}
