package backend;

/**
 * This is my Name class which represents a person's name.
 * <p>
 * This class stores a first name and last name and provides methods to return
 * the name in different formats such as full name and short name.
 * </p>
 *
 * @author Aaditya Acharya
 * @version 1.0
 */
public class Name {
	/**
	 * Private Variable that stores First name of the person
	 */
	private final String firstName;
	/**
	 * Private variable that stores the last name of the person
	 */
	private final String lastName;

	/**
	 * Constructor that creates a new Name object.
	 *
	 * @param firstName the first name of the person
	 * @param lastName  the last name of the person
	 */
	public Name(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	/**
	 * Getter method that returns the first name.
	 *
	 * @return first name or empty string if not available
	 */
	public String getFirstName() {
		if (firstName != null && !firstName.isEmpty()) {
			return firstName;
		} else {
			return "";
		}
	}

	/**
	 * Getter method that returns the last name.
	 *
	 * @return last name or empty string if not available
	 */
	public String getLastName() {
		if (lastName != null && !lastName.isEmpty()) {
			return lastName;
		} else {
			return "";
		}
	}

	/**
	 * Returns a short version of the name.
	 * <p>
	 * The short name is created using the first letter of the first name and the
	 * first letter of the last name in uppercase.
	 * </p>
	 *
	 * @return short name representation
	 */
	public String getShortName() {
		if ((firstName == null || firstName.isEmpty()) && (lastName == null || lastName.isEmpty())) {
			return "--";
		} else if (firstName == null || firstName.isEmpty()) {
			return lastName.substring(0, 1).toUpperCase();
		} else if (lastName == null || lastName.isEmpty()) {
			return firstName.substring(0, 1).toUpperCase();
		}
		return firstName.substring(0, 1).toUpperCase() + lastName.substring(0, 1).toUpperCase();
	}

	/**
	 * Returns the full name of the person.
	 *
	 * @return full name in the format "FirstName LastName"
	 */
	public String getFullName() {
		return "" + firstName + " " + lastName;
	}

	/**
	 * Returns the full name as a string.
	 *
	 * @return full name
	 */
	@Override
	public String toString() {
		return getFullName();
	}

}
