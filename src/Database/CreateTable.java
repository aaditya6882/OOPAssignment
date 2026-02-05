package Database;

import java.sql.Connection;
import java.sql.Statement;

public class CreateTable {
	public void createTable() {
		String sql = "CREATE TABLE IF NOT EXISTS Competitors (competitorId INT PRIMARY KEY,Name VARCHAR(50),"
				+ "level VARCHAR(20),country VARCHAR(50),score1 INT,score2 INT,score3 INT,"
				+ "score4 INT,score5 INT)";

		DBConnection db = new DBConnection();

		try (Connection connection = db.getConnection()) {
			Statement stmt = connection.createStatement();
			stmt.executeUpdate(sql);
			System.out.println("Table Created Successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
