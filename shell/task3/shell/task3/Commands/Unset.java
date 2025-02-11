package shell.task3.Commands;

import java.util.Map;
import java.util.Set;

import oop.shell.IShell;
import oop.shell.ITerminal;
import oop.utils.Environment;

public class Unset implements ICommands{
	public Environment e;
	public Unset(Environment e) {
		this.e = e;
	}
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		for(int i = 1; i<Args.length;i++) {
			e.del(Args[i]);
		}
		t.down();
		
	}

}
