package oop.utils.contacts;

import oop.contacts.IContacts.IValue;

public class Value implements IValue {
    private String value;

    public Value(String value) {
        this.value = value;
    }
    
    @Override
	public String toString() {
		return value;
	}

	@Override
	public boolean equals(IValue o) {
		return o == this;

	}

	@Override
	public String value() {
		return value;
	}
}