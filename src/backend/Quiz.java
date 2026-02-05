package backend;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

import Database.DBConnection;

/**
 * This is my Quiz class which manages quiz logic.
 * <p>
 * This class loads questions from the database based on difficulty level,
 * manages quiz rounds, tracks scores, and controls question flow.
 * </p>
 *
 * @author Aaditya Acharya
 * @version 1.0
 */
public class Quiz {
	/**
	 * variable with the list of all quiz questions
	 */
	public List<Questions> questions;
	/**
	 * variable with the index of the current question
	 */
	public int currentIndex = 0;
	/**
	 * variable with the current quiz round
	 */
	public int currentRound = 0;
	/**
	 * variable with the array that stores scores for each round
	 */
	public int[] roundScores = new int[5];
	/**
	 * variable with the difficulty level of the quiz
	 */
	public String level;
	/**
	 * variable with the list of available questions
	 */
	private LinkedList<Questions> availableQuestions;

	/**
	 * Constructor that creates a Quiz for a given level
	 * 
	 * @param level difficulty level of the quiz
	 */
	public Quiz(String level) {
		this.level = level;
		loadQuestions();
	}

	/**
	 * Method that loads quiz questions from the database.
	 */
	private void loadQuestions() {
		questions = new ArrayList<>();
		DBConnection db = new DBConnection();

		try (Connection conn = db.getConnection();) {

			String sql = "SELECT * FROM quiz_questions WHERE level = ? ORDER BY RAND() LIMIT 25";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, level);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Questions q = new Questions(rs.getInt("id"), rs.getString("question"), rs.getString("option_a"),
						rs.getString("option_b"), rs.getString("option_c"), rs.getString("option_d"),
						rs.getString("correct_answer"));
				questions.add(q);
			}

			availableQuestions = new LinkedList<>(questions);
			Collections.shuffle(availableQuestions);

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Database error! " + e.getMessage());
		}
	}

	/**
	 * Method that Returns the current question.
	 *
	 * @return current question or null if finished
	 */
	public Questions getCurrentQuestion() {
		if (currentIndex < questions.size())
			return questions.get(currentIndex);
		return null;
	}

	/**
	 * Method that Checks the selected answer and updates score and round.
	 *
	 * @param selected selected answer
	 */
	public void answerCurrentQuestion(String selected) {
		Questions q = getCurrentQuestion();
		if (q == null)
			return;

		if (selected != null && selected.trim().equals(q.getAnswer().trim())) {
			roundScores[currentRound]++;
		}

		currentIndex++;

		if (currentIndex % 5 == 0 && currentIndex != 0) {
			currentRound++;
		}
	}

	/**
	 * Getter Method that Returns the next available question.
	 *
	 * @return next question or null if no questions remain
	 */
	public Questions getNextQuestion() {
		if (!availableQuestions.isEmpty()) {
			currentIndex++;
			if ((currentIndex - 1) % 5 == 0 && currentIndex != 1) {
				currentRound++;
			}
			return availableQuestions.removeFirst();
		}
		return null;
	}

	/**
	 * Method that Checks whether the quiz is finished.
	 *
	 * @return true if quiz is finished, otherwise false
	 */
	public boolean isFinished() {
		return currentIndex >= questions.size();
	}

	/**
	 * Getter Method that Returns the summary of scores for all rounds.
	 *
	 * @return score summary
	 */
	public String getScoreSummary() {
		StringBuilder result = new StringBuilder();
		for (int i = 0; i < roundScores.length; i++) {
			result.append("Round ").append(i + 1).append(" Score: ").append(roundScores[i]).append("/5\n");
		}
		return result.toString();
	}

	/**
	 * Getter Method that Returns the current round number.
	 *
	 * @return current round number
	 */
	public int getCurrentRoundNumber() {
		return currentRound + 1;
	}

	/**
	 * Getter Method that Returns the scores of all rounds.
	 *
	 * @return array of round scores
	 */
	public int[] getRoundScores() {
		return roundScores;
	}
}
