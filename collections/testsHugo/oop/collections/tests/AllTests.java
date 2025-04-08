package oop.collections.tests;

import factory.IList.ArrayListFactory;
import factory.IList.LinkedListFactory;
import factory.IMap.HashMapFactory;

public class AllTests {
	public static void main(String[] args) {
		
		System.out.println("Test ArrayList");
		new IListTests(new ArrayListFactory());
		
		System.out.println("Test LinkedList");
		new IListTests(new LinkedListFactory());
	
		
	}
}
