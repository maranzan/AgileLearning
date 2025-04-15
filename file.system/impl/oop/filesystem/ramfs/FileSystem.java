package oop.filesystem.ramfs;

import edu.filesystem.IDirectory;
import edu.filesystem.IFileSystem;

public class FileSystem implements IFileSystem{
	String name;
	Directory root;
	public FileSystem(String name) {
		this.name = name;
		root = new Directory(this);
	}

	@Override
	public String name() {
		return name;
	}

	@Override
	public IDirectory root() {
		return root;
	}
}
