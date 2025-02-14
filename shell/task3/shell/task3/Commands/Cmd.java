package shell.task3.Commands;

import java.util.Map;
import java.util.Set;

import oop.shell.IShell;
import oop.shell.ITerminal;

public class Cmd implements ICommands{
	String[] cmds;
	Map<String, ICommands> dico;
	public Cmd(Map<String, ICommands> dico) {
		this.dico = dico;
	}
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		Set<String> names = dico.keySet();
		cmds = names.toArray(new String[0]);
		t.down();
		for(int j = 0; j<cmds.length;j++) {
			t.insert(' ');
			for(int i = 0; i<cmds[j].toCharArray().length;i++) {
				t.insert(cmds[j].toCharArray()[i]);
			}
		}
		t.down();
		
	}

}
