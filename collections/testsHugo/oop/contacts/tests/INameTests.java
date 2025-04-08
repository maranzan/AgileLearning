package oop.contacts.tests;

import oop.contacts.IContacts.IName;
import oop.utils.contacts.Name;
import oop.utils.contacts.Value;
import oop.contacts.IContacts.IValue;;

public class INameTests {

	
	public INameTests() {
		try {
			test();
		} catch (Exception e) {
			System.out.println("IName implémentation is wrong");
			System.out.println(e);
		}
		System.out.println("IName tests passed, implémentaion may be good :P");
		System.out.println("OK");
	}
	
	private void test() {
        IName h = new Name("hugo", "ponsin");
        IName r = new Name("raphael", "guyot");
        IName hb = new Name("hugo", "ponsin");
        IName R = new Name("RAPHAEL", "GUYOT");
        
        //egalité
        assert h.equals(hb);
        assert !h.equals(r);
        
        //transitivité
        assert hb.equals(h);
        
        //passage par IValue
        IValue value = new Value("rapael");
        
        assert h.equals((IValue)hb);
        assert !h.equals(value);
        assert !r.equals(value);
        
        // verifiction des hash
        
        assert h.hashCode() == hb.hashCode();
        assert !(h.hashCode() == r.hashCode());
        
        
        
    }
}
