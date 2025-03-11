package oop.collections.tests;

import oop.collections.ICollection.Iterator;
import oop.contacts.IContacts;
import oop.contacts.IContacts.IContact;
import oop.contacts.IContacts.IName;
import oop.contacts.IContacts.IPhoneNumber;
import oop.contacts.IContacts.IValue;
import oop.utils.collections.ArrayList;
import oop.utils.contacts.Value;

public class TestContact {
	boolean Show_Details;
	
	public TestContact(boolean Show_Details) {
		this.Show_Details = Show_Details;
	}
	
	public boolean run(IContacts contact) {
		IName[] names = new IName[5];
		names[0] = contact.newName("L'Ogre","Shrek");
		names[1] = contact.newName("L'Ogre","Fiona");
		names[2] = contact.newName("le-âne","L'Âne");
		names[3] = contact.newName("Botté","Chat" );
		names[4] = contact.newName("Biscuit", "Petit");
		
		IPhoneNumber[] phones = new IPhoneNumber[5];
		phones[0] = contact.newPhoneNumber(22,"01 01 01 01");
		phones[1] = contact.newPhoneNumber(22,"02 02 02 02");
		phones[2] = contact.newPhoneNumber(33,"03 03 03 03");
		phones[3] = contact.newPhoneNumber(44,"04 04 04 04");
		phones[4] = contact.newPhoneNumber(55,"05 05 05 05");
				
		for(int i = 0; i<names.length;i++) {
			contact.add(names[i], phones[i]);
		}
				
		
		IContact[] contacts = new IContact[5];
		for(int i = 0; i<names.length;i++) {
			contacts[i] = contact.get(phones[i]);
		}
		
		if(Show_Details) {
			for(int i = 0; i<contacts.length; i++) {
				PrintData(contacts[i]);
			}
			
		for(int i = 0; i < contacts.length;i++) {
			if(names[i].equals(contact.get(phones[i]))) {
				System.out.println("! Failure : get unsuccessful");
				return false;
			}
		}
		}
		System.out.println("add			successful");
		System.out.println("get			successful");
		
		for(int i = 0; i < contacts.length;i++) {
			if(Show_Details) {
				System.out.println(((IName)contacts[i].field("name")).first()+" removed");
			}
			contact.remove(contacts[i]);
		}
		
		for(int i = 0; i < contacts.length;i++) {
			if(Show_Details) {
				System.out.println("( "+phones[i].country()+") "+phones[i].number()+" :");
				PrintData(contact.get(phones[i]));
			}
			if(contact.get(phones[i]) != null) {
				System.out.println("! Failure : remove unsuccessful");
				return false;
			}
		}
		System.out.println("remove		successful");
		
		for(int i = 0; i<names.length;i++) {
			contact.add(names[i], phones[i]);
		}
		
		ArrayList namesList = new ArrayList();
		namesList.insertAt(0, "email");
		namesList.insertAt(0, "poste (au foot)");
		namesList.insertAt(0, "taille");
		
		ArrayList valuesList = new ArrayList();
		valuesList.insertAt(0, new Value("LeChat@chatmail.ch"));
		valuesList.insertAt(0, new Value("MOC"));
		valuesList.insertAt(0, new Value("35cm"));
		
		
		if(Show_Details) {
			System.out.println("\n");
		}
		
		IContact c = contact.get(phones[3]);
		contact.update(c, namesList, valuesList);
		Iterator inl = namesList.iterator();
		Iterator vnl = valuesList.iterator();
		while(inl.hasNext()) {
			String n = (String)inl.next();
			IValue v = (IValue)vnl.next();
			if(Show_Details) {
				System.out.println(n+" = "+v.value());
			}
			if(!c.field(n).equals(v)) {
				System.out.println("! Failure : update unsuccessful");
				return false;
			}
			
		}
		System.out.println("update		successful");
		
		String[] filters = new String[3];
		filters[0] = "*re*"; 
		filters[1] = "*e*"; 
		filters[2] = "*rek"; 
		int[] result = new int[3];
		result[0]=2;
		result[1]=4;
		result[2]=1;
		
		for(int j = 0; j<filters.length;j++) {
			Iterator iselect = contact.select("name", filters[j]);
			if(Show_Details) {
				System.out.println("\nPersonages avec "+filters[j]+" dans leurs noms :\n");
			}
			int i = 0;
			while(iselect.hasNext()) {
				IContact cont = (IContact)iselect.next();
				i++;
				if(Show_Details) {
					PrintData(cont);
				}
			}
			if(i!=result[j]) {
				System.out.println("! Failure : select unsuccessful");
				return false;
			}
		}
		System.out.println("select		successful");
		
		
		
		return true;
	}
	
	public void PrintData(IContact cont) {
		IName name;
		IPhoneNumber phone;
		if(cont == null) {
			System.out.println("Contact inexistant !\n");
			return;
		}
		
		name = (IName)cont.field("name");
		System.out.println("name = "+name.last()+" "+name.first());
		phone = (IPhoneNumber)cont.field("phone");
		System.out.println("phone = ("+phone.country()+") "+phone.number());
		System.out.println("");
	}
	
}
