package OOP;

public class Name {
	private final String firstName;
	private final String lastName;

	public Name(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}
	

	public String getFirstName() {
		return firstName;
	}


	public String getLastName() {
		return lastName;
	}

    public String getShortName() {
        return "" + firstName.charAt(0) + lastName.charAt(0);
    }

	public String getFullName() {
		return "" + firstName +" "+ lastName;
	}
	@Override
	public String toString() {
	    return getFullName();
	}

}
