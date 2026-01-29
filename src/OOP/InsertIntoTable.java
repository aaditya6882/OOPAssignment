package OOP;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertIntoTable {

    public void insertIntoTable(Competitor c) {

        String sql = "INSERT INTO Competitors " +
                "(competitorId, Name, level, country, " +
                "score1, score2, score3, score4, score5) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        DBConnection db = new DBConnection();

        try (Connection connection = db.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, c.getCompetitiorId());
            statement.setString(2, c.getName().getFullName());
            statement.setString(3, c.getLevel().name()); 
            statement.setString(4, c.getCountry());

            double[] scores = c.getScore();
            for (int i = 0; i < scores.length; i++) {
                statement.setDouble(5 + i, scores[i]);
            }

            statement.executeUpdate();
            System.out.println("Competitor inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
