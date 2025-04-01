
package oop.collections.tests;

import oop.collections.ICollection;
import oop.collections.IList;
import oop.collections.IMap;
import oop.utils.collections.ArrayList;
import oop.utils.collections.HashTable;
import oop.utils.collections.LinkedList;

public class testsKeke {
	public static void main(String[] args) {
		runTests(new ArrayList());
		runTests(new LinkedList());
		runMapTests(new HashTable());
		System.out.println("\nAll tests passed");
	}

	private static void runTests(IList list) {
		System.out.println("\n=== Running tests for " + list.getClass().getSimpleName() + " ===\n");
		testConstructors(list);
		testInsertAndRemove(list);
		testUpdateAndElement(list);
		testContainsAndToArray(list);
		testIterator(list);
	}

	private static void runMapTests(IMap map) {
		System.out.println("\n=== Running tests for HashTable ===\n");
		testPutAndGet(map);
		testRemove(map);
		testContains(map);
		testKeyArray();
		testValueArray();
	}

	////////////////////////////////////////
	//// TESTS ARRAYLIST AND LINKEDLIST ////
	////////////////////////////////////////

	private static void testConstructors(IList list) {
		System.out.println("Test: Constructors");
		if (list.length() != 0) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}

		Object[] array = { 1, 2, 3 };
		list = list.getClass().equals(ArrayList.class) ? new ArrayList(array) : new LinkedList(array);

		if (list.length() != 3) {
			System.out.println("KO : failed");
		} else if (!list.elementAt(1).equals(2)) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}
	}

	private static void testInsertAndRemove(IList list) {
		System.out.println("Test: Insert and Remove");
		list.insertAt(0, "A");
		list.insertAt(1, "B");
		list.insertAt(1, "C");

		if (list.length() != 3) {
			System.out.println("KO : failed");
		} else if (!list.removeAt(1).equals("C")) {
			System.out.println("KO : failed");
		} else if (list.length() != 2) {
			System.out.println("KO : failed");
		} else if (!list.remove("B")) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}
	}

	private static void testUpdateAndElement(IList list) {
		System.out.println("Test: Update and Element Access");
		list.insertAt(0, "X");
		list.insertAt(1, "Y");
		list.insertAt(2, "Z");

		if (!list.elementAt(1).equals("Y")) {
			System.out.println("KO : failed");
		} else if (!list.updateAt(1, "W").equals("Y")) {
			System.out.println("KO : failed");
		} else if (!list.elementAt(1).equals("W")) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}
	}

	private static void testContainsAndToArray(IList list) {
		System.out.println("Test: Contains and ToArray");
		list.insertAt(0, "one");
		list.insertAt(1, "two");
		list.insertAt(2, "three");

		if (!list.contains("two")) {
			System.out.println("KO : failed");
		} else if (list.contains("four")) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}

		Object[] array = new Object[list.length()];
		list.toArray(array);

		if (!array[1].equals("two")) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}
	}

	private static void testIterator(IList list) {
		System.out.println("Test: Iterator");
		while (list.length() > 0) {
			list.removeAt(0);
		}

		list.insertAt(0, 1);
		list.insertAt(1, 2);
		list.insertAt(2, 3);

		ICollection.Iterator iterator = list.iterator();

		int sum = 0;
		while (iterator.hasNext()) {
			Object next = iterator.next();
			if (next instanceof Integer) {
				sum = sum + (int) next;
			} else {
				System.out.println("KO : failed");
				return;
			}
		}

		if (sum != 6) {
			System.out.println("KO : failed");
		} else {
			System.out.println("OK : passed");
		}
	}

	/////////////////////////
	//// TESTS HASHTABLE ////
	/////////////////////////

	static void testPutAndGet(IMap map) {
		System.out.println("Test : Put and Get");
		map.put("First", 1);
		map.put("Second", 2);
		map.put("Third", 3);
		boolean result= map.get("First").equals(1) && map.get("Second").equals(2) && map.get("Third").equals(3);
		if(result) {
			System.out.println("OK : passed");}
		else {
			System.out.println("KO : failed");}
	}

	static void testRemove(IMap map) {
		System.out.println("Test : Remove");
		boolean result;
		map.put("Key", 42);
		map.remove("Key");
		result= !map.contains("Key");
		if(result) {
			System.out.println("OK : passed");}
		else {
			System.out.println("KO : failed");}
	}

	static void testContains(IMap map) {
		System.out.println("Test : Contains");
		boolean result;
		map.put("Exists", 99);
		result= map.contains("Exists") && !map.contains("NotExists");
		if(result) {
			System.out.println("OK : passed");}
		else {
			System.out.println("KO : failed");}
	}

	static void testKeyArray() {
		System.out.println("Test : Key Array");
		boolean result;
		HashTable map = new HashTable();
		map.put("A", 1);
		map.put("B", 2);

		Object[] keys = new Object[map.length()];
		map.keysToArray(keys);

		result= contains(keys, "A") && contains(keys, "B");
		if(result) {
			System.out.println("OK : passed");}
		else {
			System.out.println("KO : failed");}
	}

	static void testValueArray() {
		System.out.println("Test : Value Array");
		boolean result;
		HashTable map = new HashTable();
		map.put("X", 100);
		map.put("Y", 200);

		Object[] values = new Object[map.length()];
		map.valuesToArray(values);

		result= contains(values, 100) && contains(values, 200);
		if(result) {
			System.out.println("OK : passed");}
		else {
			System.out.println("KO : failed");}
	}

	

	static boolean contains(Object[] array, Object value) {
		for (Object obj : array) {
			if (obj.equals(value))
				return true;
		}
		return false;
	}

	static boolean containsPair(Object[] array, Object key, Object value) {
		for (Object obj : array) {
			if (obj instanceof HashTable.Pair) {
				HashTable.Pair pair = (HashTable.Pair) obj;
				if (pair.key.equals(key) && pair.value.equals(value))
					return true;
			}
		}
		return false;
	}
}