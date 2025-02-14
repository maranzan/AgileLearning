package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;

public class Clear implements ICommands{
	
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		t.clear();
	}
	
}
