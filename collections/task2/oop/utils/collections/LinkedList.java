package oop.utils.collections;

import oop.collections.ICollection;
import oop.collections.IList;

public class LinkedList implements IList {
    private Chunk head;
    private int size;

    /**
     * Constructs an empty list.
     */
    public LinkedList() {
        head = null;
        size = 0;
    }

    /**
     * Constructs a list, initialized with the elements from the given array.
     */
    public LinkedList(Object[] array) {
        if (array.length > 0) {
            head = new Chunk(array[0]);
            Chunk current = head;
            for (int i = 1; i < array.length; i++) {
                current.next = new Chunk(array[i]);
                current = current.next;
            }
            size = array.length;
        }
    }

    /**
     * Constructs a list, initialized with the elements from the given list.
     */
    public LinkedList(LinkedList v) {
        Iterator i = v.iterator();
        if (i.hasNext()) {
            head = new Chunk(i.next());
            Chunk current = head;
            while (i.hasNext()) {
                Chunk newChunk = new Chunk(i.next());
                current.next = newChunk;
                current = newChunk;
            }
            size = v.size;
        }
    }

    /**
     * Constructs a list, initialized with the elements from the given collection.
     */
    public LinkedList(ICollection c) {
        Iterator i = c.iterator();
        if (i.hasNext()) {
            head = new Chunk(i.next());
            Chunk current = head;
            while (i.hasNext()) {
                Chunk newChunk = new Chunk(i.next());
                current.next = newChunk;
                current = newChunk;
            }
            size = c.length();
        }
    }

    @Override
    public Iterator iterator() {
        return new LinkedListIterator();
    }

    @Override
    public int length() {
        return size;
    }

    @Override
    public Object elementAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        Chunk current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.o;
    }

    @Override
    public Object updateAt(int index, Object niu) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        Chunk current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        Object oldValue = current.o;
        current.o = niu;
        return oldValue;
    }

    @Override
    public void insertAt(int index, Object elem) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index cannot be negative: " + index);
        }

        if (index > size) {
            for (int i = size; i < index; i++) {
                insertAt(i, null);
            }
        }

        if (index == 0) {
            Chunk newChunk = new Chunk(elem);
            newChunk.next = head;
            head = newChunk;
        } else {
            Chunk current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            Chunk newChunk = new Chunk(elem);
            newChunk.next = current.next;
            current.next = newChunk;
        }
        size++;
    }

    @Override
    public Object removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        Object removed;
        if (index == 0) {
            removed = head.o;
            head = head.next;
        } else {
            Chunk current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removed = current.next.o;
            current.next = current.next.next;
        }
        size--;
        return removed;
    }

    @Override
    public boolean remove(Object elem) {
        if (!contains(elem)) {
            return false;
        }
        Chunk current = head;
        if (current.o.equals(elem)) {
            head = head.next;
            size--;
            return true;
        }
        while (current.next != null && !current.next.o.equals(elem)) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
            size--;
            return true;
        }
        return false;
    }

    @Override
    public boolean contains(Object elem) {
        Chunk current = head;
        while (current != null) {
            if (current.o.equals(elem)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public void toArray(Object[] elems) {
        if (elems.length < size) {
            throw new IllegalArgumentException("Array is too small to hold all elements.");
        }
        Chunk current = head;
        for (int i = 0; i < size; i++) {
            elems[i] = current.o;
            current = current.next;
        }
    }

    public class LinkedListIterator implements ICollection.Iterator {
        private Chunk current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Object next() {
            if (!hasNext()) {
                throw new IndexOutOfBoundsException();
            }
            Object value = current.o;
            current = current.next;
            return value;
        }
    }

    public class Chunk {
        Object o;
        Chunk next;

        public Chunk(Object o) {
            this.o = o;
        }
    }

}
