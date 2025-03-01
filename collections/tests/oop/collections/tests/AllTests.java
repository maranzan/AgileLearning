package oop.collections.tests;

import oop.utils.collections.ArrayList;
import oop.utils.collections.LinkedList;

public class AllTests {
	
	public static void main(String args[]) {
		
		boolean success = true;
		
		
		Test test = new Test();
		
		boolean t1 = test.run(new ArrayList());
		System.out.println("\nTest 1 successful: "+t1+"\n");
		if(!t1) {
			success = false;
		}
		
		boolean t2 = test.run(new LinkedList());
		System.out.println("\nTest 2 successful: "+t2+"\n");
		if(!t2) {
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
