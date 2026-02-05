package backend;

/**
 * This is my Questions class which represents a quiz question.
 * <p>
 * This class stores question details such as question text, multiple choice
 * options, and the correct answer.
 * </p>
 *
 * @author Aaditya Acharya
 * @version 1.0
 */
public class Questions {
	/**
	 * Private variable that stores Unique ID of the question
	 */
	private int id;
	/**
	 * Private variable that stores Question, multiple options and answer.
	 */
	private String question, a, b, c, d, answer;

	/**
	 * Constructor that creates a new Questions object.
	 * 
	 * @param id  unique ID of the question
	 * @param question the question text
	 * @param a option A
	 * @param b option B
	 * @param c option C
	 * @param d option D
	 * @param answer correct answer to the question
	 */
	public Questions(int id, String question, String a, String b, String c, String d, String answer) {
		this.id = id;
		this.question = question;
		this.a = a;
		this.b = b;
		this.c = c;
		this.d = d;
		this.answer = answer;
	}

	/**
	 * Getter method that returns the question text.
	 *
	 * @return question
	 */
	public String getQuestion() {
		return question;
	}

	/**
	 * Getter method that returns option A.
	 *
	 * @return option A
	 */
	public String getA() {
		return a;
	}

	/**
	 * Getter method that returns option B.
	 *
	 * @return option B
	 */
	public String getB() {
		return b;
	}

	/**
	 * Getter method that returns option C.
	 *
	 * @return option C
	 */
	public String getC() {
		return c;
	}

	/**
	 * Getter method that returns option D.
	 *
	 * @return option D
	 */
	public String getD() {
		return d;
	}

	/**
	 * Getter method that returns the correct answer.
	 *
	 * @return correct answer
	 */
	public String getAnswer() {
		return answer;
	}
}
