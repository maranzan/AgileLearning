package oop.collections.tests;

import oop.utils.collections.ArrayList;
import oop.utils.collections.HashTable;
import oop.utils.collections.LinkedList;
import oop.utils.contacts.Contacts;

public class AllTests {
	
	public static void main(String args[]) {
		
		boolean success = true;
		boolean Show_Details = false;
		
		
///////////////////////////////////////////////////////////
		        
		ArrayList testArrayList = new ArrayList();
		
		// Ajouter 10 éléments à la liste
		for (int i = 0; i < 100; i++) {
			testArrayList.insertAt(i, "Element " + (i + 1));
		}
		
///////////////////////////////////////////////////////////
		
		System.out.print("\n");
		for(int i = 0; i<50; i++) {
			System.out.print("\\");
		}
		System.out.println("\nDétails désactivés\n Pour activer : ./tests.sh -d");
		for(int i = 0; i<50; i++) {
			System.out.print("\\");
		}
		System.out.print("\n");
		
		
		Test test = new Test(Show_Details);
		SimpleTest sTest = new SimpleTest(Show_Details);
		TestIMap testImap = new TestIMap(Show_Details);
		TestContact testContact = new TestContact(Show_Details);
		
		boolean t1 = test.run(new ArrayList());
		System.out.println("\nTest 1 successful: "+t1+"\n");
		if(!t1) {
			success = false;
		}
		
		boolean t1_bis = sTest.run(new LinkedList(testArrayList));
		System.out.println("\nTest 1_bis successful: "+t1_bis+"\n");
		if(!t1_bis) {
			success = false;
		}
		
		boolean t2 = test.run(new LinkedList());
		System.out.println("\nTest 2 successful: "+t2+"\n");
		if(!t2) {
			success = false;
		}
		
		boolean t2_bis = sTest.run(new LinkedList(testArrayList));
		System.out.println("\nTest 2_bis successful: "+t2_bis+"\n");
		if(!t2_bis) {
			success = false;
		}
		
		boolean t3 = testImap.run(new HashTable());
		System.out.println("\nTest 3 successful: "+t3+"\n");
		if(!t3) {
			success = false;
		}
		
		boolean t4 = testContact.run(new Contacts());
		System.out.println("\nTest 4 successful: "+t4+"\n");
		if(!t4) {
			success = false;
		}
		
		if(!success) {
			System.out.println("\n KO Not all tests are successful");
		}
		else {
			System.out.println("\n OK All tests are successful");
		}
	}
}
