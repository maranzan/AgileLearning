package oop.utils.collections;

import oop.collections.IMap;
import oop.utils.collections.LinkedList;

public class HashTable implements IMap{
	
	int size;
	LinkedList[] BucketList;
	
	
	public HashTable(){
		size = 0;
		BucketList = new LinkedList[10];
	}
	
	public HashTable(HashTable h){
		size = h.length();
		BucketList = h.BucketList;
	}
	
	public HashTable(LinkedList[] BucketList){
		size = 0;
		for(int i = 0; i < BucketList.length; i++) {
			this.BucketList[i] = BucketList[i];
			size += BucketList[i].length();
		}
	}


	@Override
	public Iterator iterator() {
		return keys();
	}


	@Override
	public int length() {
		return size;
	}


	@Override
	public Iterator keys() {
		return new Iterator(){
			PairIterator iter = new PairIterator();
			@Override
			public boolean hasNext() {
				return iter.hasNext();
			}

			@Override
			public Object next() {
				return ((Pair)iter.next()).key;
			}
		};
	}


	@Override
	public Iterator values() {
		return new Iterator(){
			PairIterator iter = new PairIterator();
			@Override
			public boolean hasNext() {
				return iter.hasNext();
			}

			@Override
			public Object next() {
				return ((Pair)iter.next()).value;
			}
		};
	}


	@Override
	public Object get(Object key) {
		if(key==null) {
			return null;
		}
		/*if(!contains(key)) {
			return null;
		}*/
		int hashCode = key.hashCode();
		if(hashCode<0) {
			hashCode = -hashCode;
		}
		LinkedList bucket = BucketList[hashCode%BucketList.length];
		if(bucket == null) {
			return null;
		}
		Iterator i = bucket.iterator();
		while(i.hasNext()) {
			Pair p = (Pair) i.next();
			if(p.key.equals(key)) {
				return p.value;
			}
		}
		return null;
	}


	@Override
	public Object put(Object key, Object value) {
		if(key==null) {
			return null;
		}
		int hashCode = key.hashCode();
		if(hashCode<0) {
			hashCode = -hashCode;
		}
		if(BucketList[hashCode%BucketList.length]==null) {
			BucketList[hashCode%BucketList.length] = new LinkedList();
		}
		LinkedList bucket = BucketList[hashCode%BucketList.length];
		Pair pair = new Pair(key, value);
		if(contains(key)) {
			Pair oldPair = new Pair(key, get(key));
			bucket.remove(oldPair);
			bucket.insertAt(0, pair);
			return oldPair.value;
		}
		bucket.insertAt(0, pair);
		size++;
		return null;
	}


	@Override
	public Object remove(Object key) {
		if(key==null) {
			return null;
		}
		int hashCode = key.hashCode();
		LinkedList bucket = BucketList[hashCode%BucketList.length];
		Pair pair = new Pair(key, get(key));
		bucket.remove(pair);
		return pair.value;
	}


	@Override
	public boolean contains(Object key) {
		if(key==null) {
			return false;
		}
		Pair pair = new Pair(key, get(key));
		int hashCode = key.hashCode();
		if(hashCode<0) {
			hashCode = -hashCode;
		}
		LinkedList bucket = BucketList[hashCode%BucketList.length];
		if(bucket == null) {
			return false;
		}
		return bucket.contains(pair);
		
	}


	@Override
	public void keysToArray(Object[] elems) {
		if(elems.length < size) {
			throw new IllegalArgumentException("Array is too small to hold all elements.");
		}
		int i = 0;
		Iterator k = keys();
		while(k.hasNext()) {
			elems[i] = k.next();
			i++;
		}
	}


	@Override
	public void valuesToArray(Object[] elems) {
		if(elems.length < size) {
			throw new IllegalArgumentException("Array is too small to hold all elements.");
		}
		int i = 0;
		Iterator v = values();
		while(v.hasNext()) {
			elems[i] = v.next();
			i++;
		}
	}


	@Override
	public void toArray(Object[] elems) {
		keysToArray(elems);
		
	}
	
	public class Pair{
		public Object key;
		public Object value;
		
		public Pair(Object key, Object value) {
			this.key = key;
			this.value = value;
		}
		
		@Override
	    public boolean equals(Object obj) {
	        if (this == obj) {
	        	return true;
	        }
	        if (obj == null || getClass() != obj.getClass()) {
	        	return false;
	        }
	        Pair pair = (Pair) obj;
	        return key.equals(pair.key) && value.equals(pair.value);
	    }
		
	}
	
	private class PairIterator implements Iterator{
		Iterator iList;
		int i = 0;
		
		public PairIterator() {
			while(BucketList[i] == null && i < 10) {
				i++;
			}
			iList = BucketList[i].iterator();
		}
		

		@Override
		public boolean hasNext() {
			int local_i = i;
			if(iList.hasNext()) {
				return true;
			}
			else {
				local_i++;
			}
			while(local_i < 10 && BucketList[local_i] == null) {
				local_i++;
			}
			if(local_i>=10) {
				return false;
			}
			return true;
		}

		@Override
		public Object next() {
			if(!hasNext()) {
				throw new IndexOutOfBoundsException();
			}
			if(iList.hasNext()) {
				return iList.next();
			}
			i++;
			while(i < 10 && BucketList[i] == null) {
				i++;
			}
			if(i>=10) {
				throw new IndexOutOfBoundsException();
			}
			iList = BucketList[i].iterator();
			return iList.next();
		}
		
	}
}
