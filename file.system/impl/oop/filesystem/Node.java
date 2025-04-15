package oop.filesystem;


public abstract class Node {

	protected Node parent;
	Chunk head;
	Chunk current;
	String path;
	public String name;
	int nbChild = 0;

	protected Node() {
		path = new String("/");
		name = new String("");
		head = new Chunk();
		current = head;

	}

	protected Node(Node n, String s) {
		parent = n;
		name = s;
		path = parent.path();
		if(parent.name().equals("")) {
			path = path.concat(name);
		}
		else {
			path = path.concat("/").concat(name);
		}
		head = new Chunk();
		current = head;
		parent.add(this);
	}

	public Node parent() {
		return parent;
	}

	public Iterator children() {
		return new nodeIterator();
	}

	public boolean valid() {
		if (path.equals("/")) {
			return true;
		}
		return parent() != null;
	}

	public String name() {
		return name;
	}

	public String path() {
		return path;
	}

	protected void add(Node n) {
		Chunk newChunk = new Chunk(n);
		newChunk.setC(current);
		head = newChunk;
		current = head;
		nbChild++;
	}

	protected void remove(Node n) {
		if(n.nbChild>0) {
			throw new IllegalStateException();
		}
		Chunk temp = head;
		if(temp.getNode()==null) {
			return;
		}
		if(temp.getNode().equals(n)) {
			temp.getNode().removed();
			head = temp.getNext();
			nbChild--;
			return;
		}
		while(temp.cHasNext()) {
			if(temp.getNext().getNode().equals(n)) {
				if(temp.getNext().cHasNext()) {
					temp.getNext().getNode().removed();
					temp.setC(temp.getNext().getNext());
					nbChild--;
				}
				else{
					temp.getNext().getNode().removed();
					temp.setC(null);
					nbChild--;
				}
			}
			temp = temp.getNext();
			return;
		}
		throw new IllegalStateException();
		
	}

	protected void removed() {
		parent = null;
	}

	protected boolean empty() {
		return nbChild == 0;
	}
	
	public boolean equals(Object o) {
		if (this == o) {
        	return true;
        }
        if (o == null || getClass() != o.getClass()) {
        	return false;
        }
        Node node = (Node) o;
        return path.equals(node.path()) && name.equals(node.name());
	}
	
	protected Node find(Filter f) {
		Iterator i = children();
		while(i.hasNext()) {
			Node temp = i.next();
			if (f.match(temp)) {
				return temp;
			}
		}
		return null;
	}
	
	protected int findSome(Node[] array, Filter f) {
		int nb = 0;
		Iterator i = children();
		while(i.hasNext()) {
			Node temp = i.next();
			if (f.match(temp)) {
				if(array.length>nb) {
					array[nb++] = temp;
				}
			}
		}
		return nb;
	}
	
	protected Node[] findAll(Filter f) {
		Node[] array = new Node[nbChild];
		int n = findSome(array, f);
		Node[] plainArray = new Node[n];
		for(int i = 0; i<n; i++) {
			plainArray[i] = array[i];
		}
		return plainArray;
	}

	public interface Iterator {

		public boolean hasNext();

		public Node next();
	}

	public class nodeIterator implements Iterator {

		Chunk c = head;

		public boolean hasNext() {
			return c.cHasNext();
		}

		public Node next() {
			Node n = c.getNext().getNode();
			c = c.getNext();
			return n;
		}

	}

	public class Chunk {
		Node node;
		Chunk next;

		public Chunk() {
			//
		}

		public Chunk(Node n) {
			node = n;
		}

		public void set(Node n) {
			node = n;
		}

		public void setC(Chunk next) {
			this.next = next;
		}

		public Node getNode() {
			if(node == null) {
				return null;
			}
			return node;
		}

		public boolean cHasNext() {
			return next.getNode() != null;
		}

		public Chunk getNext() {
			return next;
		}

	}
	
	public interface Filter {
	    boolean match(Node n);
	}
	  
}
