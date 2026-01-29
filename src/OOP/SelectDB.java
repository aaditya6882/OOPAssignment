package OOP;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import org.junit.platform.commons.function.Try;

public class SelectDB {
	public ArrayList<Competitor> selectDB() {
		ArrayList<Competitor> list = new ArrayList<>();
		String sql = "SELECT * FROM Competitors";
		DBConnection db = new DBConnection();
		try (Connection connection = db.getConnection()) {
			Statement statement = connection.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {

				int id = rs.getInt("competitorId");

				String fullName = rs.getString("Name");

				String[] parts = fullName.split(" ");
				String firstName = parts[0];
				String lastName = parts.length > 1 ? parts[parts.length - 1] : "";

				CompetitionLevel level = CompetitionLevel.valueOf(rs.getString("level").toUpperCase());

				String country = rs.getString("country");

				double[] scores = {
						rs.getInt("score1"), 
						rs.getInt("score2"), 
						rs.getInt("score3"), 
						rs.getInt("score4"),
						rs.getInt("score5") 
						};

				Name name = new Name(firstName, lastName);
				Competitor competitor = new Competitor(id, name, level, country, scores);

				list.add(competitor);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
