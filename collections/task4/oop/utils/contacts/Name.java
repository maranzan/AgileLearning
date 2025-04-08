package oop.utils.contacts;

import oop.contacts.IContacts.IName;
import oop.contacts.IContacts.IValue;

public class Name implements IName {
    private String lastName;
    private String firstName;

    public Name(String lastName, String firstName) {
        this.lastName = lastName;
        this.firstName = firstName;
    }
    @Override
	public String toString() {
		return lastName+" "+firstName;
	}
	@Override
	public boolean equals(IValue o) {
		if (this == o) {
        	return true;
        }
        if (o == null || getClass() != o.getClass()) {
        	return false;
        }
        IName name = (IName) o;
        return (name.last().equals(lastName) && name.first().equals(firstName));
	}

	@Override
	public String value() {
		return lastName+firstName; //
	}

	@Override
	public String last() {
		return lastName;
	}

	@Override
	public String first() {
		return firstName;
	}
}
