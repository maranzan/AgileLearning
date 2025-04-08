package oop.contacts.tests;

import oop.contacts.IContacts.IPhoneNumber;
import oop.utils.contacts.PhoneNumber;

public class IPhoneNumberTests {

	public IPhoneNumberTests() {
		try {
			test();
		} catch (Exception e) {
			System.out.println("IPhoneNumber implémentation est incorrecte");
			System.out.println(e);
		}
		System.out.println("IPhoneNumber tests passés, implémentation peut être correcte :P\nOK");
	}

	private void test() {
		IPhoneNumber numberA = new PhoneNumber("212  555.6732");
		IPhoneNumber numberB = new PhoneNumber("212-555-6732");
		IPhoneNumber numberC = new PhoneNumber("(1) 646-555-1234");
		IPhoneNumber numberD = new PhoneNumber("646-555-1234");

		assert numberA.equals(numberB) : "Échec: same number is inequal";
		assert !numberA.equals(numberC);
		assert numberA.equals(numberD);
		
		System.out.println(numberC.toString());
		
	}
}
