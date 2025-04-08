package oop.contacts.tests;

import oop.utils.contacts.*;
import oop.contacts.IContacts.*;

public class IValueTests {

	public IValueTests() {
		try {
			test();
		} catch (Exception e) {
			System.out.println("IValue implémentation is wrong");
			System.out.println(e);
		}
		System.out.println("IValue tests passed, implémentaion may be good :P");
		System.out.println("OK");
	}
	
	private void test() {
        IValue one = new Value("coucou");
        IValue two = new Value("hey");
        IValue onebis = new Value("coucou");
        
        assert one.equals(onebis) : "Erreur : 'coucou' != 'coucou'";
        assert !one.equals(two) : "Erreur : 'coucou' == 'hey'";
        
        assert "coucou".equals(one.value()) : "Erreur : value() ne donne pas 'coucou'";
        assert "hey".equals(two.value()) : "Erreur : value() de two doit retourner 'hey'";
        

    }
}