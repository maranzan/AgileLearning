package oop.utils.collections;

import oop.collections.ICollection;
import oop.collections.IList;

public class ArrayList implements IList {
	private int size;
	private int capacity = 32;
	private int defaultSize = 32;
	private Object[] list;

	/**
	 * Constructs an empty list.
	 */
	public ArrayList() {
		list = new Object[defaultSize];
		size = 0;
	}

	/**
	 * Constructs a list, initialized with the elements from the given array.
	 */
	public ArrayList(Object[] array) {
		list = new Object[array.length];
		System.arraycopy(array, 0, list, 0, array.length);
		size = array.length;
	}

	/**
	 * Constructs a list, initialized with the elements from the given list.
	 */
	public ArrayList(ArrayList v) {
		list = new Object[v.length()];
		System.arraycopy(v.list, 0, list, 0, v.length());
		size = v.length();
		capacity = v.list.length;
	}

	/**
	 * Constructs a list, initialized with the elements from the given collection.
	 */
	public ArrayList(ICollection c) {
		list = new Object[c.length()];
		c.toArray(list);
		size = c.length();
		capacity = c.length();
	}

	@Override
	public oop.collections.ICollection.Iterator iterator() {
		return new ArrayListIterator();
	}

	@Override
	public int length() {
		return capacity;
	}

	@Override
	public Object elementAt(int index) {
		if (index > size || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		return list[index];
	}

	@Override
	public Object updateAt(int index, Object niu) {
		if (index > size || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		Object pre = list[index];
		list[index] = niu;
		return pre;
	}

	@Override
	public void insertAt(int index, Object elem) {
		if (index > size || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		if (size + 1 > list.length) {
			Object[] list_copy = new Object[capacity + defaultSize];
			for (int j = 0; j < size; j++) {
				list_copy[j] = list[j];
			}
			list = list_copy;
			capacity += defaultSize;
		}
		for (int i = size; i > index; i--) {
			list[i] = list[i - 1];
		}
		list[index] = elem;
		size++;
	}

	@Override
	public Object removeAt(int index) {
		if (index >= size || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		Object o = list[index];
		for (int i = index; i < size - 1; i++) {
			list[i] = list[i + 1];
		}
		list[size - 1] = null;
		size--;
		return o;
	}

	@Override
	public boolean remove(Object elem) {
		boolean inList = false;
		for (int i = 0; i < size; i++) {
			if (list[i] != null && list[i].equals(elem)) {
				inList = true;
				this.removeAt(i);
				i--;
			}
		}
		return inList;
	}

	@Override
	public boolean contains(Object elem) {
		for (int i = 0; i < size; i++) {
			if (list[i] != null && list[i].equals(elem)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public void toArray(Object[] elems) {
		for (int i = 0; i <= size; i++) {
			elems[i] = list[i];
		}

	}

	private class ArrayListIterator implements oop.collections.ICollection.Iterator {
		private int index = 0;

		@Override
		public boolean hasNext() {
			return index < size;
		}

		@Override
		public Object next() {
			if (!hasNext()) {
				throw new IndexOutOfBoundsException();
			}
			return list[index++];
		}

	}
}
