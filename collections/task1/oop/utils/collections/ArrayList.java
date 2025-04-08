package oop.utils.collections;

import oop.collections.ICollection;
import oop.collections.IList;
import java.util.NoSuchElementException;

public class ArrayList implements IList {
    private int size;
    private int capacity = 32;
    private final int defaultSize = 32;
    private Object[] list;

    public ArrayList() {
        list = new Object[defaultSize];
        size = 0;
    }

    public ArrayList(Object[] array) {
        list = new Object[array.length];
        System.arraycopy(array, 0, list, 0, array.length);
        size = array.length;
    }

    public ArrayList(ArrayList v) {
        list = new Object[v.size];
        System.arraycopy(v.list, 0, list, 0, v.size);
        size = v.size;
        capacity = v.capacity;
    }

    public ArrayList(ICollection c) {
        list = new Object[c.length()];
        c.toArray(list);
        size = c.length();
    }

    @Override
    public ICollection.Iterator iterator() {
        return new ArrayListIterator();
    }

    @Override
    public int length() {
        return size;
    }

    @Override
    public Object elementAt(int index) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        return list[index];
    }

    @Override
    public Object updateAt(int index, Object niu) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object pre = list[index];
        list[index] = niu;
        return pre;
    }

    @Override
    public void insertAt(int index, Object elem) {
        if (index < 0 ) {
            throw new IndexOutOfBoundsException();
        }
        while(index > size) {
        	insertAt(size, null);
        }
    
        if (size >= capacity) {
            capacity += defaultSize;
            Object[] newList = new Object[capacity];
            System.arraycopy(list, 0, newList, 0, size);
            list = newList;
        }
        System.arraycopy(list, index, list, index + 1, size - index);
        list[index] = elem;
        size++;
    }

    @Override
    public Object removeAt(int index) {
        if (index >= size || index < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object o = list[index];
        System.arraycopy(list, index + 1, list, index, size - index - 1);
        list[size - 1] = null;
        size--;
        return o;
    }

    @Override
    public boolean remove(Object elem) {
        for (int i = 0; i < size; i++) {
            if (list[i] != null && list[i].equals(elem)) {
                removeAt(i);
                return true;
            }
        }
        return false;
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
        if (elems.length < size) {
            throw new IllegalArgumentException("Array size is smaller than the list size.");
        }
        System.arraycopy(list, 0, elems, 0, size);
    }

    private class ArrayListIterator implements ICollection.Iterator {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < size;
        }

        @Override
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return list[index++];
        }
    }
}