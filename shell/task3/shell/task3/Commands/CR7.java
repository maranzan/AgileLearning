package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;

public class CR7 implements ICommands{
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		t.down();
		t.insert('S');
		t.insert('i');
		for(int i=0;i<1000;i++) {
			t.insert('u');
		}
		t.down();
		t.down();
	}

}
