package oop.contacts.tests;

import oop.collections.ICollection.Iterator;
import oop.contacts.IContacts;
import oop.contacts.IContacts.IContact;
import oop.contacts.IContacts.IName;
import oop.contacts.IContacts.IPhoneNumber;
import oop.contacts.IContacts.IValue;
import oop.utils.collections.LinkedList;
import oop.utils.contacts.Contacts;
import oop.utils.contacts.Name;
import oop.utils.contacts.PhoneNumber;
import oop.utils.contacts.Value;

public class IContactsTests {

	/*
	 * Copier coller bien lâche des tests précédent
	 */
	IName h = new Name("Hugo", "Ponsin");
	IName r = new Name("Raphaël", "Guyot");
	IName hb = new Name("Hugo", "Ponsin");
	IName R = new Name("RAPHAËL", "GUYOT");
	IName so = new Name("Sophie", "Hauguel");
	IName sa = new Name("Salomé", "Mangold");

	IPhoneNumber numberA = new PhoneNumber("212  555.6732");
	IPhoneNumber numberB = new PhoneNumber("212-555-6732");
	IPhoneNumber numberC = new PhoneNumber("(1) 646-555-1234");
	IPhoneNumber numberD = new PhoneNumber("646-555-1234");

	IPhoneNumber numberE = new PhoneNumber("(35) 1165-15 04894 ");
	IPhoneNumber numberF = new PhoneNumber("(11) 123 - 45 13 345");

	IValue one = new Value("coucou");
	IValue two = new Value("hey");
	IValue onebis = new Value("coucou");

	IContact contactHugo = new Contact(h, numberA);
	IContact contactRaph = new Contact(r, numberC);
	IContact contactHugoBis = new Contact(R, numberD);
	IContact contactSalomé = new Contact(sa, numberF);
	IContact contactSophie = new Contact(so, numberE);

	public IContactsTests() {
		testAddAndGet();
		testUpdate();
		testSelect();
	}

	private void testAddAndGet() {
		IContacts iContacts = new Contacts();
		IContact contactHugoInner = iContacts.add(contactHugo.name(), contactHugo.phone());
		IContact contactRaphInner = iContacts.add(contactRaph.name(), contactRaph.phone());

		try {
			iContacts.add(R, numberA);
			throw new RuntimeException("IllegalArgumentException non levé");
		} catch (IllegalArgumentException e) {
		}

		assert contactHugoInner.equals(iContacts.get(numberA));
		assert contactRaphInner.equals(iContacts.get(numberC));
		assert !contactHugoInner.equals(iContacts.get(numberD));

		assert null == iContacts.get(numberE);
	}

	private void testUpdate() {

		IContacts iContacts = new Contacts();
		IContact contactHugoInner = iContacts.add(contactHugo.name(), contactHugo.phone());

		LinkedList nameList = new LinkedList();
		LinkedList valueList = new LinkedList();

		nameList.insertAt(0, "name");
		valueList.insertAt(0, "Sophie");

		nameList.insertAt(0, "phone");
		valueList.insertAt(0, numberE);

		iContacts.update(contactHugoInner, nameList, valueList);

		IContact contactSophieInner = new Contact(so, numberE);

		assert contactSophieInner.equals(iContacts.get(numberA));
	}

	private void testSelect() {
		IContacts contacts = new Contacts();

		contacts.add(contactHugo.name(), contactHugo.phone());
		contacts.add(contactRaph.name(), contactRaph.phone());
		contacts.add(contactSalomé.name(), contactSalomé.phone());
		contacts.add(contactSophie.name(), contactSophie.phone());

		Iterator iterator = contacts.select("name", "S*");

		while (iterator.hasNext()) {
			String name = ((IContact) iterator.next()).name().first();
			switch (name) {
			case "Salomé":
				break;
			case "Sophie":
				break;
			default:
				throw new RuntimeException("Un inconnu c'est glisser dans le pique nique ;D\n (revoir préfixe)");
			}
		}

		iterator = contacts.select("name", "Hugo");
		while (iterator.hasNext()) {
			String name = ((IContact) iterator.next()).name().first();
			switch (name) {
			case "Hugo":
				break;
			default:
				throw new RuntimeException("Je pensait être seul, revoir le select (full name test not working)");
			}
		}
		System.out.println("/// Zut, je suis tous seul );");

		iterator = contacts.select("name", "*a*");
		while (iterator.hasNext()) {
			String name = ((IContact) iterator.next()).name().first();
			switch (name) {
			case "Salomé":
				break;
			case "Raphaël":
				break;
			default:
				throw new RuntimeException("Revoir le *x*");
			}
		}

		iterator = contacts.select("name", "*mé");
		while (iterator.hasNext()) {
			String name = ((IContact) iterator.next()).name().first();
			switch (name) {
			case "Salomé":
				break;
			default:
				throw new RuntimeException("Revoir le filtre suffixe");
			}
		}
	}

}
