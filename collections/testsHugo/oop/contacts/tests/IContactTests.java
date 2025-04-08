package oop.contacts.tests;

import oop.collections.ICollection.Iterator;
import oop.contacts.IContacts;
import oop.contacts.IContacts.*;
import oop.utils.contacts.*;

public class IContactTests {

	public IContactTests() {
		try {
			test();
		} catch (Exception e) {
			System.out.println("IContact implémentation is wrong");
			System.out.println(e);
			throw e;
		}
		System.out.println("IContact tests passed, implémentaion may be good :P");
		System.out.println("OK");
	}
	
	/*
	 * Copier coller bien lâche des tests précédent
	 */
    IName h = new Name("Hugo", "Ponsin");
    IName r = new Name("Raphael", "Guyot");
    IName hb = new Name("Hugo", "Ponsin");
    IName R = new Name("RAPHAEL", "GUYOT");
	
	IPhoneNumber numberA = new PhoneNumber("212  555.6732");
	IPhoneNumber numberB = new PhoneNumber("212-555-6732");
	IPhoneNumber numberC = new PhoneNumber("(1) 646-555-1234");
	IPhoneNumber numberD = new PhoneNumber("646-555-1234");
	
    IValue one = new Value("coucou");
    IValue two = new Value("hey");
    IValue onebis = new Value("coucou");
	
	private void test() {        
		testPhone();
		testName();
		testFields();
    }
	
	private void testPhone()
	{
		IContact contact = new Contact(h, numberA);
		assert contact.phone().equals(numberA);
		assert contact.phone().equals(numberB);
		assert !contact.phone().equals(numberC);
		
		IContact contact2 = new Contact(R, numberC);
		assert contact2.phone().equals(numberC);
		assert contact2.phone().equals(numberD);
		assert !contact2.phone().equals(numberA);
		
	}
	
	private void testName()
	{
		IContact contact = new Contact(hb, numberA);
		assert contact.name().equals(hb);
		assert contact.name().equals(h);
		assert !contact.name().equals(R);
		assert !contact.name().equals(r);
		
		IContact contact2 = new Contact(R, numberA);
		assert !contact2.name().equals(hb);
		assert !contact2.name().equals(h);
		assert contact2.name().equals(R);
		assert contact2.name().equals(r);
	}
	
	private void testFields()
	{
		IContact contact = new Contact(hb, numberA);
		contact.field("one", one);
		contact.field("two", two);
		contact.field("onebis", onebis);
		
		assert contact.field("one").equals(one);
		assert contact.field("two").equals(two);
		assert contact.field("onebis").equals(onebis);
		
		assert !contact.field("one").equals(two);
		assert contact.field("cacahuet").equals(null);
		
		assert contact.field("name").equals(hb);
		assert contact.field("phone").equals(numberB);
		
		contact.field("one", two);
		
		assert contact.field("one").equals(two);
		assert contact.field("two").equals(two);
		assert contact.field("onebis").equals(onebis);
		
		contact.field("two", one);
		
		assert contact.field("one").equals(two);
		assert contact.field("two").equals(one);
		assert contact.field("onebis").equals(onebis);
		
		Iterator iterator = contact.fields();
		int index = 0;
		while(iterator.hasNext())
		{
			index ++;
			Object object = iterator.next();
			assert object != null; 
		}
		assert index == 5;
	}
	
	
	
}
