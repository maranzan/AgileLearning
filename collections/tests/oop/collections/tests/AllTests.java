package oop.collections.tests;

public class AllTests {
	
	public static void main(String args[]) {
		
		boolean success = true;
		
		Test_task1_1 test1 = new Test_task1_1();
		boolean t1 = test1.run();
		if(!t1) {
			success = false;
		}
		System.out.println("\nTest 1 successful: "+t1);
		
		if(!success) {
			System.out.println("\n KO Not all tests are successful");
		}
		else {
			System.out.println("\n OK All tests are successful");
		}
	}
}
