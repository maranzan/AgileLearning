package shell.task3.Commands;

import java.util.Map;
import java.util.Set;

import oop.shell.IShell;
import oop.shell.ITerminal;
import oop.utils.Environment;

public class Env implements ICommands{
	String[] cmds;
	Environment e;
	public Env(Environment e) {
		this.e = e;
	}
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		cmds = e.listNames();
		t.down();
		for(int j = 0; j<cmds.length;j++) {
			t.insert(' ');
			for(int i = 0; i<cmds[j].toCharArray().length;i++) {
				t.insert(cmds[j].toCharArray()[i]);
			}
			t.insert(' ');
			t.insert('=');
			t.insert(' ');
			
			String value = e.get(cmds[j]);
			for(int i = 0; i<value.length();i++) {
				t.insert(value.charAt(i));
			}
			t.down();
		}
		if(cmds.length == 0) {
			t.insert(' ');
			t.insert('v');
			t.insert('i');
			t.insert('d');
			t.insert('e');
		}
		t.down();
		
	}

}
