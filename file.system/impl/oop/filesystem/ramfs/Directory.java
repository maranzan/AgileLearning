package oop.filesystem.ramfs;

import edu.filesystem.IDirectory;
import edu.filesystem.IFile;
import edu.filesystem.IFileSystem;
import oop.filesystem.Node;

public class Directory extends Node implements edu.filesystem.IDirectory{
	
	FileSystem f;
	Directory parent;
	String name;
	Node[] childs;
	
	public Directory(FileSystem f) {
		this.f = f;
	}
	public Directory(Directory parent, String name) {
		this.parent = parent;
		this.name = name;
	}
	@Override
	public IFileSystem getFileSystem() {
		return f;
	}

	@Override
	public IDirectory directory() {
		return parent;
	}

	@Override
	public IDirectory dir(String name) {
		Iterator i = children();
		while(i.hasNext()) {
			Node temp = i.next();
			if (temp.name == name && temp.getClass() == getClass()) {
				return (IDirectory) temp;
			}
		}
		return null;
	}

	@Override
	public IDirectory[] dirs() {
		return (IDirectory[]) childs;
	}

	@Override
	public IFile file(String name) {
		Iterator i = children();
		while(i.hasNext()) {
			Node temp = i.next();
			if (temp.name == name && temp.getClass() == new File(null,null).getClass()) {
				return (IFile) temp;
			}
		}
		return null;
	}

	@Override
	public IFile[] files() {
		return (IFile[]) childs;
	}

	@Override
	public IDirectory mkdir(String name) {
		if(!conflict(name)) {
			return new Directory(this, name);
		}
		return null;
	}
	
	public boolean conflict(String name) {
		Iterator i = children();
		while(i.hasNext()) {
			if(i.next().name().equals(name)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public boolean rmdir(String name) {
		Iterator i = children();
		Node n = null;
		while(i.hasNext()) {
			Node temp = i.next();
			if(temp.name().equals(name)) {
				n = temp;
				break;
			}
		}
		if(!n.children().hasNext()) {
			n = null;
			return true;
		}
		return false;
	}

	@Override
	public IFile touch(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean rm(String name) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean move(IDirectory dst, String name) {
		// TODO Auto-generated method stub
		return false;
	}

}
