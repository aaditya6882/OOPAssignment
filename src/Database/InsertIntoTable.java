package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import backend.Competitor;

public class InsertIntoTable {

	public int insertIntoTable(Competitor c) {

		String sql = "INSERT INTO Competitors " + "( Name, level, country, "
				+ "score1, score2, score3, score4, score5) " + "VALUES ( ?, ?, ?, ?, ?, ?, ?, ?)";

		DBConnection db = new DBConnection();

		try (Connection connection = db.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

			statement.setString(1, c.getName().getFullName());
			statement.setString(2, c.getLevel().name());
			statement.setString(3, c.getCountry());

			int[] scores = c.getScore();
			for (int i = 0; i < scores.length; i++) {
				statement.setDouble(4 + i, scores[i]);
			}

			statement.executeUpdate();
			System.out.println("Competitor inserted successfully");
			ResultSet rs = statement.getGeneratedKeys();
			if (rs.next()) {
				int generatedId = rs.getInt(1);
				c.setCompetitiorId(generatedId);
				return generatedId;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return -1;
	}
}
