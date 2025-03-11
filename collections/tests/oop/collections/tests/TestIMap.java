package oop.collections.tests;

import oop.collections.ICollection.Iterator;
import oop.collections.IMap;

public class TestIMap {
	IMap imap;
	boolean Show_Details = false;
	
	public TestIMap(boolean Show_Details) {
		this.Show_Details = Show_Details;
	}
	
	public boolean run(IMap imap) {
		System.out.println("\nTest : "+imap.getClass().getSimpleName()+"\n");
		this.imap = imap;
		for(int i = 0; i < 100; i++) {
				imap.put(i, 99-i);
			}
		
		if(Show_Details) {
			System.out.print("After put : \n");
			System.out.print(imap.getClass().getSimpleName()+" contains : \n");
			for(int i = 0; i<100; i++) {
				System.out.print(i+"->"+imap.contains(i)+", ");
			}
			System.out.print("\n");
			
		}

		for(int i = 0; i < 100; i++) {
				if(!imap.contains(i)) {
					System.out.println("! Failure : contains unsuccessful");
					return false;
				}
				if(!imap.get(i).equals(99-i)) {
					System.out.println("! Failure : get unsuccessful");
					return false;
				}
			}

		System.out.println("contains		successful");
		
		if(Show_Details) {
			System.out.print("get : (key->value)\n");
			for(int i = 0; i<100; i++) {
				System.out.print(i+"->"+imap.get(i)+", ");
			}
			System.out.print("\n");
			
		}
		
		System.out.println("get			successful");
		
		for(int i = 0; i < 100; i++) {
			imap.put(i, i);
		}
		for(int i = 0; i < 100; i++) {
			if(!imap.contains(i)) {
				System.out.println("! Failure : contains unsuccessful");
				return false;
			}
			if(!imap.get(i).equals(i)) {
				System.out.println("! Failure : get unsuccessful");
				return false;
			}
		}
		System.out.println("put			successful");
		
		for(int i = 0; i < 100; i++) {
			imap.put(i, 99-i);
		}
		
		Iterator iKeys = imap.keys();
		while(iKeys.hasNext()) {
			if(!imap.contains(iKeys.next())) {
				System.out.println("! Failure : keys unsuccessful");
				return false;
			}
		}
		if(Show_Details) {
			System.out.print("keys : \n");
			Iterator iKeysTest = imap.keys();
			while(iKeysTest.hasNext()) {
				System.out.print(iKeysTest.next()+", ");
			}
			System.out.print("\nLes variables ne sont pas forcement dans l'ordre,\n l'important est qu'elles soient toutes là.\n");			
		}
		
		System.out.println("keys		successful");
		
		Iterator iValues = imap.values();
		int index = 0;
		while(iValues.hasNext()) {
			if(iValues.next().equals(99-index++)) {
				System.out.println("! Failure : values unsuccessful");
				return false;
			}
		}
		
		if(Show_Details) {
			System.out.print("values : \n");
			Iterator iValuesTest = imap.values();
			while(iValuesTest.hasNext()) {
				System.out.print(iValuesTest.next()+", ");
			}
			System.out.print("\nLes variables ne sont pas forcement dans l'ordre,\n l'important est qu'elles soient toutes là.\n");
		}
		
		System.out.println("values		successful");
		
		Object[] ob = new Object[100];
		imap.keysToArray(ob);
		int j = 0;
		Iterator iter2 = imap.keys();
		while(iter2.hasNext()) {
			if(!ob[j].equals(iter2.next())) {
				System.out.println("! Failure : keysToArray unsuccessful");
				return false;
			}
			j++;
		}
		
		if(Show_Details) {
			Object[] obTest = new Object[100];
			imap.keysToArray(obTest);
			System.out.print("keysToArray : ");
			for(int i = 0; i<100; i++) {
				System.out.print(obTest[i]+", ");
			}
			System.out.print("\n");
		}
		
		System.out.println("keysToArray		successful");
		
		ob = new Object[100];
		imap.valuesToArray(ob);
		j = 0;
		Iterator iter3 = imap.values();
		while(iter3.hasNext()) {
			if(!ob[j].equals(iter3.next())) {
				System.out.println("! Failure : valuesToArray unsuccessful");
				return false;
			}
			j++;
		}
		
		if(Show_Details) {
			Object[] obTest2 = new Object[100];
			imap.valuesToArray(obTest2);
			System.out.print("valuesToArray : ");
			for(int i = 0; i<100; i++) {
				System.out.print(obTest2[i]+", ");
			}
			System.out.print("\n");
		}
		
		System.out.println("valuesToArray	successful");
		
		return true;
	}
}
