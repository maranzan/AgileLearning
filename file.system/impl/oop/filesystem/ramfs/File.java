package oop.filesystem.ramfs;

import edu.filesystem.IDirectory;
import oop.filesystem.Node;

public class File extends Node implements edu.filesystem.IFile {

	Byte[] data;
	int DEFAULT_SIZE = 1000000;
	int size = DEFAULT_SIZE;
	int available;
	int index;

	public File(Node parent, String name) {
		super.parent = parent;
		super.name = name;
		data = new Byte[DEFAULT_SIZE];
		available = 0;
		index = 0;
	}

	@Override
	public IDirectory directory() {
		if (parent.valid()) {
			return (IDirectory) parent;
		}
		return null;
	}

	@Override
	public int size() {
		if (this.valid()) {
			return size;
		}
		return 0;
	}

	@Override
	public int available() {
		if (this.valid()) {
			return available - index;
		}
		return 0;
	}

	@Override
	public byte read() {
		if (available() > 0 && valid()) {
			Byte b = data[index];
			index++;
			return b;
		}
		throw new IllegalArgumentException();

	}

	@Override
	public void write(byte val) {
		if(size() - available() - 1 < 0) {
			enlarge();
		}
		if (size() - available() > 0 && valid()) {
			data[available++] = val;
		}
		//throw new IllegalArgumentException();

	}
	
	public void enlarge() {
		Byte[] newArray = new Byte[size() + DEFAULT_SIZE];
		for(int i = 0; i<data.length ; i++) {
			newArray[i] = data[i];
			data = newArray;
		}
	}

	@Override
	public void seek(int offset) {
		
		if(offset > Integer.MAX_VALUE || offset<0) {
			throw new IllegalArgumentException();
		}
		while(offset>size()) {
			enlarge();
		}
		index = offset;
	}

	@Override
	public boolean move(IDirectory dst, String name) {
		return false;
	}

}
