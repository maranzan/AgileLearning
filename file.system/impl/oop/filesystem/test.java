package oop.filesystem;

import edu.filesystem.IFileSystem;
import edu.shell.Shell;
import oop.filesystem.Node.Iterator;
import oop.filesystem.ramfs.File;
import oop.filesystem.ramfs.FileSystem;

public class test {
	public static void main(String[]  args) {
		Node root = new MockNode();
	    Node toto = new MockNode(root,"toto");
	    if (root!=toto.parent())
	      throw new Error();
	    Node tata = new MockNode(root,"tata");
	    if (root!=tata.parent())
	      throw new Error();
	    Node titi = new MockNode(toto,"titi");
	    if (toto!=titi.parent())
	      throw new Error();
	    Iterator i = root.children();
	    while(i.hasNext()) {
	    	Node toto2 = i.next();
	    	System.out.println("name : "+toto2.name());
	    	System.out.println("path : "+toto2.path());
	    }
	    
	    File f = new File(null,"");
	    for(int j = 0; j<256;j++) {
	    	f.write((byte)(j-128));
	    }
	    
	    Shell s = new Shell(System.out,System.in,new FileSystem("~"));
	    s.loop();
	  }
}
