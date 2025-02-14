package shell.task3.Commands;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;

import oop.shell.IShell;
import oop.shell.ITerminal;
import oop.utils.Environment;

public class Set_name implements ICommands{
	public Environment e;
	public Set_name(Environment e) {
		this.e = e;
	}
	
	public void execute(IShell s, ITerminal t, String[] Args) {
		if(Args.length>2) {
			String str = String.join(" ", Arrays.copyOfRange(Args, 2, Args.length));
			e.put(Args[1], str);
			t.down();
		}
		else {
			t.down();
			t.insert(' ');
			t.insert('I');
			t.insert('n');
			t.insert('v');
			t.insert('a');
			t.insert('l');
			t.insert('l');
			t.insert('i');
			t.insert('d');
			t.insert('e');
			t.down();
		}
	}
	
	public Environment getE() {
		return e;
	}

}
