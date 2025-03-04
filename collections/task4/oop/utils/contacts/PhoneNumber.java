package oop.utils.contacts;

import oop.contacts.IContacts.IPhoneNumber;
import oop.contacts.IContacts.IValue;

public class PhoneNumber implements IPhoneNumber {
    private int countryCode;
    private String number;

    public PhoneNumber(int countryCode, String number) {
        this.countryCode = countryCode;
        this.number = number;
    }


	@Override
	public boolean equals(IValue o) {
		if (this == o) {
        	return true;
        }
        if (o == null || getClass() != o.getClass()) {
        	return false;
        }
        PhoneNumber phone = (PhoneNumber) o;
        if(countryCode == 0 || phone.country() == 0) {
        	return (phone.number.equals(number));
        }
        return (phone.country() == countryCode && phone.number.equals(number));
	}
	
	@Override
	public String toString() {
		if(countryCode == 0) {
        	return number;
        }
		return "("+countryCode+") "+number;
	}
	
	@Override
	public String value() {
		if(countryCode == 0) {
        	return number;
        }
		return "("+countryCode+") "+number;
	}

	@Override
	public int country() {
		return countryCode;
	}

	@Override
	public String number() {
		return number;
	}

	@Override
	public boolean equals(IPhoneNumber o) {
		if(countryCode == 0 || o.country() == 0) {
        	return (o.number().equals(number));
        }
		return this.countryCode == o.country() && this.number().equals(o.number());
	}
}