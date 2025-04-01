package oop.utils.contacts;

import oop.collections.ICollection.Iterator;
import oop.collections.IList;
import oop.contacts.IContacts;
import oop.utils.collections.HashTable;
import oop.utils.collections.LinkedList;

public class Contacts implements IContacts {

	LinkedList ContactList;
	int size;

	public Contacts() {
		ContactList = new LinkedList();
		size = 0;
	}

	@Override
	public IContact get(IPhoneNumber phone) {
		Iterator i = ContactList.iterator();
		while (i.hasNext()) {
			IContact contact = (IContact) i.next();
			if (contact.phone().equals(phone)) {
				return contact;
			}
		}
		return null;
	}

	@Override
	public void remove(IContact c) {
		ContactList.remove(c);
	}

	@Override
	public IContact add(IName name, IPhoneNumber phone) {
		if (get(phone) != null) {
			throw new IllegalArgumentException();
		}
		IContact contact = new Contact(phone);
		contact.field("name", name);
		ContactList.insertAt(0, contact);
		return contact;
	}

	@Override
	public void update(IContact c, IList names, IList values) {
		if (names.length() != values.length()) {
			throw new IllegalArgumentException();
		}
		Iterator iNames = names.iterator();
		Iterator iValues = values.iterator();
		while(iNames.hasNext()) {
			c.field((String)iNames.next(), (IValue)iValues.next());
		}
	}

	@Override
	public Iterator select(String name, String filter) {
		return new FilterIterator(name, filter);
	}
	
	private class FilterIterator implements Iterator {
		LinkedList FilteredContactList = new LinkedList();
		Iterator iter;
		
		private FilterIterator(String name, String filter) {
			Iterator iUnFiltered = ContactList.iterator();
			while(iUnFiltered.hasNext()) {
				IContact contact = (IContact)iUnFiltered.next();
				if(matchesFilter(contact.field(name).value(),filter)) {
					FilteredContactList.insertAt(0, contact);
				}
			}
			iter = FilteredContactList.iterator();
		}
			
			
			private boolean matchesFilter(String value, String filter) {
	            if (filter.equals("*")) {
	                return true;
	            } else if (filter.startsWith("*") && filter.endsWith("*")) {
	                return value.contains(filter.substring(1, filter.length() - 1));
	            } else if (filter.startsWith("*")) {
	                return value.endsWith(filter.substring(1));
	            } else if (filter.endsWith("*")) {
	                return value.startsWith(filter.substring(0, filter.length() - 1));
	            } else {
	                return value.equals(filter);
	            }
	        }
			
		
		@Override
		public boolean hasNext() {
			return iter.hasNext();
		}

		@Override
		public Object next() {
			return iter.next();
		}

	}

	@Override
	public IName newName(String last, String first) {
		return new Name(last, first);
	}
	
	@Override
	public IPhoneNumber newPhoneNumber(int country, String number) {
		return new PhoneNumber(country, number);
	}
		

	@Override
	public IValue newValue(String value) {
		return new Value(value);
	}


	private class Contact implements IContact {

		HashTable data;

		private Contact() {
			data = new HashTable();
		}

		private Contact(IPhoneNumber phone) {
			data = new HashTable();
			field("phone", phone);
		}

		@Override
		public IPhoneNumber phone() {
			return (IPhoneNumber) data.get("phone");
		}

		@Override
		public IName name() {
			return (IName) data.get("name");
		}

		@Override
		public Iterator fields() {
			return data.iterator();
		}

		@Override
		public IValue field(String name) {
			return (IValue) data.get(name);
		}

		@Override
		public void field(String name, IValue value) {
			data.put(name, value);

		}

	}
	
	

}


