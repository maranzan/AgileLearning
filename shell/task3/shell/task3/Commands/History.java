package shell.task3.Commands;

import oop.shell.IShell;
import oop.shell.ITerminal;

public class History implements ICommands{
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		String[] history = s.history();
		for(int j = 1; history[j] != null;j++) {
			t.down();
			t.insert('[');
			
			char character = Character.forDigit(j, 10);
			t.insert(character);
			
			t.insert(']');
			t.insert(' ');
			for(int i = 0; i<history[j].length();i++) {
				t.insert(history[j].toCharArray()[i]);
			}
		}
		t.down();
		}
	}
