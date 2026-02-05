package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;

import backend.Competitor;

public class UpdateTable {

    /**
     * Update an existing competitor in the database based on their ID.
     */
    public void updateCompetitor(Competitor c) {
        String sql = "UPDATE Competitors SET " +
                     "Name = ?, " +
                     "level = ?, " +
                     "country = ?, " +
                     "score1 = ?, " +
                     "score2 = ?, " +
                     "score3 = ?, " +
                     "score4 = ?, " +
                     "score5 = ? " +
                     "WHERE competitorId  = ?";

        DBConnection db = new DBConnection();

        try (Connection connection = db.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, c.getName().getFullName());
            statement.setString(2, c.getLevel().name());
            statement.setString(3, c.getCountry());

            int[] scores = c.getScore();
            for (int i = 0; i < scores.length; i++) {
                statement.setDouble(4 + i, scores[i]);
            }

            statement.setInt(9, c.getCompetitiorId()); // Set WHERE id = ?

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Competitor updated successfully");
            } else {
                System.out.println("No competitor found with ID: " + c.getCompetitiorId());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
