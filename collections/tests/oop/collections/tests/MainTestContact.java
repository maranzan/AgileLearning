package oop.collections.tests;

import oop.utils.contacts.Contacts;

public class MainTestContact {
	public static void main(String args[]) {
		TestContact t = new TestContact(true);
		boolean success = t.run(new Contacts());
		if(success) {
			System.out.println("Success : "+true);
		}
	}
}
