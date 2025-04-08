package oop.contacts.tests;

public class AllTests {

	public static void main(String[] args) {
		IValueTests iValueTests = new IValueTests();
		INameTests iNameTests = new INameTests();
		IPhoneNumberTests iPhoneNumberTests = new IPhoneNumberTests();
		IContactTests iContactTests = new IContactTests();
		IContactsTests iContactsTests = new IContactsTests();
        System.out.println("Tous les tests ont réussi !\n");
        
        System.out.println("PASSED");

	}
}
