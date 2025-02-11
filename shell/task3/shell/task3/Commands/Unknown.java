package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;

public class Unknown implements ICommands{
	public void execute(IShell s, ITerminal t, String[] Args) {
		t.insert('<');
		t.insert('-');
		t.insert('c');
		t.insert('o');
		t.insert('m');
		t.insert('m');
		t.insert('a');
		t.insert('n');
		t.insert('d');
		t.insert('e');
		t.insert(' ');
		t.insert('i');
		t.insert('n');
		t.insert('c');
		t.insert('o');
		t.insert('n');
		t.insert('n');
		t.insert('u');
		t.insert('e');
		t.down();
	}
}
